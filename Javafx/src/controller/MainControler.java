package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import model.dao.Model;
import model.data.Commune;

 /** 
 * Controleur de la page principale qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class MainControler {

    /** Le modele */
    private Model model;

    /** Permet de savoir si un utilisateur est admin ou non */
    private boolean admin;

    @FXML
    /** Bouton de déconnexion */
    private Button deconnexionButton;

    @FXML
    /** Bouton pour aller à la page manipuler les données */
    private Button manipulatePageButton;

    @FXML
    /** Bouton pour aller à la page de visualisation des données */
    private Button visualizePageButton;

    /**
     * Permet d'initialiser le modele
     * @param model le modele
     * @param admin Permet de savoir si un utilisateur est admin ou non
     */
    public void setModel(Model model, boolean admin) {
        this.model = model;
        this.admin = admin;
    }

    @FXML
    /**
     * Permet de se déconnecter de l'application
     * @param event event
     */
    void handleDeconnexionButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/connexionPage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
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
     * Permet d'aller vers la page de manipulation de données
     * @param event event
     */
    public void handleManipulatePageButton(ActionEvent event) {
        if (admin) {
            try {
                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulatePage.fxml"));
                Parent root = loader.load();

                //Rajout du modèle au controler
                ManipulateControler controler = loader.getController();
                controler.setModel(this.model, this.admin);

                //On récupère le Stage pour changer la scene
                Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

                stage.setTitle("Page de manipulation des données - Départements");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            try {
                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/erreurPage.fxml"));
                Parent root = loader.load();

                //Rajout du modèle au controler
                ErreurControler controler = loader.getController();
                controler.setMessage("Vous n'avez pas les droits d'admin !");

                //On crée un nouveau Stage pour afficher une page pop-up
                Stage stage = new Stage();

                stage.setResizable(false);
                stage.initStyle(StageStyle.UNDECORATED);
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FXML
    /**
     * Permet d'aller vers la page de visualisation des données
     * @param event event
     */
    public void handleVisualizePageButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/visualizePage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
            VisualizeControler controler = loader.getController();
            Commune communeParDefaut = this.model.getCommuneDAO().findAll().get(0);

            controler.setModel(this.model, communeParDefaut, "", this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page de visualisation des données");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}