package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Classe abstraite qui permet d'établir une connexion avec la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public abstract class DAO <T> {

    /** Nom de la classe du driver */
    private static String driverClassName = "com.mysql.cj.jdbc.Driver";

    /** Lien de la base de donnée à exploiter (configurable via DB_URL pour Docker) */
    private static String url = System.getenv("DB_URL") != null ? System.getenv("DB_URL") : "jdbc:mysql://localhost:3306/bdSAE?serverTimezone=UTC";

    /** Username pour se connecter à la base de donnée (configurable via DB_USER pour Docker) */
    private static String username = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "alexis";

    /** Mot de passe pour se connecter à la base de donnée (configurable via DB_PASSWORD pour Docker) */
    private static String password = System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "alexis";

    /**
     * Permet de se connecter à la base de donnée
     * @return Une Connexion
     * @throws SQLException Renvoie cette Exception si une erreur avec SQL est effectué.
     */
    protected Connection getConnection () throws SQLException {
        // Charger la classe du pilote
        try {
            Class.forName(driverClassName);
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace ();
        return null;
        }
        // Obtenir la connection
        return DriverManager.getConnection(url , username , password);
        }

        
    /**
     * Permet de Récupérer tous les objets T de la BDD
     * @return Une liste d'objet
     */
    public abstract ArrayList <T> findAll ();
}
