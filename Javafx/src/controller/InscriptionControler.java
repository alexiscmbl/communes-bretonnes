package controller;

import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import model.dao.Model;
import model.data.User;

/** 
 * Controleur de la page d'inscription qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class InscriptionControler {

    /** Le modele */
    private Model model;

    @FXML
    /** Field pour le mot de passe */
    private PasswordField mdpField1;

    @FXML
    /** Field pour la confirmation du mot de passe */
    private PasswordField mdpField2;

    @FXML
    /** TextField du nom */
    private TextField nomField;

    @FXML
    /** Bouton d'inscription */
    private Button registerButton;

    @FXML
    /** Bouton pour revenir sur la page de connexion */
    private Button loginButton;

    /**
     * Permet d'initialiser le modele
     * @param model le modele
     */
    public void setModel(Model model) {
        this.model = model;
    }

    @FXML
    /**
     * Permet de revenir sur la page de connexion
     * @param event event
     */
    void handleLoginButton(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/connexionPage.fxml"));
            Parent root = loader.load();

            ConnexionControler controler = loader.getController();
            controler.setModel(this.model);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page de connexion - Communes Bretonnes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet de s'inscrire sur l'application
     * @param event event
     */
    void handleRegister(ActionEvent event) {
        //On vérifie que les infos sont correctes
        if (this.valide()) {

            //On récupère les infos
            String username = this.nomField.getText();
            String password = this.mdpField1.getText();

            //Création d'un nouvel User
            User user = new User(username, password);

            //On vérifie que l'utilisateur n'existe pas
            if (!this.existeDeja(user)) {

                //On rajoute le User à la BDD
                this.model.getUserDAO().create(user);
                
                //On charge la page de confirmation de création
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/confirmationPage.fxml"));
                    Parent root = loader.load();

                    ConfirmationControler controler = loader.getController();
                    controler.setMessage("Inscription réussi avec succès !");

                    //On crée un nouveau Stage
                    Stage stage = new Stage();

                    stage.initStyle(StageStyle.UNDECORATED);
                    stage.setScene(new Scene(root));
                    stage.show();
                    stage.setResizable(false);

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

            } else {
                //On affiche une page d'erreur
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/erreurPage.fxml"));
                    Parent root = loader.load();
    
                    ErreurControler controler = loader.getController();
                    controler.setMessage("Votre nom d'utilisateur est déjà utilisé !");
    
                    //On crée un nouveau Stage
                    Stage stage = new Stage();
    
                    stage.initStyle(StageStyle.UNDECORATED);
                    stage.setScene(new Scene(root));
                    stage.show();
                    stage.setResizable(false);
    
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }   
        } else {

            //On affiche une page avec l'erreur
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/erreurPage.fxml"));
                Parent root = loader.load();

                ErreurControler controler = loader.getController();
                controler.setMessage("Une erreur a été détecté dans la syntaxe !");

                //On crée un nouveau Stage
                Stage stage = new Stage();

                stage.initStyle(StageStyle.UNDECORATED);
                stage.setScene(new Scene(root));
                stage.show();
                stage.setResizable(false);

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Permet de vérifier si un user existe déjà dans la BDD
     * @param user un User
     * @return true si il existe déjà, false sinon
     */
    private boolean existeDeja(User user) {
        boolean ret = false;

        ArrayList<User> listeUser = this.model.getUserDAO().findAll();

        int i = 0;

        while (i < listeUser.size() && !ret) {
            
            //Si un utilisateur à le même nom
            if (listeUser.get(i).getUsername().equals(user.getUsername())) {
                ret = true;
            }
            i++;
        }

        return ret;
    }

    /**
     * Permet de vérifier si les infos sont corrects
     * @return true si elles sont correctes, false sinon
     */
    private boolean valide() {
        boolean ret = true;

        //Si les mots de passes ne correspondent pas
        if (!this.mdpField1.getText().equals(this.mdpField2.getText())) {
            ret = false;
        
        //Si les champs sont vides
        } else if (this.nomField.getText().trim().equals("") || this.mdpField1.getText().trim().equals("")) {
            ret = false;
        }

        return ret;
    }

}
