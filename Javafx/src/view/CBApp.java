package view;

import controller.*;
import model.dao.*;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Point d'entrée de l'application "Communes bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class CBApp extends Application {

    /**
     * Point d'entrée de l'application
     */
    @Override
    public void start(Stage primaryStage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/connexionPage.fxml"));
        Parent root = loader.load();

        Model model = new Model();

        ConnexionControler controler = loader.getController();
        controler.setModel(model);

        primaryStage.setTitle("Page de connexion - Communes Bretonnes");
        primaryStage.setScene(new Scene(root, 1500, 1000));
        primaryStage.show();
        primaryStage.setResizable(false);
    }

    public static void main(String[] args) {
        launch(args);
    }
}