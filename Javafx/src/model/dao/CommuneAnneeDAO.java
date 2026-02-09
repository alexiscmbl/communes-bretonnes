package model.dao;

import model.data.Annee;
import model.data.Commune;
import model.data.CommuneAnnee;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table donneesannuelles de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class CommuneAnneeDAO extends DAO<CommuneAnnee>{

    /** Liste des communes */
    ArrayList<Commune> lesCommunes;

    /**
     * Constructeur de CommuneAnneeDAO
     * @param lesCommunes liste des communes
     */
    public CommuneAnneeDAO(ArrayList<Commune> lesCommunes) {
        this.lesCommunes = lesCommunes;
    }
    
    /**
     * Permet de Récupérer tous les objets CommuneAnnee de la BDD
     * @return Une liste d'objet
     */
    public ArrayList<CommuneAnnee> findAll() {
        ArrayList<CommuneAnnee> ret = new ArrayList<CommuneAnnee>();

        String query = "SELECT * FROM donneesannuelles;";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int lAnnee = Integer.parseInt(result.getString("lAnnee"));
                int laCommune = Integer.parseInt(result.getString("laCommune"));
                int nbMaison = Integer.parseInt(result.getString("nbMaison"));
                int nbAppart = Integer.parseInt(result.getString("nbAppart"));
                float prixMoyen = Float.parseFloat(result.getString("prixMoyen"));
                float prixM2Moyen = Float.parseFloat(result.getString("prixM2Moyen"));
                float SurfaceMoy = Float.parseFloat(result.getString("SurfaceMoy"));
                float depensesCulturellesTotales = Float.parseFloat(result.getString("depensesCulturellesTotales"));
                float budgetTotal = Float.parseFloat(result.getString("budgetTotal"));
                float population = Float.parseFloat(result.getString("population"));

                //On crée un objet année
                AnneeDAO anneeDAO = new AnneeDAO();
                Annee annee = anneeDAO.findByAnnee(lAnnee);

                Commune commune = this.findCommune(laCommune);



                //On crée l'objet et on le rajoute à la liste
                CommuneAnnee communeAnnee = new CommuneAnnee(commune, annee, nbMaison, nbAppart, prixMoyen, prixM2Moyen, SurfaceMoy, depensesCulturellesTotales, budgetTotal, population); 
                ret.add(communeAnnee);
                commune.addCommuneAnnee(communeAnnee);

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer une CommuneAnnee spécifique de la BDD grâce à son id
     * @param id id de la Commune
     * @param annee année des données
     * @return l'objet CommuneAnnee
     */
    public CommuneAnnee findByIdCommuneAndAnnee(int idCommune, int annee) {
        CommuneAnnee ret = null;

        String query = "SELECT * FROM donneesannuelles WHERE laCommune = " + idCommune + " AND lAnnee = " + annee + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int lAnnee = Integer.parseInt(result.getString("lAnnee"));
                int laCommune = Integer.parseInt(result.getString("laCommune"));
                int nbMaison = Integer.parseInt(result.getString("nbMaison"));
                int nbAppart = Integer.parseInt(result.getString("nbAppart"));
                float prixMoyen = Float.parseFloat(result.getString("prixMoyen"));
                float prixM2Moyen = Float.parseFloat(result.getString("prixM2Moyen"));
                float SurfaceMoy = Float.parseFloat(result.getString("SurfaceMoy"));
                float depensesCulturellesTotales = Float.parseFloat(result.getString("depensesCulturellesTotales"));
                float budgetTotal = Float.parseFloat(result.getString("budgetTotal"));
                float population = Float.parseFloat(result.getString("population"));

                //On crée un objet année
                AnneeDAO anneeDAO = new AnneeDAO();
                Annee uneAnnee = anneeDAO.findByAnnee(lAnnee);

                Commune commune = this.findCommune(laCommune);

                //On crée l'objet
                ret = new CommuneAnnee(commune, uneAnnee, nbMaison, nbAppart, prixMoyen, prixM2Moyen, SurfaceMoy, depensesCulturellesTotales, budgetTotal, population); 
                commune.addCommuneAnnee(ret);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * permet de Récupérer une liste de CommuneAnnee de la BDD grâce à l'id de la commune
     * @param idCommune l'id d'une commune
     * @return une liste de CommuneAnnee de la commune associé 
     */
    public ArrayList<CommuneAnnee> findByIdCommune(int idCommune) {
        ArrayList<CommuneAnnee> ret = new ArrayList<CommuneAnnee>();

        String query = "SELECT * FROM donneesannuelles WHERE laCommune = " + idCommune + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int lAnnee = Integer.parseInt(result.getString("lAnnee"));
                int laCommune = Integer.parseInt(result.getString("laCommune"));
                int nbMaison = Integer.parseInt(result.getString("nbMaison"));
                int nbAppart = Integer.parseInt(result.getString("nbAppart"));
                float prixMoyen = Float.parseFloat(result.getString("prixMoyen"));
                float prixM2Moyen = Float.parseFloat(result.getString("prixM2Moyen"));
                float SurfaceMoy = Float.parseFloat(result.getString("SurfaceMoy"));
                float depensesCulturellesTotales = Float.parseFloat(result.getString("depensesCulturellesTotales"));
                float budgetTotal = Float.parseFloat(result.getString("budgetTotal"));
                float population = Float.parseFloat(result.getString("population"));

                //On crée un objet année
                AnneeDAO anneeDAO = new AnneeDAO();
                Annee annee = anneeDAO.findByAnnee(lAnnee);

                Commune commune = this.findCommune(laCommune);

                //On crée l'objet et on le rajoute à la liste
                CommuneAnnee communeAnnee = new CommuneAnnee(commune, annee, nbMaison, nbAppart, prixMoyen, prixM2Moyen, SurfaceMoy, depensesCulturellesTotales, budgetTotal, population); 
                ret.add(communeAnnee);
                commune.addCommuneAnnee(communeAnnee);

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Modifier une CommuneAnnee spécifique de la BDD grâce à son id et son année (clé primaire)
     * @param communeAnnee la nouvelle communeAnnee
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int update(CommuneAnnee communeAnnee) {
        int ret = 0;

        String query = "UPDATE donneesannuelles SET nbMaison = " + communeAnnee.getNbMaisons() + ", nbAppart = " + communeAnnee.getNbApparts() + ", prixMoyen = " + communeAnnee.getPrixMoyen() + ", prixM2Moyen = " + communeAnnee.getPrixM2Moyen() + ", SurfaceMoy = " + communeAnnee.getSurfaceMoy() + ", depensesCulturellesTotales = " + communeAnnee.getDepCulturellesTotales() + ", budgetTotal = " + communeAnnee.getBudgetTotal() + ", population = " + communeAnnee.getPopulation() + " WHERE laCommune = " + communeAnnee.getLaCommune().getIdCommune() + " AND lAnnee = " + communeAnnee.getAnnee().getAnnee() + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Supprimer une CommuneAnnee spécifique de la BDD grâce à son id et son année (clé primaire)
     * @param communeAnnee la communeAnnee à supprimer
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int delete(CommuneAnnee communeAnnee) {
        int ret = 0;

        String query = "DELETE FROM donneesannuelles WHERE lAnnee = " + communeAnnee.getAnnee().getAnnee() + " AND laCommune = " + communeAnnee.getLaCommune().getIdCommune() + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);
            communeAnnee.getLaCommune().removeCommuneAnnee(communeAnnee);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Créer une nouvelle CommuneAnnee dans la BDD grâce à un objet
     * @param communeAnnee la nouvelle communeAnnee
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int create(CommuneAnnee communeAnnee) {
        int ret = 0;

        String query = "INSERT INTO donneesannuelles(lAnnee, laCommune, nbMaison, nbAppart, prixMoyen, prixM2Moyen, SurfaceMoy, depensesCulturellesTotales, budgetTotal, population) VALUES (" + communeAnnee.getAnnee().getAnnee() + ", " + communeAnnee.getLaCommune().getIdCommune() + ", " + communeAnnee.getNbMaisons() + ", " + communeAnnee.getNbApparts() + ", " + communeAnnee.getPrixMoyen() + ", " + communeAnnee.getPrixM2Moyen() + ", " + communeAnnee.getSurfaceMoy() + ", " + communeAnnee.getDepCulturellesTotales() + ", " + communeAnnee.getBudgetTotal() + ", " + communeAnnee.getPopulation() + ");";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Cherche une commune parmis une liste avec son id
     * @param idCommune l'id commune
     * @return une Commune
     */
    private Commune findCommune(int idCommune) {
        Commune ret = null;

        for (Commune com : this.lesCommunes) {
            if (com.getIdCommune() == idCommune) {
                ret = com;
            }
        }

        return ret;
    }
}
