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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Callback;
import model.dao.Model;
import model.data.Commune;
import model.data.Departement;

 /** 
 * Controleur de la page de manipulation des données des communes qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateCommuneControler {

    /** Le modèle */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    /** Le département des communes à mettre dans le tableau */
    private Departement departement;

    /** Les communes à afficher dans le tableau */
    private ArrayList<Commune> communeAfficher;

    @FXML
    /** Label du nom du département */
    private Label nomDep_label;

    @FXML
    /** TextField pour rechercher une commune */
    private TextField rechercheField;

    @FXML
    /** Colonne des données annuelles des communes */
    private TableColumn<Commune, Void> donnees_col;

    @FXML
    /** Tableau de communes */
    private TableView<Commune> commune_table;

    @FXML
    /** Colonne des gares */
    private TableColumn<Commune, Void> gares_col;

    @FXML
    /** Colonne des id */
    private TableColumn<Commune, Integer> idCommune_col;

    @FXML
    /** Bouton pour retourner à la page principale */
    private Button mainPageButton;

    @FXML
    /** Colonne des noms */
    private TableColumn<Commune, String> nomCommune_col;

    @FXML
    /** Bouton qui permet de retourner à la page de manipulation des départements */
    private Button returnManipulateButton;

    @FXML
    /** Colonne des voisins de la commune */
    private TableColumn<Commune, Void> voisins_col;

    @FXML
    /** Bouton pour actualiser les communes */
    private Button rechercheButton;

    /**
     * Permet d'initialiser le modele et le département
     * @param model le modele
     * @param departement le département
     * @param valeurRecherche la valeur du TextField de recherche
     * @param admin statut du compte
     */
    public void setModel(Model model, Departement departement, String valeurRecherche, boolean admin) {
        this.model = model;
        this.admin = admin;
        this.departement = departement;

        //On initialise les communes à afficher
        this.communeAfficher = this.determineCommuneAfficher(valeurRecherche);

        //On remplie le tableau avec les communes à afficher
        this.remplieTable();

        //On remet à la valeur qu'on vient de chercher
        this.rechercheField.setText(valeurRecherche);

        this.nomDep_label.setText(this.departement.getNomDep());
    }

    /**
     * Permet de déterminer les communes à afficher avec un String
     * @param valeurRecherche la valeur du TextField de recherche
     * @return Une liste des communes à afficher dans le tableau
     */
    private ArrayList<Commune> determineCommuneAfficher(String valeurRecherche) {
        ArrayList<Commune> ret = new ArrayList<Commune>();

        // On récupère la liste des communes en fonction du département
        ArrayList<Commune> lesCommunes = this.model.getCommuneDAO().findByIdDep(this.departement.getIdDep());

        //On garde les communes qui contiennent la chaine de caractère valeurRecherche
        for (Commune commune : lesCommunes) {
            if (commune.getNomCommune().toUpperCase().contains((CharSequence) valeurRecherche.toUpperCase())) {
                ret.add(commune);
            }
        }

        return ret;
    }

    /**
     * Remplie le tableau de communes avec des valeurs
     */
    private void remplieTable() {

        // On la convertit en ObservableList
        ObservableList<Commune> lesComs = FXCollections.observableArrayList(this.communeAfficher);

        // On rajoute les données au tableau de départements
        this.commune_table.setItems(lesComs);
    }

    @FXML
    /**
     * Initialise le tableau des communes dès le lancement de la page
     */
    public void initialize() {

        // Configuration initiale des colonnes du tableau
        this.idCommune_col.setCellValueFactory(new PropertyValueFactory<>("idCommune"));
        this.nomCommune_col.setCellValueFactory(new PropertyValueFactory<>("nomCommune"));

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
        this.donnees_col.setCellFactory(cellFactory);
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
            Stage stage = (Stage) this.commune_table.getScene().getWindow();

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

        // On définis le constructeur de cellule de la colonne "communes_col"
        this.voisins_col.setCellFactory(cellFactory);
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
            Stage stage = (Stage) this.commune_table.getScene().getWindow();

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
            Stage stage = (Stage) this.commune_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Gares");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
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
     * Permet d'actualiser les communes à afficher
     * @param event event
     */
    void handleRechercheButton(ActionEvent event) {
        //On récupère la valeur du textField
        String rechercheNom = this.rechercheField.getText();

        //On recharge la page avec la recherche
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateCommune.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateCommuneControler controler = loader.getController();
            controler.setModel(this.model, this.departement, rechercheNom, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.commune_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Communes");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
