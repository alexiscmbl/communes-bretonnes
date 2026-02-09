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
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.TextFormatter.Change;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.Callback;
import model.dao.Model;
import model.data.Commune;
import model.data.Gare;
 /** 
 * Controleur de la page de manipulation des gares qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateGareControler {

    /** Le modèle */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    /** La commune des gares */
    private Commune commune;

    @FXML
    /** bouton pour retourner à la page des voisins */
    private Button returnManipulateVoisinsButton;

    @FXML
    /** Colonne d'action */
    private TableColumn<Gare, Void> action_col;

    @FXML
    /** Label du nom de la ville */
    private Label nomVille_label;

    @FXML
    /** Bouton de rajout de données */
    private Button addButton;

    @FXML
    /** Colonne des codes des gares*/
    private TableColumn<Gare, Integer> codeGare_col;

    @FXML
    /** textfield du code */
    private TextField code_field;

    @FXML
    /** Checkbox estFret */
    private CheckBox estFret_check;

    @FXML
    /** Colonne des estFret */
    private TableColumn<Gare, Boolean> estFret_col;

    @FXML
    /** CheckBox estVoyageur */
    private CheckBox estVoyageur_check;

    @FXML
    /** Colonne des estVoyageur */
    private TableColumn<Gare, Boolean> estVoyageur_col;

    @FXML
    /** Tableau des gares */
    private TableView<Gare> gare_table;

    @FXML
    /** Bouton pour aller à la page principale */
    private Button mainPageButton;

    @FXML
    /** Colonne des noms des gares */
    private TableColumn<Gare, String> nomGare_col;

    @FXML
    /** TextField du nom de gare */
    private TextField nom_field;

    @FXML
    /** Bouton pour retourner à la commune */
    private Button returnManipulateCommuneButton;

    /**
     * Permet d'initialiser le modele et la commune
     * @param model le modele
     * @param commune la commune
     * @param admin statut du compte
     */
    public void setModel(Model model, Commune commune, boolean admin) {
        this.model = model;
        this.admin = admin;
        this.commune = commune;

        //On crée une arraylist avec seulement la commune de la gare
        ArrayList<Commune> laCommune = new ArrayList<Commune>();
        laCommune.add(this.commune);

        //On initialise le model avec la commune
        this.model.setGareDAO(laCommune);

        //On remplit avec les données
        this.remplieTable();

        //On initialise les propriétés des TextField
        this.initialiseTextField();

        //On initialise le label du nom de la ville
        this.nomVille_label.setText(this.commune.getNomCommune());
    }

    @FXML
    /**
     * Initialise le tableau des aéroports dès le lancement de la page
     */
    public void initialize() {

        // Configuration initiale des colonnes du tableau
        this.codeGare_col.setCellValueFactory(new PropertyValueFactory<>("codeGare"));
        this.nomGare_col.setCellValueFactory(new PropertyValueFactory<>("nomGare"));
        this.estFret_col.setCellValueFactory(new PropertyValueFactory<>("estFret"));
        this.estVoyageur_col.setCellValueFactory(new PropertyValueFactory<>("estVoyageur"));

        //On rend éditables la colonne
        this.nomGare_col.setCellFactory(TextFieldTableCell.forTableColumn());

        //Création de la colonne d'action
        this.addActionToTable();
    }

    /**
     * Permet de créer la colonne d'actions des gares
     */
    private void addActionToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "actions"
        Callback<TableColumn<Gare, Void>, TableCell<Gare, Void>> cellFactory = new Callback<TableColumn<Gare, Void>, TableCell<Gare, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Gare, Void> call(TableColumn<Gare, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Gare, Void> cell = new TableCell<Gare, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Supprimer");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                //On garde la gare de la même ligne
                                Gare gare = getTableView().getItems().get(getIndex());

                                // On supprime la gare de la BDD
                                deleteGare(gare);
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
     * Permet de supprimer de la BDD une gare
     * @param gare une gare
     */
    private void deleteGare(Gare gare) {
        //On supprime la gare de la BDD
        this.model.getGareDAO().delete(gare);

        //On réactualise la page en la rechargeant après avoir supprimé la gare
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateGare.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateGareControler controler = loader.getController();
            controler.setModel(this.model, this.commune, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.gare_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Gares");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet de remplir le tableau des gares au chargement de la page
     */
    private void remplieTable() {
        //On cherche les gares de la communes
        ArrayList<Gare> gares = this.model.getGareDAO().findByIdCommune(this.commune.getIdCommune());

        // On la convertit en ObservableList
        ObservableList<Gare> lesGares = FXCollections.observableArrayList(gares);

        // On rajoute les données au tableau de gares
        this.gare_table.setItems(lesGares);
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

        //On crée le textFormatter
        TextFormatter<String> codeFormatter = new TextFormatter<>(integerFilter);
        
        //On initialise la propriété 
        this.code_field.setTextFormatter(codeFormatter);

    }

    @FXML
    /**
     * Permet d'ajouter une nouvelle gare à la BDD
     * @param event un event
     */
    void handleAddButton(ActionEvent event) {

        //On récupère les infos des TextField
        int codeGare = Integer.parseInt(this.code_field.getText());
        String nomgare = this.nom_field.getText();

        //On récupère les infos des CheckBox
        boolean estFret = this.estFret_check.isSelected();
        boolean estVoyageur = this.estVoyageur_check.isSelected();

        //On vérifie si les infos sont valides
        if (nomgare.trim() != "") {

            //On crée un nouvel objet Gare
            Gare gare = new Gare(codeGare, nomgare, this.commune, estFret, estVoyageur);

            //On l'ajoute à la BDD
            this.model.getGareDAO().create(gare);

            //On réactualise la page en la rechargeant après avoir ajouté la gare
            try {

                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateGare.fxml"));
                Parent root = loader.load();

                //rajout du modèle au controlers
                ManipulateGareControler controler = loader.getController();
                controler.setModel(this.model, this.commune, this.admin);

                //On récupère le Stage pour changer la scene
                Stage stage = (Stage) this.gare_table.getScene().getWindow();

                stage.setTitle("Page de manipulation des données - Gares");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FXML
    /**
     * Permet de mettre à jour le nom d'une gare
     * @param event un event
     */
    void handleCommitNom(CellEditEvent<Gare, String> event) {

        //On récupère la gare et on change la valeur par la nouvelle
        Gare gare = (Gare) (event.getRowValue());
        gare.setNomGare(event.getNewValue());

        //On change la valeur dans la BDD
        this.model.getGareDAO().update(gare);
    }

    @FXML
    /**
     * Permet de retourner sur la page principale
     * @param event un event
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
     * Permet de retourner sur la page de manipulation des communes
     * @param event un event
     */
    void handleManipulateCommuneButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateCommune.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateCommuneControler controler = loader.getController();
            controler.setModel(this.model, this.commune.getLeDep(), "", this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Communes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet de revenir à la page des voisins
     * @param event event
     */
    void handleReturnManipulateVoisinsButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateVoisins.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateVoisinsControler controler = loader.getController();
            controler.setModel(this.model, this.commune, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Voisins");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
