package model.data;

import java.util.ArrayList;
import model.data.exception.NotValidDepartmentException;
import model.data.originalEnum.DepartementEnum;

/**
 * Classe qui permet de créer un objet "département" pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 */
public class Departement {
    
    /** Aéroports présents dans le département */
    private ArrayList<Aeroport> listeAeroports;

    /** liste des communes dans le département */
    private ArrayList<Commune> listeCommunes;

    /** id du département */
    private int idDep;

    /** nom du département */
    private String nomDep;

    /** investissement culturel du département en 2019 */
    private float invesCulturel2019;

    /**
     * Constructeur de la classe Departement
     * @param idDep id du département
     * @param nomDep nom du département
     * @param invesCulturel investissement culturel du département en 2019
     * @throws NotValidDepartmentException Renvoie cette Exception si l'id du département ou le nom est invalide
     * @throws NullPointerException Renvoie cette Exception si un des paramètre est null
     * @throws IllegalArgumentException Renvoie cette Exception si l'investissement culturel est négatif
     */
    public Departement(int idDep, String nomDep, float invesCulturel) throws NotValidDepartmentException, NullPointerException, IllegalArgumentException {
        //Si l'id départemental est un des 4 ci-dessous
        if (idDep == 56 || idDep == 22 || idDep == 29 || idDep == 35) {
            if (nomDep != null) {
                if (this.verifieDep(nomDep, idDep)) {
                    if (invesCulturel >= 0) {
                        this.idDep = idDep;
                        this.invesCulturel2019 = invesCulturel;
                        this.nomDep = nomDep;
                        this.listeAeroports = new ArrayList<Aeroport>();
                        this.listeCommunes = new ArrayList<Commune>();
                    } else {
                        throw new IllegalArgumentException("Erreur Departement : L'investissement culturel est invalide.");
                    }
                } else {
                    throw new NotValidDepartmentException("Erreur Departement : Le nom du département est invalide.");
                }
            } else {
                throw new NullPointerException("Erreur Departement : Un des paramètre est null.");
            }
        } else {
            throw new NotValidDepartmentException("Erreur Departement : L'id du département est invalide.");
        }
    }

    /**
	 * Permet de vérifier si le contenu d'une liste de Commune est valide
	 * @param liste une liste de Commune
	 * @return true si la liste est valide, false sinon
	 */
	private boolean verifieListeCommune(ArrayList<Commune> liste) {
		boolean ret = true;
		int i = 0;

		while (i < liste.size() && ret) {
			if (liste.get(i) == null) {
				ret = false;
			}
			i++;
		}
		return ret;
	}

    /**
	 * Permet de vérifier si le contenu d'une liste d'Aeroport est valide
	 * @param liste une liste d'Aeroport
	 * @return true si la liste est valide, false sinon
	 */
	private boolean verifieListeAeroport(ArrayList<Aeroport> liste) {
		boolean ret = true;
		int i = 0;

		while (i < liste.size() && ret) {
			if (liste.get(i) == null) {
				ret = false;
			}
			i++;
		}
		return ret;
	}

    /**
     * Vérifie si le nom du département est bien valide et en rapport avec son id
     * @return true si le nom du département est valide, false sinon
     */
    private boolean verifieDep(String nomDep, int idDep) {
        boolean ret = false;

        //On vérifie d'abord si le nom est valide
        for (DepartementEnum dep : DepartementEnum.values()) {
            String depString = dep.getNom();

            if (depString.equalsIgnoreCase(nomDep)) {
                ret = true;

                //On vérifie ensuite si l'id et le nom sont en lien
                if ((depString == "MORBIHAN" && idDep != 56) || (depString == "FINISTERE" && idDep != 29) || (depString == "COTE-D'ARMOR" && idDep != 22) || (depString == "ILLE-ET-VILAINE" && idDep != 35)) {
                    ret = false;
                }
            }
        }   
        return ret;
    }

    /**
     * Permet de vérifier l'égalité entre 2 dep
     * @param autreDep l'autre dep
     * @return true si le departement est égal à un autre
     * @throws NullPointerException Renvoie cette Exception si l'autre dep est null.
     */
    public boolean equals(Departement autreDep) throws NullPointerException {
        boolean ret = false;

        if (autreDep != null) {
            if (this.idDep == autreDep.idDep && this.invesCulturel2019 == autreDep.invesCulturel2019 && this.nomDep.equalsIgnoreCase(autreDep.nomDep)) {
                ret = true;
            }
        } else {
            throw new NullPointerException("Erreur equals : L'autre département en paramètre est null.");
        }
        return ret;
    }

    /**
     * Renvoie l'id du département
     * @return l'id du département
     */
    public int getIdDep() {
        return this.idDep;
    }

    /**
     * Renvoie la liste des aéroports
     * @return la liste des aéroports
     */
    public ArrayList<Aeroport> getListeAeroports() {
        return this.listeAeroports;
    }

    /**
     * Renvoie le nom du département
     * @return le nom du départment
     */
    public String getNomDep() {
        return this.nomDep;
    }

    /**
     * Renvoie l'investissement culturel du département en 2019
     * @return l'investissement culturel du département en 2019
     */
    public float getInvesCulturel2019() {
        return this.invesCulturel2019;
    }

    /**
     * Renvoie la liste des communes du département
     * @return la liste des communes
     */
    public ArrayList<Commune> getCommunes() {
        return this.listeCommunes;
    }

