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
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.converter.FloatStringConverter;
import model.data.Departement;
import model.dao.Model;

 /** 
 * Controleur de la page de manipulation des données qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateControler {

    /** Le modèle */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    @FXML
    /** Bouton pour accéder à la page des années */
    private Button anneeButton;

    @FXML
    /** tableau */
    private TableView<Departement> dep_table;

    @FXML
    /** Colonne des id */
    private TableColumn<Departement, Integer> idDep_col;

    @FXML
    /** Colonne de l'investissement culturel */
    private TableColumn<Departement, Float> invesDep_col;

    @FXML
    /** Colonne du nom */
    private TableColumn<Departement, String> nomDep_col;

    @FXML
    /** Colonne des communes */
    private TableColumn<Departement, Void> communes_col;

    @FXML
    /** Colonne des aéroports */
    private TableColumn<Departement, Void> aeroports_col;

    @FXML
    /** Bouton pour revenir à la page principale */
    private Button mainPageButton;

    /**
     * Permet d'initialiser le modèle et de remplir le tableau grâce au model
     * @param model le modèle
     * @param admin statut du compte
     */
    public void setModel(Model model, boolean admin) {
        this.model = model;
        this.admin = admin;
        this.remplieTable();
    }

    @FXML
    /**
     * Permet de mettre à jour les donnée du département
     */
    void handleCommitInves(CellEditEvent<Departement, Float> event) {

        //On récupère le département et on change la valeur par la nouvelle
        Departement departement = (Departement) (event.getRowValue());
        departement.setInvesCulturel2019(event.getNewValue());

        //On change la valeur dans la BDD
        this.model.getDepartementDAO().update(departement);
    }

    @FXML
    /**
     * Permet de d'initialiser le tableau des départements dès le lancement de la page
     */
    private void initialize() {
        // Configuration initiale des colonnes du tableau
        this.idDep_col.setCellValueFactory(new PropertyValueFactory<>("idDep"));
        this.nomDep_col.setCellValueFactory(new PropertyValueFactory<>("nomDep"));
        this.invesDep_col.setCellValueFactory(new PropertyValueFactory<>("invesCulturel2019"));

        //On rend éditable la colonne
        this.invesDep_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));

        // Ajout de la colonne des communes et des aéroports
        this.addCommunesToTable();
        
        this.addAeroportsToTable();
        
    }

    /**
     * Remplie le tableau avec les valeurs du modèle
     */
    private void remplieTable() {

        // On récupère la liste des départements
        ArrayList<Departement> lesDepartements = this.model.getDepartements();

        // On la convertit en ObservableList
        ObservableList<Departement> lesDeps = FXCollections.observableArrayList(lesDepartements);

        // On rajoute les données au tableau de départements
        this.dep_table.setItems(lesDeps);

    }

    /**
     * Rajoute la colonne des communes au tableau
     */
    private void addCommunesToTable() {

        //Classe anonyme pour définir le créateur de cellules de la colonne "communes"
        Callback<TableColumn<Departement, Void>, TableCell<Departement, Void>> cellFactory = new Callback<TableColumn<Departement, Void>, TableCell<Departement, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Departement, Void> call(TableColumn<Departement, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Departement, Void> cell = new TableCell<Departement, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Voir");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                // On récupère le département associé au bouton
                                Departement leDepartement = getTableView().getItems().get(getIndex());

                                // On affiche les communes de ce département sur le tableau de l'autre page
                                showCommunes(leDepartement);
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

        // On définis le constructeur de cellule de la colonne "communes_col"
        this.communes_col.setCellFactory(cellFactory);
    }

    /**
     * Permet d'afficher le tableau des communes d'un département
     * @param departement un département
     */
    private void showCommunes(Departement leDepartement) {
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateCommune.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateCommuneControler controler = loader.getController();
            controler.setModel(this.model, leDepartement, "", this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.dep_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Communes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }   

    /**
     * Rajoute la colonne des aéroports au tableau
     */
    private void addAeroportsToTable() {

        //Classe anonyme pour définir le créateur de cellules de la colonne "aéroports"
        Callback<TableColumn<Departement, Void>, TableCell<Departement, Void>> cellFactory = new Callback<TableColumn<Departement, Void>, TableCell<Departement, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Departement, Void> call(TableColumn<Departement, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Departement, Void> cell = new TableCell<Departement, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Voir");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                // On récupère le département associé au bouton (sur la même ligne que le bouton)
                                Departement leDepartement = getTableView().getItems().get(getIndex());

                                // On affiche les aéroports de ce département sur le tableau de l'autre page
                                showAeroports(leDepartement);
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

        // On définis le constructeur de cellule de la colonne "communes_col"
        this.aeroports_col.setCellFactory(cellFactory);
    }

    /**
     * Permet d'afficher le tableau des aéroports d'un département
     * @param departement un département
     */
    private void showAeroports(Departement leDepartement) {
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateAeroport.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateAeroportControler controler = loader.getController();
            controler.setModel(this.model, leDepartement, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.dep_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Aéroports");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }  

    @FXML
    /**
     * Permet d'accéder à la page de manipulation des années
     * @param event event
     */
    void handleAnneeButton(ActionEvent event) {
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateAnnees.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateAnneeControler controler = loader.getController();
            controler.setModel(this.model, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Années");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet de revenir sur la page principale
     * @param event event
     */
    public void handleMainPageButton(ActionEvent event) {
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
}
