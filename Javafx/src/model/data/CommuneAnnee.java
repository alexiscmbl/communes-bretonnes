package model.data;
import model.data.exception.NotTheSameTownException;

/**
 * Classe permettant de créer un objet "CommuneAnnee" pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 */
public class CommuneAnnee {

    /** La commune */
	private Commune laCommune;

    /** L'année */
	private Annee annee;

    /** Le nombre de maisons */
	private int nbMaisons;

    /** Le nombre d'appartements */
	private int nbApparts;

    /** Le prix moyen */
	private float prixMoyen;

    /** Le prix au m2 moyen */
	private float prixM2Moyen;

    /** La surface moyenne */
	private float surfaceMoy;

    /** Les dépenses culturelles totales */
	private float depCulturellesTotales;

    /** Le budget total */
	private float budgetTotal;

    /** La population */
	private float population;

    /**
     * Constructeur de la classe CommuneAnnee
     * @param laCommune la commune
     * @param annee L'année
     * @param nbMaisons Le nombre de maisons
     * @param nbApparts Le nombre d'appartements
     * @param prixMoyen Le prix moyen
     * @param prixM2Moyen Le prix au m2 moyen
     * @param surfaceMoy La surface moyenne
     * @param depCulturellesTotales Les dépenses culturelles totales
     * @param budgetTotal Le budget total
     * @param population La population 
     * @throws IllegalArgumentException Renvoie cette Exception si un des paramètre est invalide.
     * @throws NullPointerException Renvoie cette Exception si un des paramètre est null.
     */
	public CommuneAnnee(Commune laCommune, Annee annee, int nbMaisons, int nbApparts, float prixMoyen, float prixM2Moyen, float surfaceMoy, float depCulturellesTotales, float budgetTotal, float population) throws IllegalArgumentException, NullPointerException {
        if (laCommune != null) {
            if (annee != null) {
                if (nbMaisons >= 0 && nbApparts >= 0 && prixMoyen >= 0 && prixM2Moyen >= 0 && surfaceMoy >= -1 && depCulturellesTotales >= -1 && budgetTotal >= -1 && population >= -1) {
                    this.annee = annee;
                    this.laCommune = laCommune;
                    this.budgetTotal = budgetTotal;
                    this.depCulturellesTotales = depCulturellesTotales;
                    this.nbApparts = nbApparts;
                    this.nbMaisons = nbMaisons;
                    this.surfaceMoy = surfaceMoy;
                    this.prixM2Moyen = prixM2Moyen;
                    this.prixMoyen = prixMoyen;
                    this.population = population;
                } else {
                    throw new IllegalArgumentException("Erreur CommuneAnnee : Un des paramètres est invalide.");
                }
            } else {
                throw new NullPointerException("Erreur CommuneAnnee : l'année en paramètre est null.");
            }
        } else {
            throw new NullPointerException("Erreur CommuneAnnee : la commune en paramètre est null.");
        }
	}

    /**
     * Renvoie la commune
     * @return la commune
     */
    public Commune getLaCommune() {
        return this.laCommune;
    }

    /**
     * Renvoie l'année
     * @return l'année
     */
    public Annee getAnnee() {
        return this.annee;
    }
    /**
     * Renvoie le nombre de maisons
     * @return le nombre de maisons
     */
	public int getNbMaisons() {
		return this.nbMaisons;
	}

    /**
     * Renvoie le nombre d'appartements
     * @return le nombre d'appartements
     */
	public int getNbApparts() {
		return this.nbApparts;
	}

    /**
     * Renvoie le prix moyen
     * @return le prix moyen
     */
	public float getPrixMoyen() {
		return this.prixMoyen;
	}

    /**
     * Renvoie le prix au m2 moyen
     * @return le prix au m2 moyen
     */
	public float getPrixM2Moyen() {
		return this.prixM2Moyen;
	}

    /**
     * Renvoie la surface moyenne
     * @return la surface moyenne
     */
	public float getSurfaceMoy() {
		return this.surfaceMoy;
	}

    /**
     * Renvoie les dépenses culturelles totales
     * @return les dépenses culturelles totales
     */
	public float getDepCulturellesTotales() {
		return this.depCulturellesTotales;
	}

    /**
     * Renvoie le budget total
     * @return le budget total
     */
	public float getBudgetTotal() {
		return this.budgetTotal;
	}

    /**
     * Renvoie la population
     * @return la population
     */
	public float getPopulation() {
		return this.population;
	}

    /**
     * Permet de redéfinir la commune
     * @param laCommune la commune 
     * @throws NullPointerException renvoie cette Exception si la commune est null.
     */
    public void setLaCommune(Commune laCommune) throws NullPointerException {
        if (laCommune != null) {
            this.laCommune = laCommune;
        } else {
            throw new NullPointerException("Erreur setCommune : la commune est null."); 
        }
    }