    /**
     * Permet de redéfinir la liste d'aéroports
     * @param listeAeroports la liste d'aéroports
     * @throws NullPointerException Renvoie cette Exception si la liste d'aéroport est null, ou si elle contient au moins un objet null.
     */
    public void setListeAeroports(ArrayList<Aeroport> listeAeroports) throws NullPointerException {
        if (listeAeroports != null) {
            if (this.verifieListeAeroport(listeAeroports)) {
                this.listeAeroports = listeAeroports;
            } else {
                throw new NullPointerException("Erreur setListeAeroports : La liste des aéroports contient au moins un objet null.");
            }
        } else {
            throw new NullPointerException("Erreur setListeAeroports : La liste des aéroports est null.");
        }
    }

    /**
     * Permet de redéfinir la liste des communes
     * @param listeCommunes la liste des communes
     * @throws NullPointerException Renvoie cette Exception si la liste des communes est null, ou si elle contient au moins un objet null. 
     */
    public void setListeCommunes(ArrayList<Commune> listeCommunes) throws NullPointerException {
        if (listeCommunes != null) {
            if (this.verifieListeCommune(listeCommunes)) {
                this.listeCommunes = listeCommunes;
            } else {
                throw new NullPointerException("Erreur setListeCommunes : La liste des communes contient au moins un objet null.");
            }
        } else {
            throw new NullPointerException("Erreur setListeCommunes : La liste des communes est null.");
        }
    }


     /**
      * permet de redéfinir le nom et l'id du département
      * @param idDep l'id du département
      * @param nomDep le nom du département
      * @throws NotValidDepartmentException Renvoie cette Exception si l'id ou le nom du département sont invalides.
      * @throws NullPointerException Renvoie cette Exception si le nom du département est null.
      */
    public void setIdEtNomDep(int idDep, String nomDep) throws NotValidDepartmentException, NullPointerException {
        if (nomDep != null ) {
            if (idDep == 56 || idDep == 22 || idDep == 29 || idDep == 35) {
                if (this.verifieDep(nomDep, idDep)) {
                    this.idDep = idDep;
                    this.nomDep = nomDep;
                } else {
                    throw new NotValidDepartmentException("Erreur setIdEtNomDep : Le nom du département est invalide.");
                }
            } else {
                throw new NotValidDepartmentException("Erreur setIdEtNomDep : L'id du département est invalide.");
            }
        } else {
            throw new NullPointerException("Erreur setIdEtNomDep : Le nom du départment est null.");
        }
    }

    /**
     * Permet de redéfinir l'investissement culturel en 2019
     * @param invesCulturel2019 l'investissement culturel en 2019
     * @throws IllegalArgumentException Renvoie cette Exception si l'investissement culturel est invalide
     */
    public void setInvesCulturel2019(float invesCulturel2019) throws IllegalArgumentException {
        if (invesCulturel2019 >= 0) {
            this.invesCulturel2019 = invesCulturel2019;
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Permet de rajouter une commune à la liste des communes
     * @param commune La commune à rajouter
     * @throws NullPointerException Renvoie cette Exception si la commune est null.
     */
    public void addCommune(Commune commune) throws NullPointerException {
        if (commune != null) {
            this.listeCommunes.add(commune);
        } else {
            throw new NullPointerException("Erreur addCommune : le paramètre commune est null.");
        }
    }

    /**
     * Permet d'enlever une commune de la liste
     * @param commune une commune à enlever
     * @throws NullPointerException Renvoie cette exception si la commune à enlever est null.
     */
    public void removeCommune(Commune commune) throws NullPointerException {
        if (commune != null) {
            int i = 0;
            boolean trouve = false;

            while (i < this.listeCommunes.size() && !trouve) {
                if (commune.equals(this.listeCommunes.get(i))) {
                    trouve = true;
                    this.listeCommunes.remove(i);
                }
                i++;
            }
        } else {
            throw new NullPointerException("Erreur removeCommune : la commune en paramètre est null.");
        }
    }

    /**
     * Permet de rajouter un aéroport à la liste des aéroports
     * @param aeroport L'aéroport à rajouter
     * @throws NullPointerException Renvoie cette exception si l'aéroport à ajouter est null.
     */
    public void addAeroport(Aeroport aeroport) throws NullPointerException {
        if (aeroport != null) {
            this.listeAeroports.add(aeroport);
        } else {
            throw new NullPointerException("Erreur addAeroport : le paramètre aeroport est null.");
        }
    }

    /**
     * Permet d'enlever un aéroport de la liste
     * @param aeroport un aéroport à enlever
     * @throws NullPointerException Renvoie cette exception si l'aéroport à enlever est null.
     */
    public void removeAeroport(Aeroport aeroport) throws NullPointerException {
        if (aeroport != null) {
            int i = 0;
            boolean trouve = false;
            
            while (i < this.listeAeroports.size() && !trouve) {
                if (aeroport.equals(this.listeAeroports.get(i))) {
                    trouve = true;
                    this.listeAeroports.remove(i);
                }
                i++;
            }
        } else {
            throw new NullPointerException("Erreur removeAeroport : l'aeroport en paramètre est null.");
        }
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Departement
     */
    public String toString() {
        return "Departement [idDep=" + this.idDep + ", nomDep=" + this.nomDep + ", invesCulturel=" + this.invesCulturel2019 + "]";
    }
}
