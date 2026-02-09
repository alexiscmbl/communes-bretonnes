package controller;

import java.util.ArrayList;
import java.util.function.UnaryOperator;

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
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.TextFormatter.Change;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.converter.FloatStringConverter;
import model.dao.Model;
import model.data.Annee;

/** 
 * Controleur de la page de manipulation des données des années qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateAnneeControler {
    
    /** Le modele */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    @FXML
    /** Colonne des actions */
    private TableColumn<Annee, Void> action_col;

    @FXML
    /** Bouton pour ajouter une année */
    private Button addButton;

    @FXML
    /** TextField pour l'année */
    private TextField anneeField;

    @FXML
    /** Colonne des années */
    private TableColumn<Annee, Integer> annee_col;

    @FXML
    /** Tableau des années */
    private TableView<Annee> annee_table;

    @FXML
    /** Bouton pour revenir à la page des départements */
    private Button depButton;

    @FXML
    /** TextField du taux d'inflation */
    private TextField inflationField;

    @FXML
    /** Colonne du taux d'inflation */
    private TableColumn<Annee, Float> inflation_col;

    @FXML
    /** Bouton pour revenir à la page principale */
    private Button mainPageButton;

    /**
     * Permet d'initialiser le modele
     * @param model le modele
     * @param admin statut du compte
     */
    public void setModel(Model model, boolean admin) {
        this.model = model;
        this.admin = admin;

        //On remplie le tableau
        this.remplieTable();

        //On initialise les propriétés des TextField
        this.initialiseTextField();
    }

    /**
     * Permet d'initialiser les propriétés des TextField
     */
    private void initialiseTextField() {

        //Filtre pour les entiers
        UnaryOperator<Change> integerFilter = new UnaryOperator<Change>() {
            @Override
            public Change apply(Change change) {
                String newText = change.getControlNewText();

                //On vérifie si cela est un entier
                if (newText.matches("\\d*")) {
                    return change;
                }
                return null;
            }
        };

        //Filtre pour les floats
        UnaryOperator<Change> floatFilter = new UnaryOperator<Change>() {
            @Override
            public Change apply(Change change) {
                String newText = change.getControlNewText();

                //On vérifie si cela est un float
                if (newText.matches("\\d*(\\.\\d*)?")) {
                    return change;
                }
                return null;
            }
        };

        //On crée les textFormatter pour les 2 types
        TextFormatter<String> anneeFormatter = new TextFormatter<>(integerFilter);
        
        TextFormatter<String> inflationFormatter = new TextFormatter<>(floatFilter);

        //On initialise les propriétés des entiers
        this.anneeField.setTextFormatter(anneeFormatter);

        //On initialise les propriétés des floats
        this.inflationField.setTextFormatter(inflationFormatter);
    }

    @FXML
    /**
     * Permet de d'initialiser le tableau des années dès le lancement de la page
     */
    private void initialize() {
        // Configuration initiale des colonnes du tableau
        this.annee_col.setCellValueFactory(new PropertyValueFactory<>("annee"));
        this.inflation_col.setCellValueFactory(new PropertyValueFactory<>("tauxInflation"));

        //On rend éditable la colonne
        this.inflation_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));

        // Ajout de la colonne d'action
        this.addActionToTable();
    }

    @FXML
    /**
     * Permet d'Update la BDD quand le taux d'inflation à été changé
     * @param event event
     */
    void handleCommitInflation(CellEditEvent<Annee, Float> event) {

        //On récupère l'année et on change la valeur par la nouvelle
        Annee annee = (Annee) (event.getRowValue());
        annee.setTauxInflation(event.getNewValue());

        //On change la valeur dans la BDD
        this.model.getAnneeDAO().update(annee);
    }

    /**
     * Permet de rajouter la colonne des actions au tableau
     */
    private void addActionToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "actions"
        Callback<TableColumn<Annee, Void>, TableCell<Annee, Void>> cellFactory = new Callback<TableColumn<Annee, Void>, TableCell<Annee, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Annee, Void> call(TableColumn<Annee, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Annee, Void> cell = new TableCell<Annee, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Supprimer");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                //On garde la gare de la même ligne
                                Annee annee = getTableView().getItems().get(getIndex());

                                // On supprime la gare de la BDD
                                deleteAnnee(annee);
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

        // On définis le constructeur de cellule de la colonne "action_col"
        this.action_col.setCellFactory(cellFactory);
    }

    /**
     * Permet de supprimer une année de la BDD
     * @param annee une année
     */
    private void deleteAnnee(Annee annee) {
        //On supprime l'année de la BDD
        this.model.getAnneeDAO().delete(annee);

        //On réactualise la page en la rechargeant après avoir supprimé l'année
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateAnnees.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateAnneeControler controler = loader.getController();
            controler.setModel(this.model, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.annee_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Années");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet de remplir le tableau
     */
    private void remplieTable() {
        // On récupère la liste des années
        ArrayList<Annee> lesAnnees = this.model.getAnneeDAO().findAll();

        // On la convertit en ObservableList
        ObservableList<Annee> annees = FXCollections.observableArrayList(lesAnnees);

        // On rajoute les données au tableau de années
        this.annee_table.setItems(annees);
    }

    @FXML
    /**
     * Permet de rajouter une année à la BDD
     * @param event event
     */
    void handleAddButton(ActionEvent event) {

        //On récupère les infos des TextField
        int annee = Integer.parseInt(this.anneeField.getText());
        Float tauxInflation = Float.parseFloat(this.inflationField.getText());

        //On vérifie si les infos sont valides
        if (this.anneeField.getText().trim() != "" && this.inflationField.getText().trim() != "") {

            //On crée un nouvel objet Annee
            Annee lAnnee = new Annee(annee, tauxInflation);

            //On l'ajoute à la BDD
            this.model.getAnneeDAO().create(lAnnee);

            //On réactualise la page en la rechargeant après avoir ajouté l'année
            try {

                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateAnnees.fxml"));
                Parent root = loader.load();

                //rajout du modèle au controlers
                ManipulateAnneeControler controler = loader.getController();
                controler.setModel(this.model, this.admin);

                //On récupère le Stage pour changer la scene
                Stage stage = (Stage) this.annee_table.getScene().getWindow();

                stage.setTitle("Page de manipulation des données - Année");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FXML
    /**
     * Permet de revenir sur la page des départements
     * @param event event
     */
    void handleDepButton(ActionEvent event) {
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
}
