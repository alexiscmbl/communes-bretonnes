package model.data;
import model.data.exception.WrongZipCodeException;
import java.util.ArrayList;

/**
 * Classe qui permet de créer un objet "commune" pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 */
public class Commune {

	/** Liste des communes voisines */
	private ArrayList<Commune> listeCommunesVoisines;

	/** Liste des gares de la ville */
	private ArrayList<Gare> gares;

	/** Collection des années de la commune */
	private ArrayList<CommuneAnnee> lesAnneesCommunes;

	/** identifiant de la commune */
	private int idCommune;

	/** nom de la commune */
	private String nomCommune;

	/** Le département de la commune */
	private Departement leDep;

	/**
	 * Constructeur qui initialise une Commune et les informations d'une commune
	 * @param idCommune numéro d'identification d'une commune
	 * @param nomCommune nom de la Commune
	 * @param leDep Le département de la commune
	 * @throws NullPointerException Renvoie cette exception si le parametre est null ou si un objet de la liste est null.
	 * @throws WrongZipCodeException Renvoie cette exception si la l'idCommune n'est pas correcte.
	 */
	public Commune(int idCommune, String nomCommune, Departement leDep) throws NullPointerException, WrongZipCodeException {
		if (this.verifieIdCommune(idCommune)) {
			if (nomCommune != null && leDep != null) {
				this.leDep = leDep;
				this.nomCommune = nomCommune;
				this.idCommune = idCommune;
				this.listeCommunesVoisines = new ArrayList<Commune>();
				this.gares = new ArrayList<Gare>();
				this.lesAnneesCommunes = new ArrayList<CommuneAnnee>();
			} else {
				throw new NullPointerException("Erreur Commune : un des parametres est null");
			}
		} else {
			throw new WrongZipCodeException("Erreur Commune : L'idCommune n'est pas correcte");
		}
	}

	/**
	 * Permet de vérifier si le contenu d'une liste de CommuneAnnee est valide
	 * @param liste une liste de CommuneAnnee
	 * @return true si la liste est valide, false sinon
	 */
	private boolean verifieListeAnneeCommunes(ArrayList<CommuneAnnee> liste, int idCommune) {
		boolean ret = true;
		int i = 0;

		while (i < liste.size() && ret) {
			if (liste.get(i) == null || liste.get(i).getLaCommune().getIdCommune() != idCommune) {
				ret = false;
			}
			i++;
		}
		return ret;
	}

	/**
	 * Permet de vérifier si l'id de la commune est valide
	 * @param idCommune l'id de la commune 
	 * @return true si il est valide, false sinon
	 */
	private boolean verifieIdCommune(int idCommune) {
		boolean ret = false;

		if ((Integer.toString(idCommune).startsWith("56") || Integer.toString(idCommune).startsWith("35") || Integer.toString(idCommune).startsWith("22") || Integer.toString(idCommune).startsWith("29")) && Integer.toString(idCommune).length() == 5) {
			ret = true;
		}
		return ret;
	}

