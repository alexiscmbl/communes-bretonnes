package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

/** 
 * Controleur de la page de confirmation qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ConfirmationControler {

    @FXML
    /** Bouton pour confirmer */
    private Button okButton;

    @FXML
    /** Message de la fenêtre */
    private Label messageLabel;

    /**
     * Permet d'initialiser le message de la fenêtre
     * @param message le message
     */
    public void setMessage(String message) {
        this.messageLabel.setText(message);
        this.messageLabel.setPrefHeight(35);
        this.messageLabel.setPrefWidth(262);
    }

    @FXML
    /**
     * Permet de fermer la fenêtre de confirmation
     * @param event event
     */
    void handleOkButton(ActionEvent event) {
        //On récupère le Stage
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

        //On ferme la fenêtre
        stage.close();
    }
}
