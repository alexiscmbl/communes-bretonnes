package model.dao;
import model.data.*;
import java.util.ArrayList;

/**
 * Classe qui Utilise les différentes classes de DAO et de Data pour créer un modèle pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class Model {
    
    /** Liste qui stocke les départements de Bretagne */
    private ArrayList<Departement> lesDepartements;

    /** DAO des départements */
    private DepartementDAO departementDAO;

    /** DAO des communes */
    private CommuneDAO communeDAO;

    /** DAO des aéroports */
    private AeroportDAO aeroportDAO;

    /** DAO des années */
    private AnneeDAO anneeDAO;

    /** DAO des années des communes */
    private CommuneAnneeDAO communeAnneeDAO;

    /** DAO des gares */
    private GareDAO gareDAO;

    /** DAO des User */
    private UserDAO userDAO;

    /**
     * Constructeur du Model
     */
    public Model() {
        //On instancie les objets DAO à partir de la BDD sauf Gare et CommuneAnnee (ils dépendent du département choisi)
        this.departementDAO = new DepartementDAO();
        this.lesDepartements = this.departementDAO.findAll();

        this.communeDAO = new CommuneDAO(lesDepartements);
        this.aeroportDAO = new AeroportDAO(lesDepartements);

        this.anneeDAO = new AnneeDAO();

        this.userDAO = new UserDAO();
    }

    /**
     * Renvoie la liste des départements de Bretagne
     * @return la liste des départements
     */
    public ArrayList<Departement> getDepartements() {
        return this.lesDepartements;
    }

    /**
     * Renvoie la DAO des départements
     * @return la DAO
     */
    public DepartementDAO getDepartementDAO() {
        return this.departementDAO;
    }

    /**
     * Renvoie la DAO des communes
     * @return la DAO
     */
    public CommuneDAO getCommuneDAO() {
        return this.communeDAO;
    }

    /**
     * Renvoie la DAO des années des communes
     * @return la DAO
     */
    public CommuneAnneeDAO getCommuneAnneeDAO() {
        return this.communeAnneeDAO;
    }

    /**
     * Renvoie la DAO des années
     * @return la DAO
     */
    public AnneeDAO getAnneeDAO() {
        return this.anneeDAO;
    }

    /**
     * Renvoie la DAO des gares
     * @return la DAO
     */
    public GareDAO getGareDAO() {
        return this.gareDAO;
    }

    /**
     * Renvoie la DAO des aéroports
     * @return la DAO
     */
    public AeroportDAO getAeroportDAO() {
        return this.aeroportDAO;
    }

    /**
     * Permet d'initialiser les années communes en fonction d'une liste de commune
     * @param lesCommunes une liste de communes
     */
    public void setCommuneAnneeDAO(ArrayList<Commune> lesCommunes) {
        this.communeAnneeDAO = new CommuneAnneeDAO(lesCommunes);
    }

    /**
     * Permet d'initialiser les gares en fonction d'une liste de commune
     * @param lesCommunes une liste de communes
     */
    public void setGareDAO(ArrayList<Commune> lesCommunes) {
        this.gareDAO = new GareDAO(lesCommunes);
    }

    /**
     * Renvoie la DAO des user
     * @return la DAO
     */
    public UserDAO getUserDAO() {
        return this.userDAO;
    }
}