	/**
	 * Permet de vérifier si le contenu d'une liste de Gare est valide
	 * @param liste une liste de Gare
	 * @return true si la liste est valide, false sinon
	 */
	private boolean verifieListeGare(ArrayList<Gare> liste) {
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
	 * Permet de vérifier si le contenu d'une liste de Commune est valide
	 * @param voisines les voisines
	 * @return true si la liste est valide, false sinon
	 */
	private boolean verifieListeVoisines(ArrayList<Commune> voisines) {
		boolean ret = true;
		int i = 0;

		while (i < voisines.size() && ret) {
			if (voisines.get(i) == null) {
				ret = false;
			}
			i++;
		}
		return ret;
	}

	/**
	 * Permet de vérifier l'égalité entre 2 communes
	 * @param autreCommune une autre commune
	 * @return true si la commune est égale à l'autre
	 * @throws NullPointerException Renvoie cette exception si l'autre commune est null
	 */
	public boolean equals(Commune autreCommune) throws NullPointerException {
		boolean ret = false;

		if (autreCommune != null) {
			if (this.idCommune == autreCommune.idCommune && this.nomCommune.equalsIgnoreCase(autreCommune.nomCommune)) {
				ret= true;
			}
		} else {
			throw new NullPointerException("Erreur equals : La commune en paramètre est null.");
		}
		return ret;
	}

	/**
	 * Permet d'obtenir l'id de la Commune
	 * @return l'id de la Commune
	 */
	public int getIdCommune() {
		return this.idCommune;
	}

	/**
	 * Permet d'obtenir le nom de la commune
	 * @return l'id de la commune
	 */
	public String getNomCommune() {
		return this.nomCommune;
	}

	/**
	 * Permet d'obtenir les voisins
	 * @return les voisins
	 */
	public ArrayList<Commune> getVoisins() {
		return this.listeCommunesVoisines;
	}

	/**
	 * Permet d'obtenir les gares
	 * @return les gares
	 */
	public ArrayList<Gare> getGares() {
		return this.gares;
	}

	/**
	 * Renvoie le département associé à la commune
	 * @return le du département associé à la commune
	 */
	public Departement getLeDep() {
		return this.leDep;
	}

	/**
	 * Renvoie les Années Communes associés
	 * @return les Années Communes associés
	 */
	public ArrayList<CommuneAnnee> getLesAnneesCommunes() {
		return this.lesAnneesCommunes;
	}

	/**
	 * Permet de redéfinir l'id de la commune
	 * @param idCommune l'id de la commune
	 * @throws IllegalArgumentException Renvoie cette Exception si l'id est invalide.
	 */
	public void setIdCommune(int idCommune) throws WrongZipCodeException {
		if (this.verifieIdCommune(idCommune)) {
			this.idCommune = idCommune;
		} else {
			throw new WrongZipCodeException("Erreur setIdCommune : l'id de la commune est invalide.");
		}
	}

	/**
	 * Permet de redéfinir le nom de la commune
	 * @param nomCommune le nom de la commune
	 * @throws NullPointerException Renvoie cette Exception si le nom de la commune est null.
	 */
	public void setNomCommune(String nomCommune) throws NullPointerException {
		if (nomCommune != null) {
			this.nomCommune = nomCommune;
		} else {
			throw new NullPointerException("Erreur setNomCommune : Le nom de la commune est null.");
		}
	}

	/**
	 * Permet de modifier le département associé à la commune
	 * @param leDep le département associé à la commune
	 * @throws NullPointerException Renvoie cette Exception si le département est null
	 */
	public void setLeDep(Departement leDep) throws NullPointerException {
		if (leDep != null) {
			this.leDep = leDep;
		} else {
			throw new NullPointerException("Erreur setLeDep : le département est null.");
		}
	}

	/**
	 * Permet de modifier la liste des communes voisines
	 * @param listeCommunesVoisines la liste des communes voisines
	 * @throws NullPointerException Renvoie cette Exception si le paramètre est null.
	 */
	public void setListeCommunesVoisines(ArrayList<Commune> listeCommunesVoisines) throws NullPointerException {
		if (listeCommunesVoisines != null) {
			if (this.verifieListeVoisines(listeCommunesVoisines)) {
				this.listeCommunesVoisines = listeCommunesVoisines;
			} else {
				throw new NullPointerException("Erreur setListeCommunesVoisines : Un des objets de la liste est null.");
			}
		} else {
			throw new NullPointerException("Erreur setListeCommunesVoisines : La liste des voisins est null.");
		}
	}

	/**
	 * Permet de modifier la liste des gares
	 * @param gares la liste des gares
	 * @throws NullPointerException Renvoie cette Exception si le paramètre est null.
	 */
	public void setGares(ArrayList<Gare> gares) throws NullPointerException {
		if (gares != null) {
			if (this.verifieListeGare(gares)) {
				this.gares = gares;
			} else {
				throw new NullPointerException("Erreur setGares : Un des objets de la liste est null.");
			}
		} else {
			throw new NullPointerException("Erreur setGares : la liste de gares est null.");
		}
	}

	/**
	 * Permet de modifier la liste des Années de la commune
	 * @param lesAnneesCommunes la liste des Années de la commune
	 * @throws NullPointerException Renvoie cette Exception si le paramètre est null.
	 */
	public void setLesAnneesCommunes(ArrayList<CommuneAnnee> lesAnneesCommunes) throws NullPointerException {
		if (lesAnneesCommunes != null) {
			if (this.verifieListeAnneeCommunes(lesAnneesCommunes, this.idCommune)) {
				this.lesAnneesCommunes = lesAnneesCommunes;
			} else {
				throw new NullPointerException("Erreur setLesAnneesCommunes : Un des objets de la liste est null ou invalide.");
			}
		} else {
			throw new NullPointerException("Erreur setLesAnneesCommunes : La liste d'années de la commune est null.");
		}
	}


	/**
	 * Permet d'ajouter une commune dans la liste commune voisines
	 * @param com La commune à ajouter aux communes voisines
	 * @throws NullPointerException Renvoie cette exception si la commune est null
	 */
	public void addCommuneVoisine(Commune com) throws NullPointerException {
		if (com != null) {
			this.listeCommunesVoisines.add(com);
		} else {
			throw new NullPointerException("Erreur addCommuneVoisine : La commune en paramètre est null");
		}
	}

	/**
	 * Permet de retirer une commune de la liste des communes voisines
	 * @param com La commune à retirer
	 * @throws NullPointerException Renvoie cette Exception si la commune est null.
	 */
	public void removeCommuneVoisine(Commune com) throws NullPointerException {
		if (com != null) {
			int i = 0;
			boolean trouve = false;

			//On cherche la commune à retirer
			while (i < this.listeCommunesVoisines.size() && !trouve) {
				if (this.listeCommunesVoisines.get(i).equals(com)) {
					trouve = true;
					this.listeCommunesVoisines.remove(i);
				}
				i++;
			}
		} else {
			throw new NullPointerException("Erreur addCommuneVoisine : La commune en paramètre est null");
		}
	}

	/**
	 * Permet d'ajouter une gare dans la liste des gares
	 * @param gare La gare à ajouter aux gares
	 * @throws NullPointerException Renvoie cette exception si la gare est null
	 */
	public void addGare(Gare gare) throws NullPointerException {
		if (gare != null) {
			this.gares.add(gare);
		} else {
			throw new NullPointerException("Erreur addGare : La gare en paramètre est null");
		}
	}

	/**
	 * Permet de retirer une gare de la liste des gares
	 * @param gare La gare à retirer
	 * @throws NullPointerException Renvoie cette Exception si la gare est null.
	 */
	public void removeGare(Gare gare) throws NullPointerException {
		if (gare != null) {
			int i = 0;
			boolean trouve = false;

			//On cherche la commune à retirer
			while (i < this.gares.size() && !trouve) {
				if (this.gares.get(i).equals(gare)) {
					trouve = true;
					this.gares.remove(i);
				}
				i++;
			}
		} else {
			throw new NullPointerException("Erreur removeGare : La gare en paramètre est null");
		}
	}

	/**
	 * Permet d'ajouter une CommuneAnnee dans la liste des CommuneAnnee
	 * @param laCommuneAnnee La CommuneAnnee à ajouter dans la liste des CommuneAnnee
	 * @throws NullPointerException Renvoie cette exception si la CommuneAnnee est null
	 */
	public void addCommuneAnnee(CommuneAnnee laCommuneAnnee) throws NullPointerException {
		if (laCommuneAnnee != null) {
			this.lesAnneesCommunes.add(laCommuneAnnee);
		} else {
			throw new NullPointerException("Erreur addCommuneAnnee : La CommuneAnnee en paramètre est null");
		}
	}

	/**
	 * Permet de retirer une CommuneAnnee de la liste des années communes
	 * @param laCommuneAnnee La CommuneAnnee à retirer
	 * @throws NullPointerException Renvoie cette Exception si la CommuneAnnee est null.
	 */
	public void removeCommuneAnnee(CommuneAnnee laCommuneAnnee) throws NullPointerException {
		if (laCommuneAnnee != null) {
			int i = 0;
			boolean trouve = false;

			//On cherche la commune à retirer
			while (i < this.lesAnneesCommunes.size() && !trouve) {
				if (this.lesAnneesCommunes.get(i).equals(laCommuneAnnee)) {
					trouve = true;
					this.lesAnneesCommunes.remove(i);
				}
				i++;
			}
		} else {
			throw new NullPointerException("Erreur removeCommuneAnnee : La CommuneAnnee en paramètre est null");
		}
	}

	/**
	 * Permet de savoir combien de Gare de type fret il y a dans la commune
	 * @return le nombre de gare fret
	 */
	public int howManyGareFret(){
		int ret = 0;

		for(Gare gare : this.gares){
			if (gare.isEstFret()) {
				ret += 1;
			}
		}
		return ret ;
	}

	/**
	 * Permet de savoir combien de Gare de type voyageur il y a dans la commune
	 * @return le nombre de gare voyageur
	 */
	public int howManyGareVoyageur(){
		int ret = 0;

		for(Gare gare : this.gares){
			if (gare.isEstVoyageur()) {
				ret += 1;
			}
		}
		return ret;
	}

	/**
     * ToString permettant d'afficher l'objet "Commune"
     */
	public String toString() {
		return "Commune [idCommune=" + idCommune + ", nomCommune=" + nomCommune + ", leDep=" + leDep.getIdDep() + "]";
	}
}
