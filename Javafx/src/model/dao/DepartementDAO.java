package model.dao;

import java.util.ArrayList;

import model.data.Departement;
import model.data.exception.NotValidDepartmentException;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table Departement de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class DepartementDAO extends DAO<Departement> {

    /**
     * Permet de Récupérer tous les objets Departement de la BDD
     * @return Une liste de départements
     */
    public ArrayList<Departement> findAll() {
        ArrayList<Departement> ret = new ArrayList<Departement>();

        //Requête SQL
        String query = "SELECT * FROM departement;";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {

            ResultSet result = statement.executeQuery(query);

            //Parcours du résultat
            while (result.next()) {
                int idDep = result.getInt("idDep");
                String nomDep = result.getString("nomDep");
                float invesCulturel = result.getFloat("investissementCulturel2019");

                try {
                    // On crée un objet Departement qui ne prend pas en paramètre des ArrayList, on les rajoutera quand on en aura besoin
                    Departement dep = new Departement(idDep, nomDep, invesCulturel);
                    ret.add(dep);

                } catch (NotValidDepartmentException e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer un Departement spécifique de la BDD grâce à son id
     * @param id id du département
     * @return l'objet Departement
     */
    public Departement findById(int id) {
        Departement ret = null;

        //Requête SQL
        String query = "SELECT * FROM departement WHERE idDep = " + id + ";";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {

            ResultSet result = statement.executeQuery(query);

            //Parcours du résultat
            while (result.next()) {
                int idDep = result.getInt("idDep");
                String nomDep = result.getString("nomDep");
                float invesCulturel = result.getFloat("investissementCulturel2019");

                //On cherche maintenant les communes associées ainsi que les aéroports

                try {
                    ret = new Departement(idDep, nomDep, invesCulturel);

                } catch (NotValidDepartmentException e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de Modifier un Departement spécifique de la BDD grâce à son id (clé primaire)
     * @param departement le nouveau Departement avec modif
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int update(Departement departement) {
        int ret = 0;

        //Requête SQL
        String query = "UPDATE departement SET investissementCulturel2019 = " + departement.getInvesCulturel2019() + " WHERE idDep = " + departement.getIdDep() + ";";
        
        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    } 
}
