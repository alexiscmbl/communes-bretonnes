package model.data;
/**
 * Classe permettant de créer un objet "User" afin de se connecter à l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 */
public class User {
    
    /** le nom d'utilisateur */
    private String username;

    /** le mot de passe */
    private String password;

    /**
     * Constructeur de la classe User
     * @param username le nom d'utilisateur
     * @param password le mot de passe
     * @throws NullPointerException Renvoie cette Exception si un des paramètres est null.
     */
    public User(String username, String password) throws NullPointerException {
        if (username != null && password != null) {
            this.username = username;
            this.password = password;
        } else {
            throw new NullPointerException("Erreur User : Un des paramètres est null.");
        }
    }

    /**
     * Permet de récupérer le nom d'utilisateur
     * @return le nom d'utilisateur
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Permet d'initialiser le nom d'utilisateur
     * @param username le nom d'utilisateur
     * @throws NullPointerException Renvoie cette Exception si le username est null.
     */
    public void setUsername(String username) throws NullPointerException {
        if (username != null) {
            this.username = username;
        } else {
            throw new NullPointerException("Erreur setUsername : le username est null.");
        }
    }

    /**
     * Permet de récupérer le mot de passe
     * @return le mot de passe
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Permet d'initialiser le mot de passe
     * @param password le mot de passe
     * @throws NullPointerException Renvoie cette Exception si le password est null.
     */
    public void setPassword(String password) {
        if (password != null) {
            this.password = password;
        } else {
            throw new NullPointerException("Erreur setPassword : le password est null.");
        }
    }

    
}