    /**
     * Permet de redéfinir l'année
     * @param annee l'année 
     * @throws NullPointerException renvoie cette Exception si l'année est null.
     */
    public void setAnnee(Annee annee) throws NullPointerException {
        if (annee != null) {
            this.annee = annee;
        } else {
            throw new NullPointerException("Erreur setAnnee : L'année en paramètre est null."); 
        }
    }

    /**
     * Change le nombre de maisons
     * @param nbmaisons le nombre de maisons
     * @throws IllegalArgumentException Renvoie cette Exception si le nombre de maisons est invalide.
     */
    public void setNbMaisons(int nbMaisons) throws IllegalArgumentException {
        if (nbMaisons >= 0) {
            this.nbMaisons = nbMaisons;
        } else {
            throw new IllegalArgumentException("Erreur setPopulation : Le nombre de maisons est invalide.");
        }
    }

    /**
     * Change le nombre d'appartements
     * @param nbmaisons le nombre d'appartements
     * @throws IllegalArgumentException Renvoie cette Exception si le nombre d'appartements est invalide.
     */
    public void setNbApparts(int nbApparts) throws IllegalArgumentException {
        if (nbApparts >= 0) {
            this.nbApparts = nbApparts;
        } else {
            throw new IllegalArgumentException("Erreur setPopulation : le nombre d'appartements est invalide.");
        }
    }

    /**
     * Change la population
     * @param population la population
     * @throws IllegalArgumentException Renvoie cette Exception si la population est invalide.
     */
    public void setPopulation(float population) throws IllegalArgumentException {
        if (population >= -1 || population == -1) {
            this.population = population;
        } else {
            throw new IllegalArgumentException("Erreur setPopulation : La population est invalide.");
        }
    }

    /**
     * Change le prix moyen
     * @param prixMoyen le prix moyen
     * @throws IllegalArgumentException Renvoie cette Exception si le prix moyen est invalide.
     */
	public void setPrixMoyen(float prixMoyen) throws IllegalArgumentException{
        if (prixMoyen >= 0) {
            this.prixMoyen = prixMoyen;
        } else {
            throw new IllegalArgumentException("Erreur setPrixMoyen : Le prix moyen est invalide.");
        }
	}

    /**
     * Change le prix au m2 moyen
     * @param prixM2Moyen le prix au m2 moyen
     * @throws IllegalArgumentException Renvoie cette Exception si le prix au m2 moyen est invalide.
     */
	public void setPrixM2Moyen(float prixM2Moyen) throws IllegalArgumentException{
		if (prixM2Moyen >= 0) {
            this.prixM2Moyen = prixM2Moyen;
        } else {
            throw new IllegalArgumentException("Erreur setPrixMoyen : Le prix au m2 moyen est invalide.");
        }
	}

    /**
     * Change la surface moyenne
     * @param surfaceMoy la surface moyenne
     * @throws IllegalArgumentException Renvoie cette Exception si la surface moyenne est invalide.
     */
	public void setSurfaceMoy(float surfaceMoy) throws IllegalArgumentException{
		if (surfaceMoy >= 0) {
            this.surfaceMoy = surfaceMoy;
        } else {
            throw new IllegalArgumentException("Erreur setSurfaceMoy : La surface moyenne est invalide.");
        }
	}

    /**
     * Change les dépenses culturelles totales
     * @param depCulturellesTotales les dépenses culturelles totales
     * @throws IllegalArgumentException Renvoie cette Exception si les dépenses culturelles totales sont invalides.
     */
	public void setDepCulturellesTotales(float depCulturellesTotales) throws IllegalArgumentException{
		if (depCulturellesTotales >= 0 || depCulturellesTotales == -1) {
            this.depCulturellesTotales = depCulturellesTotales;
        } else {
            throw new IllegalArgumentException("Erreur setDepCulturellestotales : les dépenses culturelles totales sont invalides.");
        }
	}

    /**
     * Change le budget total
     * @param budgetTotal le budget total
     * @throws IllegalArgumentException Renvoie cette Exception si le budget total est invalide.
     */
	public void setBudgetTotal(float budgetTotal) throws IllegalArgumentException{
		if (budgetTotal >= 0 || budgetTotal == -1) {
            this.budgetTotal = budgetTotal;
        } else {
            throw new IllegalArgumentException("Erreur setPrixMoyen : Le budget total est invalide.");
        }
	}

