package model.data;

/**
 * Classe qui permet de créer un objet "aéroport" pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 */
public class Aeroport {
    
    /** nom de l'aéroport */
    private String nom;

    /** adresse de l'aéroport */
    private String adresse;

    /** Le département dans lequel se trouve l'aéroport (clé étrangère) */
    private Departement leDepartement;

    /**
     * Constructeur de la classe Aeroport
     * @param nom nom de l'aéroport
     * @param adresse adresse de l'aéroport
     * @param leDepartement Le département dans lequel se trouve l'aéroport
     * @throws NullPointerException Renvoie cette Exception si un des 2 paramètres est null
     */
    public Aeroport(String nom, String adresse, Departement leDepartement) throws NullPointerException {
        if (nom != null && adresse != null && leDepartement != null) {
            this.nom = nom;
            this.adresse = adresse;
            this.leDepartement = leDepartement;
        } else {
            throw new NullPointerException("Erreur Aeroport : Un des 3 paramètres est null.");
        }
    }

    /**
     * Permet de vérifier l'égalité entre 2 aéroports
     * @param autreAeroport un autre aéroport
     * @return true si l'aéroport est égal à un autre, false sinon
     * @throws NullPointerException Renvoie cette Exception si l'autre aéroport est null
     */
    public boolean equals(Aeroport autreAeroport) throws NullPointerException {
        boolean ret = false;

        if (autreAeroport != null) {
            if (this.nom.equals(autreAeroport.nom) && this.adresse.equals(autreAeroport.adresse)) {
                ret = true;
            }
        } else {
            throw new NullPointerException("Erreur equals : l'autre aéroport est null.");
        }
        return ret;
    }

    /**
     * Renvoie le nom de l'aéroport
     * @return le nom de l'aéroport
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Renvoie l'adresse de l'aéroport
     * @return l'adresse de l'aéroport
     */
    public String getAdresse() {
        return this.adresse;
    }

    /**
     * Renvoie le département de l'aéroport
     * @return le département de l'aéroport
     */
    public Departement getLeDepartement() {
        return this.leDepartement;
    }

    /**
     * Permet de redéfinir le nom de l'aéroport
     * @param nom le nom de l'aéroport
     * @throws NullPointerException Renvoie cette Exception si le nom est null. 
     */
    public void setNom(String nom) throws NullPointerException {
        if (nom != null) {
            this.nom = nom;
        } else {
            throw new NullPointerException("Erreur setNom : Le nom en paramètre est null.");
        }
    }

    /**
     * Permet de redéfinir l'adresse de l'aéroport
     * @param adresse l'adresse de l'aéroport
     * @throws NullPointerException Renvoie cette Exception si l'adresse est null.
     */
    public void setAdresse(String adresse) throws NullPointerException {
        if (adresse != null) {
            this.adresse = adresse;
        } else {
            throw new NullPointerException("Erreur setAdresse : L'adresse en paramètre est null.");
        }
    }

    /**
     * Permet de redéfinir le département 
     * @param leDep le département 
     * @throws NullPointerException Renvoie cette Exception si le département est null.
     */
    public void setLeDepartement(Departement leDep) throws NullPointerException {
        if (leDep != null) {
            this.leDepartement = leDep;
        } else {
            throw new NullPointerException("Erreur setLeDepartement : le département est null.");
        }
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Aeroport
     */
    public String toString() {
        return "Aeroport [nom=" + this.nom + ", adresse=" + this.adresse + ", leDepartement=" + this.leDepartement.getIdDep() + "]";
    }    
}
