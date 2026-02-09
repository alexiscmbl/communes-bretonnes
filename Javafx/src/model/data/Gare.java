package model.data;

/**
 * Classe permettant de créer un objet "gare" pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 */
public class Gare {

    /** Code de la gare */
    private int codeGare;

    /** Nom de la gare */
    private String nomGare;

    /** La gare est fret ou pas */
    private boolean estFret;

    /** La gare est voyageur ou pas */
    private boolean estVoyageur;

    /** la commune de la gare */
    private Commune laCommune;

    /**
     * Constructeur de la classe Gare
     * @param codeGare Code de la gare
     * @param nomGare  Nom de la gare
     * @param laCommune la commune de la gare
     * @param estFret Booléen pour savoir si la gare est fret
     * @param estVoyageur Booléen pour savoir si la gare est voyageur
     * @throws NullPointerException Renvoie cette Exception si le nom de la gare est null
     * @throws IllegalArgumentException Renvoie cette Exception si le code de la gare est négatif
     */
    public Gare(int codeGare, String nomGare, Commune laCommune, boolean estFret, boolean estVoyageur) throws NullPointerException, IllegalArgumentException {
        if (codeGare >= 0) {
            if (nomGare != null && laCommune != null) {
                this.codeGare = codeGare;
                this.nomGare = nomGare;
                this.laCommune = laCommune;
                this.estFret = estFret;
                this.estVoyageur = estVoyageur;
            } else {
                throw new NullPointerException("Erreur Gare : Un des paramètres est null.");
            }
        } else {
            throw new IllegalArgumentException("Erreur Gare : Code de gare invalide.");
        }
    }

    /**
     * Permet de vérifier l'égalité entre 2 gares
     * @param autreGare une autre gare
     * @return true si la gare est égale à une autre, false sinon
     * @throws NullPointerException Renvoie cette Exception si l'autre gare est null
     */
    public boolean equals(Gare autreGare) throws NullPointerException {
        boolean ret = false;

        if (autreGare != null) {
            if (this.codeGare == autreGare.codeGare && this.nomGare == autreGare.nomGare && this.estFret == autreGare.estFret && this.estVoyageur == autreGare.estVoyageur) {
                ret = true;
            }
        } else {
            throw new NullPointerException("Erreur equals : L'autre gare en paramètre est null.");
        }

        return ret;
    }

    /**
     * Renvoie le code de la gare
     * @return le code de la Gare
     */
    public int getCodeGare() {
        return this.codeGare;
    }

    /**
     * Renvoie le nom de la gare
     * @return le nom de la gare
     */
    public String getNomGare() {
        return this.nomGare;
    } 

    /**
     * Renvoie la commune de la gare
     * @return la commune de la gare
     */
    public Commune getCommune() {
        return this.laCommune;
    }

    /**
     * Renvoie si la gare est fret
     * @return true si elle l'est, false sinon
     */
    public boolean isEstFret() {
        return estFret;
    }

    /**
     * Renvoie si la gare est Voyageur
     * @return true si elle l'est, false sinon
     */
    public boolean isEstVoyageur() {
        return estVoyageur;
    }

    /**
     * Permet de changer la valeur de estFret
     * @param estFret booleén estFret
     */
    public void setEstFret(boolean estFret) {
        this.estFret = estFret;
    }

    /**
     * Permet de changer la valeur de estVoyageur
     * @param estVoyageur booléen estVoyageur
     */
    public void setEstVoyageur(boolean estVoyageur) {
        this.estVoyageur = estVoyageur;
    }

    /**
     * Permet de changer la valeur de codeGare
     * @param codeGare le code de la gare
     * @throws IllegalArgumentException Renvoie cette Exception si le code la gare est invalide.
     */
    public void setCodeGare(int codeGare) throws IllegalArgumentException {
        if (codeGare >= 0) {
            this.codeGare = codeGare;
        } else {
            throw new IllegalArgumentException("Erreur setCodeGare : Le code est invalide.");
        }
    }

    /**
     * Permet de changer la valeur de nomGare
     * @param nomGare le nom de la gare
     * @throws IllegalArgumentException Renvoie cette Exception si le nom de la gare est null.
     */
    public void setNomGare(String nomGare) throws NullPointerException {
        if (nomGare != null) {
            this.nomGare = nomGare;
        } else {
            throw new NullPointerException("Erreur setNomGare : Le nom est invalide.");
        }
    }

    /**
     * Permet de changer la valeur de la commune de la gare
     * @param laCommune la commune de la gare
     * @throws NullPointerException Renvoie cette Exception si la commune est null.
     */
    public void setCommune(Commune laCommune) throws NullPointerException {
        if (laCommune != null) {
            this.laCommune = laCommune;
        } else {
            throw new NullPointerException("Erreur setIdCommune : la commune est null.");
        }
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Gare
     */
    public String toString() {
        return "Gare [codeGare=" + this.codeGare + ", nomGare=" + this.nomGare + ", estFret=" + this.estFret + ", estVoyageur=" + this.estVoyageur + ", laCommune=" + this.laCommune.getIdCommune() + "]";
    }
}