    /**
     * Compare le nombre d'habitations entre 2 communes
     * @param otherCommune autre commune à comparer
     * @return 1 si le nombre d'habitations est supérieurs à l'autre commune, -1 l'inverse, 0 si égal
     * @throws NullPointerException Renvoie cette Exception si otherCommune est null.
     */
    public int compareNbHabitations(CommuneAnnee otherCommune) throws NullPointerException {
        int ret = 0;

        if (otherCommune != null) {
            if (this.nbApparts + this.nbMaisons > otherCommune.nbApparts + otherCommune.nbMaisons) {
                ret = 1;
            } else if (this.nbApparts + this.nbMaisons > otherCommune.nbApparts + otherCommune.nbMaisons) {
                ret = -1;
            }
        } else {
            throw new NullPointerException("Erreur compareNbHabitations : L'autre commune est null.");
        }
        return ret;
    }

    /**
     * Calcule la "richesse" d'une commune en divisant le budget total par le nombre d'habitants
     * @return le "budget total" estimé par habitant
     */
    public float calculeBudgetParHabitant() {
        float ret = 0;

        if (this.population != 0) {
            ret = this.budgetTotal / this.population;
        }
        return ret;
    }

    /**
     * Calcule le taux d'évolution de la population par rapport à une autre année
     * @param CommuneAutreAnnee Commune l'année précédente
     * @return le taux d'évolution de la population
     * @throws NullPointerException Renvoie cette Exception si la commune d'une autre année est null.
     * @throws NotTheSameTownException Renvoie cette Exception si la commune d'une autre année est différente de la commune actuelle.
     */
    public float calculeEvolutionPopulation(CommuneAnnee communeAutreAnnee) throws NullPointerException, NotTheSameTownException {
        float ret = 0;

        if (communeAutreAnnee != null) {
            if (communeAutreAnnee.laCommune == this.laCommune) {

                //On vérifie si la population de l'autre commune n'est pas égale à 0 ou -1
                if (communeAutreAnnee.population != -1 && communeAutreAnnee.population != 0) {
                    ret = ((this.population - communeAutreAnnee.population) / communeAutreAnnee.population) * 100;
                }

            } else {
                throw new NotTheSameTownException("Erreur calculeEvolutionPopulation : La commune en paramètre est différente de la commune actuelle.");
            }
        } else {
            throw new NullPointerException("Erreur calculeEvolutionPopulation : La commune en paramètre est null.");
        }
        return ret;
    }

    /**
     * Calcule le taux d'évolution du prix moyen par rapport à une autre année
     * @param CommuneAutreAnnee Commune l'année précédente
     * @return le taux d'évolution du prix moyen
     * @throws NullPointerException Renvoie cette Exception si la commune d'une autre année est null.
     * @throws NotTheSameTownException Renvoie cette Exception si la commune d'une autre année est différente de la commune actuelle.
     */
    public float calculeEvolutionPrixMoyen(CommuneAnnee communeAutreAnnee) throws NullPointerException, NotTheSameTownException {
        float ret = 0;

        if (communeAutreAnnee != null) {
            if (communeAutreAnnee.laCommune == this.laCommune) {
                
                //On vérifie si le prix moyen de l'autre commune n'est pas égale à 0 ou -1
                if (communeAutreAnnee.prixMoyen != -1 && communeAutreAnnee.prixMoyen != 0) {
                    ret = ((this.prixMoyen - communeAutreAnnee.prixMoyen) / communeAutreAnnee.prixMoyen) * 100;
                }

            } else {
                throw new NotTheSameTownException("Erreur calculeEvolutionPrixMoyen : La commune en paramètre est différente de la commune actuelle.");
            }
        } else {
            throw new NullPointerException("Erreur calculeEvolutionPrixMoyen : La commune en paramètre est null.");
        }
        return ret;
    }

    /**
     * Calcule le taux d'évolution du prix au m2 moyen par rapport à une autre année
     * @param CommuneAutreAnnee Commune l'année précédente
     * @return le taux d'évolution du prix au m2 moyen
     * @throws NullPointerException Renvoie cette Exception si la commune d'une autre année est null.
     * @throws NotTheSameTownException Renvoie cette Exception si la commune d'une autre année est différente de la commune actuelle.
     */
    public float calculeEvolutionPrixM2Moyen(CommuneAnnee communeAutreAnnee) throws NullPointerException, NotTheSameTownException {
        float ret = 0;

        if (communeAutreAnnee != null) {
            if (communeAutreAnnee.laCommune == this.laCommune) {
                                
                //On vérifie si le prix au m2 moyen de l'autre commune n'est pas égale à 0 ou -1
                if (communeAutreAnnee.prixM2Moyen != -1 && communeAutreAnnee.prixM2Moyen != 0) {
                    ret = ((this.prixM2Moyen - communeAutreAnnee.prixM2Moyen) / communeAutreAnnee.prixM2Moyen) * 100;
                }
                
            } else {
                throw new NotTheSameTownException("Erreur calculeEvolutionPrixM2Moyen : La commune en paramètre est différente de la commune actuelle.");
            }
        } else {
            throw new NullPointerException("Erreur calculeEvolutionPrixM2Moyen : La commune en paramètre est null.");
        }
        return ret;
    }

