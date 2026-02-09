package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.dao.Model;
import model.data.User;

/** 
 * Controleur de la page de connexion qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ConnexionControler {
    
    /** Le modele */
    private Model model;

    @FXML
    /** Le TextField du mdp */
    private PasswordField mdpField;

    @FXML
    /** Le TextField du username */
    private TextField nomField;

    @FXML
    /** Bouton pour se connecter */
    private Button loginButton;

    @FXML
    /** Lien pour se diriger vers la page d'inscription */
    private Hyperlink registerButton;

    /**
     * Permet d'initialiser le modele
     * @param model le modele
     */
    public void setModel(Model model) {
        this.model = model;
    }

    /**
     * Permet de vérifier si le compte existe
     * @return true si le compte existe, false sinon
     */
    private boolean valide() {
        boolean ret = false;

        String user = this.nomField.getText();
        String mdp = this.mdpField.getText();

        //On tente de récupérer le compte avec ces 2 infos
        User connexionCompte = this.model.getUserDAO().findByUsernameAndPassword(user, mdp);

        //On vérifie que le compte existe bien
        if (connexionCompte != null) {
            ret = true;
        }

        return ret;
    }

    @FXML
    /**
     * Permet de se connecter à l'application
     * @param event event
     */
    void handleLogin(ActionEvent event) {

        if (this.valide()) {
            boolean admin = false;

            //Si le compte est le compte admin
            if (this.nomField.getText().equals("admin")) {
                admin = true;
            }

            try {
                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainPage.fxml"));
                Parent root = loader.load();

                //Rajout du modèle au controler
                MainControler controler = loader.getController();
                controler.setModel(this.model, admin);

                //On récupère le Stage pour changer la scene
                Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

                stage.setTitle("Page Principale - Communes Bretonnes");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FXML
    /**
     * Permet de se diriger vers la page d'inscription
     * @param event event
     */
    void handleRegisterButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/inscriptionPage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
            InscriptionControler controler = loader.getController();
            controler.setModel(this.model);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page d'inscription - Communes Bretonnes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
