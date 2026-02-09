package model.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import model.data.Commune;
import model.data.Departement;
import model.data.exception.WrongZipCodeException;
/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table Commune de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class CommuneDAO extends DAO<Commune>{

    /** Liste des départements */
    ArrayList<Departement> lesDepartements;

    /**
     * Constructeur de CommuneDAO
     * @param lesDepartements la liste des départements
     */
    public CommuneDAO(ArrayList<Departement> lesDepartements) {
        this.lesDepartements = lesDepartements;
    }

    /**
     * Permet de Récupérer tous les objets Commune de la BDD
     * @return Une liste d'objet
     */
    public ArrayList<Commune> findAll() {
        ArrayList<Commune> ret = new ArrayList<Commune>();

        String query = "SELECT * FROM commune";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int idCommune = Integer.parseInt(result.getString("idCommune"));
                String nomCommune = result.getString("nomCommune");
                int leDep = Integer.parseInt(result.getString("leDepartement"));

                Departement dep = this.findDepartement(leDep);

                try {
                    // on crée l'objet et on le rajoute à la liste
                    Commune commune = new Commune(idCommune, nomCommune, dep);
                    ret.add(commune);
                    dep.addCommune(commune);

                } catch (WrongZipCodeException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer une Commune spécifique de la BDD grâce à son id
     * @param id id de la Commune
     * @return l'objet Commune
     */
    public Commune findById(int id) {
        Commune ret = null;

        String query = "SELECT * FROM commune WHERE idCommune = " + id + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int idCommune = Integer.parseInt(result.getString("idCommune"));
                String nomCommune = result.getString("nomCommune");
                int leDep = Integer.parseInt(result.getString("leDepartement"));

                Departement dep = this.findDepartement(leDep);

                try {
                    // on crée l'objet
                    ret = new Commune(idCommune, nomCommune, dep);
                    dep.addCommune(ret);

                } catch (WrongZipCodeException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer les voisins d'une communes via son id dans la BDD
     * @param id id de la commune
     * @return la liste des communes voisines
     */
    public ArrayList<Commune> findVoisinById(int id) {
        ArrayList<Commune> ret = new ArrayList<Commune>();

        String query = "SELECT * FROM voisinage WHERE commune = " + id + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                //On garde en mémoire l'id de la commune voisine
                int idCommune = Integer.parseInt(result.getString("communeVoisine"));

                // on crée l'objet via la méthode findById() et on le rajoute à la liste des communes voisines
                Commune commune = this.findById(idCommune);
                ret.add(commune);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * permet de Récupérer une liste de Commune de la BDD grâce à l'id de leur département
     * @param idDep l'id d'un département
     * @return une liste de Commune du département associé 
     */
    public ArrayList<Commune> findByIdDep(int idDep) {
        ArrayList<Commune> ret = new ArrayList<Commune>();

        String query = "SELECT * FROM commune WHERE leDepartement = " + idDep + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                int idCommune = Integer.parseInt(result.getString("idCommune"));
                String nomCommune = result.getString("nomCommune");
                int leDep = Integer.parseInt(result.getString("leDepartement"));

                Departement dep = this.findDepartement(leDep);

                try {
                    // on crée l'objet et on le rajoute à la liste
                    Commune commune = new Commune(idCommune, nomCommune, dep);
                    ret.add(commune);
                    dep.addCommune(commune);

                } catch (WrongZipCodeException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Modifier une Commune spécifique de la BDD grâce à son id (clé primaire)
     * @param commune la nouvelle commune
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int update(Commune commune) {
        int ret = 0;

        String query = "UPDATE commune SET nomCommune = \'" + commune.getNomCommune() + "\' WHERE idCommune = " + commune.getIdCommune() + ";";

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
