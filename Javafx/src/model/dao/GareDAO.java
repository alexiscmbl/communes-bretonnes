package model.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import model.data.Commune;

import model.data.Gare;
/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table Gare de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class GareDAO extends DAO<Gare> {

    /** Liste des communes */
    ArrayList<Commune> lesCommunes;

    /**
     * Constructeur de GareDAO
     * @param lesCommunes la liste de communes
     */
    public GareDAO(ArrayList<Commune> lesCommunes) {
        this.lesCommunes = lesCommunes;
    }

    /**
     * Permet de Récupérer tous les objets Gare de la BDD
     * @return Une liste d'objet
     */
    public ArrayList<Gare> findAll() {
        ArrayList<Gare> ret = new ArrayList<Gare>();

        String query = "SELECT * FROM gare;";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int codeGare = Integer.parseInt(result.getString("codeGare"));
                String nomGare = result.getString("nomGare");
                boolean estFret = this.intAsBool(Integer.parseInt(result.getString("estFret")));
                boolean estVoyageur = this.intAsBool(Integer.parseInt(result.getString("estVoyageur")));
                int laCommune = Integer.parseInt(result.getString("laCommune"));

                // on crée l'objet et on rajoute à la liste

                //On cherche l'objet commune associé
                Commune commune = this.findCommune(laCommune);

                Gare gare = new Gare(codeGare, nomGare, commune, estFret, estVoyageur);
                ret.add(gare);
                commune.addGare(gare);

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer une Gare spécifique de la BDD grâce à son id
     * @param id id de la Gare
     * @return l'objet Gare
     */
    public Gare findById(int id) {
        Gare ret = null;

        String query = "SELECT * FROM gare WHERE codeGare = " + id + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int codeGare = Integer.parseInt(result.getString("codeGare"));
                String nomGare = result.getString("nomGare");
                boolean estFret = this.intAsBool(Integer.parseInt(result.getString("estFret")));
                boolean estVoyageur = this.intAsBool(Integer.parseInt(result.getString("estVoyageur")));
                int laCommune = Integer.parseInt(result.getString("laCommune"));

                // on crée l'objet Commune et Gare
                Commune commune = this.findCommune(laCommune);

                ret = new Gare(codeGare, nomGare, commune, estFret, estVoyageur);
                commune.addGare(ret);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer une liste de Gare de la BDD grâce à l'id de leur commune
     * @param idCommune l'id d'une commune
     * @return une liste de Gare de la commune associé 
     */
    public ArrayList<Gare> findByIdCommune(int idCommune) {
        ArrayList<Gare> ret = new ArrayList<Gare>();

        String query = "SELECT * FROM gare WHERE laCommune = " + idCommune + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int codeGare = Integer.parseInt(result.getString("codeGare"));
                String nomGare = result.getString("nomGare");
                boolean estFret = this.intAsBool(Integer.parseInt(result.getString("estFret")));
                boolean estVoyageur = this.intAsBool(Integer.parseInt(result.getString("estVoyageur")));
                int laCommune = Integer.parseInt(result.getString("laCommune"));

                // on crée l'objet et on le rajoute à la liste
                Commune commune = this.findCommune(laCommune);

                Gare gare = new Gare(codeGare, nomGare, commune, estFret, estVoyageur);
                ret.add(gare);
                commune.addGare(gare);

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Modifier une gare spécifique de la BDD 
     * @param gare la nouvelle commgareune
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int update(Gare gare) {
        int ret = 0;

        //Requête SQL
        String query = "UPDATE gare SET nomGare = \'" + gare.getNomGare() + "\', estFret = " + this.boolAsInt(gare.isEstFret()) + ", estVoyageur = " + this.boolAsInt(gare.isEstVoyageur()) + " WHERE codeGare = " + gare.getCodeGare() + ";";
        
        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Supprimer une gare spécifique de la BDD 
     * @param gare la gare à supprimer
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int delete(Gare gare) {
        int ret = 0;

        //Requête SQL
        String query = "DELETE FROM gare WHERE codeGare = " + gare.getCodeGare() + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);
            gare.getCommune().removeGare(gare);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Créer une nouvelle gare dans la BDD grâce à un objet
     * @param commune la nouvelle gare
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int create(Gare gare) {
        int ret = 0;

        //Requête SQL
        String query = "INSERT INTO gare(codeGare, nomGare, estFret, estVoyageur, laCommune) VALUES (" + gare.getCodeGare() + ", \'" + gare.getNomGare() + "\', " + this.boolAsInt(gare.isEstFret()) + ", " + this.boolAsInt(gare.isEstVoyageur()) + ", " + gare.getCommune().getIdCommune() + ");";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);
            gare.getCommune().removeGare(gare);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Change un booléen en un entier
     * @param bool un booléen
     * @return 1 si true, sinon 0
     */
    private int boolAsInt(boolean bool) {
        int ret = 0;

        if (bool) {
            ret = 1;
        }

        return ret;
    }

    /**
     * Change un entier en booléen
     * @param entier un entier
     * @return true si 1, false si 0
     */
    private boolean intAsBool(int entier) {
        boolean ret = false;

        if (entier == 1) {
            ret = true;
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
