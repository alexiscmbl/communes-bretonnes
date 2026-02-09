package model.dao;

import model.data.Aeroport;
import model.data.Departement;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table Aeroport de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class AeroportDAO extends DAO<Aeroport> {

    /** Liste des départements */
    ArrayList<Departement> lesDepartements;

    /**
     * Constructeur de AeroportDAO
     * @param lesDepartements liste des départements
     */
    public AeroportDAO(ArrayList<Departement> lesDepartements) {
        this.lesDepartements = lesDepartements;
    }

    /**
     * Renvoie la liste des départements
     * @return la liste des départements
     */
    public ArrayList<Departement> getDepartements() {
        return this.lesDepartements;
    }

    /**
     * Permet de Récupérer tous les objets Aeroports de la BDD
     * @return Une liste d'objet
     */
    public ArrayList<Aeroport> findAll() {
        ArrayList<Aeroport> ret = new ArrayList<Aeroport>();

        //Requête SQL
        String query = "SELECT * FROM aeroport";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                String nom = result.getString("nom");
                String adresse = result.getString("adresse");
                int leDep = Integer.parseInt(result.getString("leDepartement"));

                //On recherche l'objet Département déjà créer
                Departement leDepartement = this.findDepartement(leDep);
                Aeroport aeroport = new Aeroport(nom, adresse, leDepartement);

                //On rajoute l'aéroport à la liste du département
                leDepartement.addAeroport(aeroport);

                // on crée l'objet et on le rajoute à la liste
                ret.add(aeroport);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * permet de Récupérer une liste d'Aeroport de la BDD grâce à l'id de leur département
     * @param idDep l'id d'un département
     * @return une liste d'aéroport du département associé 
     */
    public ArrayList<Aeroport> findByIdDep(int idDep) {
        ArrayList<Aeroport> ret = new ArrayList<Aeroport>();

        String query = "SELECT * FROM aeroport WHERE leDepartement = " + idDep + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du résultat
            while (result.next()) {
                String nom = result.getString("nom");
                String adresse = result.getString("adresse");
                int leDep = Integer.parseInt(result.getString("leDepartement"));
                
                // on crée l'objet et on le rajoute à la liste

                //On recherche l'objet Département déjà créer
                Departement leDepartement = this.findDepartement(leDep);

                Aeroport aeroport = new Aeroport(nom, adresse, leDepartement);

                leDepartement.addAeroport(aeroport);
                ret.add(aeroport);

            }
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer un Aeroport spécifique de la BDD grâce à son nom
     * @param name nom de l'aéroport
     * @return l'objet Aeroport
     */
    public Aeroport findByName(String name) {
        Aeroport ret = null;

        //Requête SQL
        String query = "SELECT * FROM aeroport WHERE UPPER(nom) = \'" + name.toUpperCase() + "\';";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {

            ResultSet result = statement.executeQuery(query);
            
            //Parcours du résultat
            while (result.next()) {
                String nom = result.getString("nom");
                String adresse = result.getString("adresse");
                int leDep = Integer.parseInt(result.getString("leDepartement"));

                //On crée l'objet
                //On recherche l'objet Département déjà créer
                Departement leDepartement = this.findDepartement(leDep);

                ret = new Aeroport(nom, adresse, leDepartement);
                leDepartement.addAeroport(ret);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Modifier un Aeroport spécifique de la BDD grâce à son nom (clé primaire)
     * @param aeroport le nouvel aéroport
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int update(Aeroport aeroport) {
        int ret = 0;

        //Requête SQL
        String query = "UPDATE aeroport SET nom = \'" + aeroport.getNom() + "\', adresse = \'" + aeroport.getAdresse() + "\', leDepartement = " + aeroport.getLeDepartement().getIdDep() + " WHERE UPPER(nom) = \'" + aeroport.getNom().toUpperCase() + "\';";
        
        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Supprimer un Aeroport spécifique de la BDD grâce à son nom (clé primaire)
     * @param aeroport l'aeroport à supprimer
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int delete(Aeroport aeroport) {
        int ret = 0;

        String query = "DELETE FROM aeroport WHERE UPPER(nom) = \'" + aeroport.getNom().toUpperCase() + "\';";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

            //On supprime l'aéroport de la liste du département
            aeroport.getLeDepartement().removeAeroport(aeroport);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Créer un nouvel Aeroport dans la BDD grâce à un objet
     * @param aeroport le nouvel aéroport
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int create(Aeroport aeroport) {
        int ret = 0;

        String query = "INSERT INTO aeroport(nom, adresse, leDepartement) VALUES (\'" + aeroport.getNom() + "\', \'" + aeroport.getAdresse() + "\'," + aeroport.getLeDepartement().getIdDep() + ");";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Cherche dans une liste de département, la liste
     * @param idDep l'id du département à chercher
     * @return Le département
     */
    private Departement findDepartement(int idDep) {
        Departement ret = null;

        for (Departement dep : this.lesDepartements) {
            if (idDep == dep.getIdDep()) {
                ret = dep;
            }
        }

        return ret;
    } 
}
