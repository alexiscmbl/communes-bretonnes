package model.data;

/**
 * Classe qui permet de créer un objet "année" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class Annee {
    
    /** année  */
    private int annee;

    /** taux d'inflation */
    private float tauxInflation;

    /**
     * Constructeur de la classe Annee
     * @param annee l'année
     * @param tauxInflation le taux d'inflation
     * @throws IllegalArgumentException Renvoie cette Exception si l'année est invalide (annee < 0).
     */
    public Annee(int annee, float tauxInflation) throws IllegalArgumentException {
        if (annee >= 0) {
            this.annee = annee;
            this.tauxInflation = tauxInflation;
        } else {
            throw new IllegalArgumentException("Erreur Annee : L'année est invalide.");
        }
    }

    /**
     * Permet de calculer le taux d'inflation entre 2 année 
     * @param autreAnnee une autre Annee
     * @return Renvoie le taux d'évolution du taux d'inflation
     * @throws NullPointerException Renvoie cette Exception si l'autre Annee est null.
     */
    public float calculeEvolutionTauxInflation(Annee autreAnnee) throws NullPointerException {
        float ret = 0;

        if (autreAnnee != null) {
            //On vérifie si le taux d'inflation de l'année est différent de 0
            if (this.tauxInflation != 0) {
                ret = ((this.tauxInflation - autreAnnee.tauxInflation) / this.tauxInflation) * 100;
            }

        } else {
            throw new NullPointerException("Erreur calculeEvolutionTauxInflation : L'autre année en paramètre est null.");
        }
        return ret;
    }

    /**
     * Permet de vérifier l'égalité entre 2 Années
     * @param autreAnnee une autre année
     * @return true si les 2 années sont égales, false sinon
     * @throws NullPointerException Renvoie cette Exception si l'autre Annee est null.
     */
    public boolean equals(Annee autreAnnee) throws NullPointerException {
        boolean ret = false;

        if (autreAnnee != null) {
            if (this.annee == autreAnnee.annee && this.tauxInflation == autreAnnee.tauxInflation) {
                ret = true;
            }
        } else {
            throw new NullPointerException("Erreur equals : L'autre année en paramètre est null.");
        }
        return ret;
    }


    /**
     * Renvoie l'années
     * @return l'année
     */
    public int getAnnee() {
        return this.annee;
    }

    /**
     * Renvoie le taux d'inflation
     * @return le taux d'inflation
     */
    public float getTauxInflation() {
        return this.tauxInflation;
    }
    
    /**
     * Permet de redéfinir l'année
     * @param annee l'année
     * @throws IllegalArgumentException Renvoie cette Exception si l'année est invalide (annee < 0).
     */
    public void setAnnee(int annee) throws IllegalArgumentException {
        if (annee >= 0) {
            this.annee = annee;
        } else {
            throw new IllegalArgumentException("Erreur setAnnee : L'année est invalide.");
        }
    }

    /**
     * Permet de redéfinir le taux d'inflation
     * @param tauxInflation le taux d'inflation
     */
    public void setTauxInflation(float tauxInflation) {
        this.tauxInflation = tauxInflation;
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Annee
     */
    public String toString() {
        return "Annee [annee=" + this.annee + ", tauxInflation=" + this.tauxInflation + "]";
    }    
}
