#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Génère 02-schema-et-import.sql à partir des CSV du dossier Données.
À lancer depuis la racine du projet : python scripts/gen_import_sql.py
"""
import csv
import os
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DONNEES = ROOT / "Données"
OUT_SQL = ROOT / "02-schema-et-import.sql"

def esc(s):
    if s is None: return "NULL"
    return "'" + str(s).replace("\\", "\\\\").replace("'", "''") + "'"

def main():
    out = []
    out.append("-- Schéma et import des données CSV (généré par scripts/gen_import_sql.py)")
    out.append("USE bdSAE;")
    out.append("")

    # ---------- Départements (departement.csv + investissement 2019)
    inv_2019 = {}
    with open(DONNEES / "investissementCulturelParDep.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)  # header
        for row in r:
            if len(row) >= 3 and row[1] == "2019":
                inv_2019[row[0]] = float(row[2])
    deps = []
    with open(DONNEES / "departement.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)  # header
        for row in r:
            if len(row) < 2: continue
            idd, nom = row[0], row[1]
            inv = inv_2019.get(idd, 0)
            deps.append(f"({idd},{esc(nom)},{inv})")
    out.append("CREATE TABLE IF NOT EXISTS departement (idDep INT PRIMARY KEY, nomDep VARCHAR(100), investissementCulturel2019 FLOAT);")
    out.append("INSERT INTO departement (idDep, nomDep, investissementCulturel2019) VALUES " + ",\n".join(deps) + ";")
    out.append("")

    # ---------- Communes
    out.append("CREATE TABLE IF NOT EXISTS commune (idCommune INT PRIMARY KEY, nomCommune VARCHAR(200), leDepartement INT, FOREIGN KEY (leDepartement) REFERENCES departement(idDep));")
    comms = []
    with open(DONNEES / "communesBretonnes.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)  # header
        for row in r:
            if len(row) < 3 or not row[1]: continue
            comms.append(f"({row[1]},{esc(row[2])},{row[0]})")
    out.append("INSERT INTO commune (idCommune, nomCommune, leDepartement) VALUES " + ",\n".join(comms) + ";")
    out.append("")

    # ---------- Aéroports
    out.append("CREATE TABLE IF NOT EXISTS aeroport (idAeroport INT AUTO_INCREMENT PRIMARY KEY, nom VARCHAR(200), adresse VARCHAR(500), leDepartement INT, FOREIGN KEY (leDepartement) REFERENCES departement(idDep));")
    aero = []
    with open(DONNEES / "aeroport.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)
        for row in r:
            if len(row) < 3: continue
            aero.append(f"({esc(row[0])},{esc(row[2])},{row[1]})")
    out.append("INSERT INTO aeroport (nom, adresse, leDepartement) VALUES " + ",\n".join(aero) + ";")
    out.append("")

    # ---------- Années
    out.append("CREATE TABLE IF NOT EXISTS annee (annee INT PRIMARY KEY, tauxInflation FLOAT);")
    annees = []
    with open(DONNEES / "tauxInflationParAn.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)
        for row in r:
            if len(row) < 2 or not row[0]: continue
            annees.append(f"({row[0]},{(row[1] or '0').replace(',', '.')})")
    out.append("INSERT INTO annee (annee, tauxInflation) VALUES " + ",\n".join(annees) + ";")
    out.append("")

    # ---------- Gares (fret/voyageurs O->1 N->0)
    out.append("CREATE TABLE IF NOT EXISTS gare (codeGare BIGINT PRIMARY KEY, nomGare VARCHAR(200), estFret TINYINT(1), estVoyageur TINYINT(1), laCommune INT, FOREIGN KEY (laCommune) REFERENCES commune(idCommune));")
    gares = []
    with open(DONNEES / "gare.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)
        for row in r:
            if len(row) < 7: continue
            fret = 1 if (row[2].strip().upper() == "O") else 0
            voy = 1 if (row[3].strip().upper() == "O") else 0
            gares.append(f"({row[0]},{esc(row[1])},{fret},{voy},{row[6]})")
    out.append("INSERT INTO gare (codeGare, nomGare, estFret, estVoyageur, laCommune) VALUES " + ",\n".join(gares) + ";")
    out.append("")

    # ---------- Données annuelles : merge depenses + prix
    out.append("""CREATE TABLE IF NOT EXISTS donneesannuelles (
  lAnnee INT, laCommune INT, nbMaison INT, nbAppart INT, prixMoyen FLOAT, prixM2Moyen FLOAT, SurfaceMoy FLOAT,
  depensesCulturellesTotales FLOAT, budgetTotal FLOAT, population FLOAT,
  PRIMARY KEY (laCommune, lAnnee),
  FOREIGN KEY (laCommune) REFERENCES commune(idCommune),
  FOREIGN KEY (lAnnee) REFERENCES annee(annee)
);""")
    # Charger depenses : colonnes 0=Année, 2=code_insee, 3=Population, 4=Depenses, 5=Budget
    dep_map = {}
    with open(DONNEES / "depensesCulturellesParCommune.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)  # header
        for row in r:
            if len(row) < 5:
                continue
            key = (row[2], row[0])  # code_insee, Année
            pop = (row[3].strip() if len(row) > 3 else "") or "0"
            dep = (row[4].strip().replace(",", ".") if len(row) > 4 and row[4] else "") or "0"
            bud = (row[5].strip().replace(",", ".") if len(row) > 5 and row[5] else "") or "0"
            dep_map[key] = (pop, dep, bud)
    # Charger prix et fusionner
    donnees = []
    with open(DONNEES / "prixParCommune.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)
        for row in r:
            if len(row) < 7: continue
            com, an = row[0], row[1]
            nb_m, nb_a = row[2] or "0", row[3] or "0"
            pm = (row[4] or "0").replace(",", ".")
            p2 = (row[5] or "0").replace(",", ".")
            surf = (row[6] or "0").replace(",", ".")
            pop, dep, bud = dep_map.get((com, an), ("0", "0", "0"))
            donnees.append(f"({an},{com},{nb_m},{nb_a},{pm},{p2},{surf},{dep},{bud},{pop})")
    out.append("INSERT INTO donneesannuelles (lAnnee, laCommune, nbMaison, nbAppart, prixMoyen, prixM2Moyen, SurfaceMoy, depensesCulturellesTotales, budgetTotal, population) VALUES ")
    out.append(",\n".join(donnees) + ";")
    out.append("")

    # ---------- Voisinage (insee_voisins en pipe)
    out.append("CREATE TABLE IF NOT EXISTS voisinage (commune INT, communeVoisine INT, PRIMARY KEY (commune, communeVoisine), FOREIGN KEY (commune) REFERENCES commune(idCommune), FOREIGN KEY (communeVoisine) REFERENCES commune(idCommune));")
    voisins = []
    with open(DONNEES / "voisinageCommunesBretonnes.csv", newline="", encoding="latin-1") as f:
        r = csv.reader(f, delimiter=";")
        next(r)
        for row in r:
            if len(row) < 4: continue
            insee = row[0]
            for v in (row[3] or "").split("|"):
                v = v.strip()
                if v and v != insee:
                    voisins.append(f"({insee},{v})")
    # Dédupliquer (ordre (commune, communeVoisine))
    seen = set()
    unique = []
    for p in voisins:
        if p not in seen:
            seen.add(p)
            unique.append(p)
    out.append("INSERT INTO voisinage (commune, communeVoisine) VALUES " + ",\n".join(unique) + ";")
    out.append("")

    os.makedirs(ROOT, exist_ok=True)
    OUT_SQL.write_text("\n".join(out), encoding="utf-8")
    print(f"Généré : {OUT_SQL}")

if __name__ == "__main__":
    main()
