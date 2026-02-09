package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import model.data.User;
/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table user de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Alexis Cesmat-Belliard
 */
public class UserDAO extends DAO<User> {

    /**
     * Permet de récupérer tous les objets User de la BDD
     * @return Une liste de tous les user
     */
    public ArrayList<User> findAll() {
        ArrayList<User> ret = new ArrayList<User>();

        String query = "SELECT * FROM user;";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                String username = result.getString("nomUtilisateur");
                String password = result.getString("motDePasse");

                // on crée l'objet et on rajoute à la liste
                User user = new User(username, password);
                ret.add(user);

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * permet de récupérer l'utilisateur avec le même nom et mot de passe
     * @param username nom d'utilisateur
     * @param password mot de passe
     * @return l'utilisateur
     */
    public User findByUsernameAndPassword(String username, String password) {
        User ret = null;

        String query = "SELECT * FROM user WHERE nomUtilisateur= ? AND motDePasse = ?;";

        try (Connection con = getConnection(); PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, username);
            st.setString(2, password);
            ResultSet result = st.executeQuery();

            while (result.next()) {
                String user = result.getString("nomUtilisateur");
                String mdp = result.getString("motDePasse");

                //On crée le user si il existe
                ret = new User(user, mdp);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }

    /**
     * Permet de rajouter un User à la BDD
     * @param user un nouvel User
     * @return le nombre de lignes modifiés, -1 si erreur
     */
    public int create(User user) {
        int ret = 0;

        //Requête SQL
        String query = "INSERT INTO user(nomUtilisateur, motDePasse) VALUES(\'" + user.getUsername() + "\', \'" + user.getPassword() + "\');";

        try (Connection con = getConnection(); Statement statement = con.createStatement()) {
            ret = statement.executeUpdate(query);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return ret;
    }
}
