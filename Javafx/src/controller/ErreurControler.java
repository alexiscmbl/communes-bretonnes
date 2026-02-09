package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
/** 
 * Controleur de la page d'erreur qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ErreurControler {
    
    @FXML
    /** Bouton pour accepter */
    private Button okButton;

    @FXML
    /** Message d'erreur */
    private Label message;

    /**
     * Permet d'initialiser le message d'erreur
     * @param message le message d'erreur
     */
    public void setMessage(String message) {
        this.message.setText(message);
        this.message.setPrefHeight(35);
        this.message.setPrefWidth(427);
    }

    @FXML
    /**
     * Permet de fermer la fenêtre pop-up
     * @param event event
     */
    void handleOkButton(ActionEvent event) {
        //On récupère le Stage
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

        //On ferme la fenêtre
        stage.close();
    }
}
