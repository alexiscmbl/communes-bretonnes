package controller;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Callback;
import model.dao.Model;
import model.data.Commune;

/** 
 * Controleur de la page de manipulation des voisins qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateVoisinsControler {

    @FXML
    /** Colonne des voisins */
    private TableColumn<Commune, Void> lesVoisins_col;

    @FXML
    /** Colonne des gares */
    private TableColumn<Commune, Void> gares_col;

    @FXML
    /** Colonne des id */
    private TableColumn<Commune, Integer> id_col;

    @FXML
    /** Bouton pour revenir à la page principale */
    private Button mainPageButton;

    @FXML
    /** Colonne des données des communes */
    private TableColumn<Commune, Void> donnes_col;

    @FXML
    /** Colonne des noms */
    private TableColumn<Commune, String> nom_col;

    @FXML
    /** Bouton pour revenir au tableau des communes */
    private Button returnManipulateCommuneButton;

    @FXML
    /** Tableau des voisins */
    private TableView<Commune> voisins_table;

    @FXML
    /** Label pour afficher le nom de la commune choisie */
    private Label label_nom;

    /** Le modèle */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;
    
    /** La commune choisie*/
    private Commune laCommune;

    /**
     * Permet d'initialiser le model et la commune
     * @param model le model
     * @param commune la commune
     * @param admin statut du compte
     */
    public void setModel(Model model, Commune commune, boolean admin) {
        this.model = model;
        this.admin = admin;
        this.laCommune = commune;

        this.label_nom.setText("Voisins de " + this.laCommune.getNomCommune());

        //On remplit avec les données
        this.remplieTable();
    }

    @FXML
    /**
     * Initialise le tableau des voisins dès le lancement de la page
     */
    public void initialize() {

        // Configuration initiale des colonnes du tableau
        this.id_col.setCellValueFactory(new PropertyValueFactory<>("idCommune"));
        this.nom_col.setCellValueFactory(new PropertyValueFactory<>("nomCommune"));

        //Création des colonnes pour les gares, les communes voisines ainsi que les données annuelles

        this.addGareToTable();

        this.addVoisinsToTable();

        this.addDonneeToTable();
        
    }

    /**
     * Permet de rajouter les données au tableau
     */
    private void addDonneeToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "données"
        Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>> cellFactory = new Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Commune, Void> call(TableColumn<Commune, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Commune, Void> cell = new TableCell<Commune, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Voir");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                // On récupère la commune associé au bouton
                                Commune laCommune = getTableView().getItems().get(getIndex());

                                // On affiche les données de cette commune sur le tableau de l'autre page
                                showDonnees(laCommune);
                            }
                        });

                        // On aligne au centre les boutons pour l'esthétisme
                        this.setAlignment(Pos.CENTER);
                    }

                    @Override
                    // Redéfinition de la méthode updateItem pour afficher le bouton dans la cellule
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                        }
                    }
                };
                return cell;
            }
        };

        // On définis le constructeur de cellule de la colonne "donnees_col"
        this.donnes_col.setCellFactory(cellFactory);
    }

    /**
     * Permet d'afficher le tableau des données annuelles d'une commune
     * @param laCommune une commune
     */
    private void showDonnees(Commune laCommune) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateDonnees.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateDonneesControler controler = loader.getController();
            controler.setModel(this.model, laCommune, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.voisins_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Données Annuelles");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet de rajouter les voisins au tableau
     */
    private void addVoisinsToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "voisins"
        Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>> cellFactory = new Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Commune, Void> call(TableColumn<Commune, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Commune, Void> cell = new TableCell<Commune, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Voir");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                // On récupère la commune associé au bouton
                                Commune laCommune = getTableView().getItems().get(getIndex());

                                // On affiche les voisins de cette commune sur le tableau de l'autre page
                                showVoisins(laCommune);
                            }
                        });

                        // On aligne au centre les boutons pour l'esthétisme
                        this.setAlignment(Pos.CENTER);
                    }

                    @Override
                    // Redéfinition de la méthode updateItem pour afficher le bouton dans la cellule
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                        }
                    }
                };
                return cell;
            }
        };

        // On définis le constructeur de cellule de la colonne "lesVoisins_col"
        this.lesVoisins_col.setCellFactory(cellFactory);
    }

    /**
     * Permet d'afficher le tableau des voisins d'une commune
     * @param laCommune une commune
     */
    private void showVoisins(Commune laCommune) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateVoisins.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateVoisinsControler controler = loader.getController();
            controler.setModel(this.model, laCommune, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.voisins_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Voisins");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet de rajouter les gares au tableau
     */
    private void addGareToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "gares"
        Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>> cellFactory = new Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Commune, Void> call(TableColumn<Commune, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Commune, Void> cell = new TableCell<Commune, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Voir");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                // On récupère la commune associé au bouton
                                Commune laCommune = getTableView().getItems().get(getIndex());

                                // On affiche les gares de cette commune sur le tableau de l'autre page
                                showGares(laCommune);
                            }
                        });

                        // On aligne au centre les boutons pour l'esthétisme
                        this.setAlignment(Pos.CENTER);
                    }

                    @Override
                    // Redéfinition de la méthode updateItem pour afficher le bouton dans la cellule
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                        }
                    }
                };
                return cell;
            }
        };

        // On définis le constructeur de cellule de la colonne "gares_col"
        this.gares_col.setCellFactory(cellFactory);
    }

    /**
     * Permet de charger la page des gares d'une certaine commune
     * @param laCommune une commune
     */
    private void showGares(Commune laCommune) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateGare.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateGareControler controler = loader.getController();
            controler.setModel(this.model, laCommune, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.voisins_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Gares");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet de remplir le tableau avec des données
     */
    private void remplieTable() {

        // On récupère la liste des voisins en fonction de la commune
        ArrayList<Commune> lesVoisins = this.model.getCommuneDAO().findVoisinById(this.laCommune.getIdCommune());

        // On la convertit en ObservableList
        ObservableList<Commune> lesComs = FXCollections.observableArrayList(lesVoisins);

        // On rajoute les données au tableau de départements
        this.voisins_table.setItems(lesComs);
    }

    @FXML
    /**
     * Permet de revenir sur la page principale
     * @param event event
     */
    void handleMainPageButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainPage.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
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
     * Permet de revenir sur la page des communes
     * @param event event
     */
    void handleManipulateCommuneButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateCommune.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateCommuneControler controler = loader.getController();
            controler.setModel(this.model, this.laCommune.getLeDep(), "", this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Communes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