    /**
     * Calcule le taux d'évolution de la surface moyenne par rapport à une autre année
     * @param CommuneAutreAnnee Commune l'année précédente
     * @return le taux d'évolution de la surface moyenne
     * @throws NullPointerException Renvoie cette Exception si la commune d'une autre année est null.
     * @throws NotTheSameTownException Renvoie cette Exception si la commune d'une autre année est différente de la commune actuelle.
     */
    public float calculeEvolutionSurfaceMoy(CommuneAnnee communeAutreAnnee) throws NullPointerException, NotTheSameTownException {
        float ret = 0;

        if (communeAutreAnnee != null) {
            if (communeAutreAnnee.laCommune == this.laCommune) {
                                
                //On vérifie si la surface moyenne de l'autre commune n'est pas égale à 0 ou -1
                if (communeAutreAnnee.surfaceMoy != -1 && communeAutreAnnee.surfaceMoy != 0) {
                    ret = ((this.surfaceMoy - communeAutreAnnee.surfaceMoy) / communeAutreAnnee.surfaceMoy) * 100;
                }
                
            } else {
                throw new NotTheSameTownException("Erreur calculeEvolutionSurfaceMoy : La commune en paramètre est différente de la commune actuelle.");
            }
        } else {
            throw new NullPointerException("Erreur calculeEvolutionSurfaceMoy : La commune en paramètre est null.");
        }
        return ret;
    }

    /**
     * Calcule le taux d'évolution des dépenses culturelles totales par rapport à une autre année
     * @param CommuneAutreAnnee Commune l'année précédente
     * @return le taux d'évolution des dépenses culturelles totales
     * @throws NullPointerException Renvoie cette Exception si la commune d'une autre année est null.
     * @throws NotTheSameTownException Renvoie cette Exception si la commune d'une autre année est différente de la commune actuelle.
     */
    public float calculeEvolutiondepCulturellesTotales(CommuneAnnee communeAutreAnnee) throws NullPointerException, NotTheSameTownException {
        float ret = 0;

        if (communeAutreAnnee != null) {
            if (communeAutreAnnee.laCommune == this.laCommune) {
                                
                //On vérifie si les dépenses culturelles totales de l'autre commune n'est pas égale à 0 ou -1
                if (communeAutreAnnee.depCulturellesTotales != -1 && communeAutreAnnee.depCulturellesTotales != 0) {
                    ret = ((this.depCulturellesTotales - communeAutreAnnee.depCulturellesTotales) / communeAutreAnnee.depCulturellesTotales) * 100;
                }
                
            } else {
                throw new NotTheSameTownException("Erreur calculeEvolutiondepCulturellesTotales : La commune en paramètre est différente de la commune actuelle.");
            }
        } else {
            throw new NullPointerException("Erreur calculeEvolutiondepCulturellesTotales : La commune en paramètre est null.");
        }
        return ret;
    }

    /**
     * Calcule le taux d'évolution du budget total par rapport à une autre année
     * @param CommuneAutreAnnee Commune l'année précédente
     * @return le taux d'évolution du budget total
     * @throws NullPointerException Renvoie cette Exception si la commune d'une autre année est null.
     * @throws NotTheSameTownException Renvoie cette Exception si la commune d'une autre année est différente de la commune actuelle.
     */
    public float calculeEvolutionBudgetTotal(CommuneAnnee communeAutreAnnee) throws NullPointerException, NotTheSameTownException {
        float ret = 0;

        if (communeAutreAnnee != null) {
            if (communeAutreAnnee.laCommune == this.laCommune) {
                                
                //On vérifie si le budget total de l'autre commune n'est pas égale à 0 ou -1
                if (communeAutreAnnee.budgetTotal != -1 && communeAutreAnnee.budgetTotal != 0) {
                    ret = ((this.budgetTotal - communeAutreAnnee.budgetTotal) / communeAutreAnnee.budgetTotal) * 100;
                }
                
            } else {
                throw new NotTheSameTownException("Erreur calculeEvolutionBudgetTotal : La commune en paramètre est différente de la commune actuelle.");
            }
        } else {
            throw new NullPointerException("Erreur calculeEvolutionBudgetTotal : La commune en paramètre est null.");
        }
        return ret;
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Gare
     */
    public String toString() {
        return "CommuneAnnee [commune=" + this.laCommune + ", annee=" + this.annee.getAnnee() + "]";
    }

}
