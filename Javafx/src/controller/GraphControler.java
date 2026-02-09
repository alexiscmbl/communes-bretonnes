package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.dao.Model;
import model.data.Commune;

public class GraphControler {

    /** Le modèle */
    private Model model;

    /** Permet de savoir si l'utilisateur est admin */
    private boolean admin;

    @FXML
    /** Image du graphe */
    private ImageView imageGraphe;

    @FXML
    /** Bouton pour revenir à la page principale */
    private Button mainPageButton;

    @FXML
    /** Bouton pour accéder à la page de visualisation */
    private Button visualizePageButton;

    @FXML
    /** Bouton du graphe excentricite */
    private RadioButton buttonExcentricite;

    @FXML
    /** Bouton du graphe excentricite et degres */
    private RadioButton buttonExcentriciteDegres;

    @FXML
    /** Bouton du graphe gare */
    private RadioButton buttonGare;

    /**
     * Initialise le modèle
     * @param model le modèle
     * @param admin permet de savoir si l'utilisateur est admin
     */
    public void setModel(Model model, boolean admin) {
        this.model = model;
        this.admin = admin;
    }

    @FXML
    /**
     * Permet d'accéder à la page principale
     * @param event event
     */
    void handleMainPageButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainPage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
            MainControler controler = loader.getController();
            controler.setModel(this.model, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page Principale - Communes Bretonnes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet d'accéder à la page de visualisation des données
     * @param event event
     */
    void handleVisualizePageButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/visualizePage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
            VisualizeControler controler = loader.getController();

            //On choisi une commune par défaut pour la page de visualisation des données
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

    @FXML
    /**
     * Permet d'accéder à la page du graphe excentricité des communes
     * @param event event
     */
    void handleRadioButtonExcentricite(ActionEvent event) {
        try {

            //On vérifie si le bouton est coché ou décoché 
            if (((RadioButton) (event.getSource())).isSelected()) {
                this.buttonExcentriciteDegres.setSelected(false);
                this.buttonGare.setSelected(false);

                //On met la nouvelle image
                this.imageGraphe.setImage(new Image(getClass().getResourceAsStream("../images/grapheExcentricite.png")));

            } else {
                this.buttonExcentricite.setSelected(true);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet d'accéder à la page du graphe excentricité et degres des communes
     * @param event event
     */
    void handleRadioButtonExcentriciteDegres(ActionEvent event) {
        try{

            //On vérifie si le bouton est coché ou décoché 
            if (((RadioButton) (event.getSource())).isSelected()) {
                this.buttonExcentricite.setSelected(false);
                this.buttonGare.setSelected(false);

                //On met la nouvelle image
                this.imageGraphe.setImage(new Image(getClass().getResourceAsStream("../images/grapheExcentriciteDegres.png")));

            } else {
                this.buttonExcentriciteDegres.setSelected(true);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet d'accéder à la page du graphe des gares
     * @param event event
     */
    void handleRadioButtonGare(ActionEvent event) {
        try {

            //On vérifie si le bouton est coché ou décoché 
            if (((RadioButton) (event.getSource())).isSelected()) {
                this.buttonExcentriciteDegres.setSelected(false);
                this.buttonExcentricite.setSelected(false);

                //On met la nouvelle image
                this.imageGraphe.setImage(new Image(getClass().getResourceAsStream("../images/grapheGare.png")));


            } else {
                this.buttonGare.setSelected(true);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}