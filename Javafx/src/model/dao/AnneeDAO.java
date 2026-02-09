package model.dao;

import model.data.Annee;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table Annee de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class AnneeDAO extends DAO<Annee>{
    
    /**
     * Permet de Récupérer tous les objets Annee de la BDD
     * @return Une liste d'objet
     */
    public ArrayList<Annee> findAll() {
        ArrayList<Annee> ret = new ArrayList<Annee>();

        String query = "SELECT * FROM annee;";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int lAnnee = Integer.parseInt(result.getString("annee"));
                float tauxInflation = Float.parseFloat(result.getString("tauxInflation"));

                Annee annee = new Annee(lAnnee, tauxInflation);
                ret.add(annee);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer une Annee spécifique de la BDD grâce à son année
     * @param annee l'année de l'Annee
     * @return l'objet Annee
     */
    public Annee findByAnnee(int annee) {
        Annee ret = null;

        String query = "SELECT * FROM annee WHERE annee = " + annee + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int lAnnee = Integer.parseInt(result.getString("annee"));
                float tauxInflation = Float.parseFloat(result.getString("tauxInflation"));

                // on crée l'objet 
                ret = new Annee(lAnnee, tauxInflation);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Modifier une Annee spécifique de la BDD grâce à son année (clé primaire)
     * @param annee la nouvelle année
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int update(Annee annee) {
        int ret = 0;

        String query = "UPDATE annee SET annee = " + annee.getAnnee() + ", tauxInflation = " + annee.getTauxInflation() + " WHERE annee = " + annee.getAnnee() + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Supprimer une Annee spécifique de la BDD grâce à son année (clé primaire)
     * @param annee l'année à supprimer
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int delete(Annee annee) {
        int ret = 0;

        String query = "DELETE FROM annee WHERE annee = " + annee.getAnnee() + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Créer une nouvelle Annee dans la BDD grâce à un objet
     * @param annee la nouvelle année
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int create(Annee annee) {
        int ret = 0;

        String query = "INSERT INTO annee(annee, tauxInflation) VALUES (" + annee.getAnnee() + "," + annee.getTauxInflation() + ");";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }
}
