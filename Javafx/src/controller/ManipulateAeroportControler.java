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
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.Callback;
import model.dao.Model;
import model.data.Aeroport;
import model.data.Departement;

/** 
 * Controleur de la page de manipulation des données des aéroports qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateAeroportControler {
    
    /** Le modèle */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    /** Le département des aéroports */
    private Departement departement;

    @FXML
    /** Label du nom du département */
    private Label nomDep_label;

    @FXML
    /** Bouton pour ajouter un aéroport */
    private Button addButton;

    @FXML
    /** TextField du nom */
    private TextField nom_field;

    @FXML
    /** TextField de l'adresse */
    private TextField adresse_field;

    @FXML
    /** Colonne d'actions */
    private TableColumn<Aeroport, Void> action_col;

    @FXML
    /** Colonne des adresses */
    private TableColumn<Aeroport, String> adresse_col;

    @FXML
    /** Tableau des aéroports */
    private TableView<Aeroport> aeroports_table;

    @FXML
    /** Bouton pour la page principale */
    private Button mainPageButton;

    @FXML
    /** Colonne des noms */
    private TableColumn<Aeroport, String> nomAeroport_col;

    @FXML
    /** Bouton pour retourner à la page de manipulation des départements */
    private Button returnManipulateButton;

    /**
     * Permet d'initialiser le modele et le département
     * @param model le modele
     * @param departement le département
     * @param admin true si le compte est admin, false sinon
     */
    public void setModel(Model model, Departement departement, boolean admin) {
        this.model = model;
        this.departement = departement;
        this.admin = admin;
        this.remplieTable();

        //On initialise le label du nom du département
        this.nomDep_label.setText(this.departement.getNomDep());
    }

    @FXML
    /**
     * Initialise le tableau des aéroports dès le lancement de la page
     */
    public void initialize() {

        // Configuration initiale des colonnes du tableau
        this.nomAeroport_col.setCellValueFactory(new PropertyValueFactory<>("nom"));
        this.adresse_col.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        //On rend éditables colonnes
        this.adresse_col.setCellFactory(TextFieldTableCell.forTableColumn());

        //Création de la colonne d'action
        this.addActionToTable();
        
    }

    /**
     * Remplie le tableau d'aéroports avec des valeurs
     */
    private void remplieTable() {

        // On récupère la liste des aéroports en fonction du département
        ArrayList<Aeroport> lesAeroports = this.model.getAeroportDAO().findByIdDep(this.departement.getIdDep());

        // On la convertit en ObservableList
        ObservableList<Aeroport> lesAeros = FXCollections.observableArrayList(lesAeroports);

        // On rajoute les données au tableau d'aéroports
        this.aeroports_table.setItems(lesAeros);
    }

    /**
     * Permet de créer la colonne d'actions des aéroports
     */
    private void addActionToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "actions"
        Callback<TableColumn<Aeroport, Void>, TableCell<Aeroport, Void>> cellFactory = new Callback<TableColumn<Aeroport, Void>, TableCell<Aeroport, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Aeroport, Void> call(TableColumn<Aeroport, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Aeroport, Void> cell = new TableCell<Aeroport, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Supprimer");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                //On garde l'aéroport de la même ligne
                                Aeroport aeroport = getTableView().getItems().get(getIndex());

                                // On supprime l'aéroport de la BDD
                                deleteAeroport(aeroport);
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
        this.action_col.setCellFactory(cellFactory);
    }

    /**
     * Permet de supprimer l'aéroport de la BDD
     * @param aeroport un aéroport à supprimer
     */
    private void deleteAeroport(Aeroport aeroport) {

        //On supprime l'aéroport de la BDD
        this.model.getAeroportDAO().delete(aeroport);

        //On réactualise la page en la rechargeant après avoir supprimé l'aéroport
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateAeroport.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateAeroportControler controler = loader.getController();
            controler.setModel(this.model, this.departement, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.aeroports_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Aéroports");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    /**
     * Permet d'Update la BDD quand l'adresse à été changé
     * @param event event
     */
    void handleCommitAdresse(CellEditEvent<Aeroport, String> event) {

        //On récupère l'aéroport et on change la valeur par la nouvelle
        Aeroport aeroport = (Aeroport) (event.getRowValue());
        aeroport.setAdresse(event.getNewValue());

        //On change la valeur dans la BDD
        this.model.getAeroportDAO().update(aeroport);
    }

    @FXML
    /**
     * permet de retourner à la page principale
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
     * permet de retourner à la page de manipulation
     * @param event event
     */
    void handleManipulateButton(ActionEvent event) {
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
     * Permet d'ajouter un aéroport à la BDD
     * @param event l'event
     */
    void handleAddButton(ActionEvent event) {

        //On récupère les infos des TextField
        String nom = this.nom_field.getText();
        String adresse = this.adresse_field.getText();

        //On vérifie si les infos sont valides
        if (nom.trim() != "" && adresse.trim() != "") {

            //On crée un nouvel objet Aéroport
            Aeroport aeroport = new Aeroport(nom, adresse, this.departement);

            //On l'ajoute à la BDD
            this.model.getAeroportDAO().create(aeroport);

            //On réactualise la page en la rechargeant après avoir ajouté l'aéroport
            try {

                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateAeroport.fxml"));
                Parent root = loader.load();

                //rajout du modèle au controlers
                ManipulateAeroportControler controler = loader.getController();
                controler.setModel(this.model, this.departement, this.admin);

                //On récupère le Stage pour changer la scene
                Stage stage = (Stage) this.aeroports_table.getScene().getWindow();

                stage.setTitle("Page de manipulation des données - Aéroports");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
