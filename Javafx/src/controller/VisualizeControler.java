package controller;

import java.util.ArrayList;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;
import javafx.util.StringConverter;
import model.dao.Model;
import model.data.Aeroport;
import model.data.Commune;
import model.data.CommuneAnnee;
import model.data.Departement;
import model.data.Gare;
 /** 
 * Controleur de la page de visualisation des données qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class VisualizeControler {

    /** Le modèle */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    /** La commune à visualiser*/
    private Commune laCommune;

    /** Le département de la commune à visualiser */
    private Departement leDepartement;

    /** Liste des communes à afficher */
    private ArrayList<Commune> communeAfficher;

    @FXML
    /** Colonne des départements */
    private TableColumn<Commune, Departement> dep_col;

    @FXML
    /** Bouton pour exporter au format csv les données*/
    private Button csvButton;

    @FXML
    /** Tableau des communes */
    private TableView<Commune> table_commune;

    @FXML
    /** Bouton pour actualiser les communes à afficher */
    private Button rechercheButton;

    @FXML
    /** Colonne des communes */
    private TableColumn<Commune, String> commune_col;

    @FXML
    /** Colonne des actions */
    private TableColumn<Commune, Void> action_col;

    @FXML
    /** Bouton pour accéder à la page des graphiques*/
    private Button graphPageButton;

    @FXML
    /** Bouton pour revenir à la page principale */
    private Button mainPageButton;

    @FXML
    /** Checkbox des aéroports */
    private CheckBox checkAero;

    @FXML
    /** Checkbox des apparts */
    private CheckBox checkApparts;

    @FXML
    /** Checkbox des budgets totals*/
    private CheckBox checkBudget;

    @FXML
    /** Checkbox des départements */
    private CheckBox checkDep;

    @FXML
    /** Checkbox des dépenses culturelles */
    private CheckBox checkDepenses;

    @FXML
    /** Checkbox des gares fret */
    private CheckBox checkFret;

    @FXML
    /** Checkbox des maisons */
    private CheckBox checkMaisons;

    @FXML
    /** Checkbox des population */
    private CheckBox checkPop;

    @FXML
    /** Checkbox des prix moyen */
    private CheckBox checkPrix;

    @FXML
    /** Checkbox des prix au m2 moyen */
    private CheckBox checkPrixM2;

    @FXML
    /** Checkbox des surfaces moyennes */
    private CheckBox checkSurf;

    @FXML
    /** Checkbox des voisins */
    private CheckBox checkVoisins;

    @FXML
    /** Checkbox des gares de voyage */
    private CheckBox checkVoyage;

    @FXML
    /** ComboBox pour choisir l'année */
    private ComboBox<Integer> comboBox_annee;

    @FXML
    /** ScrollPane pour scroller le filtre */
    private ScrollPane scrollPane_infos;

    @FXML
    /** TextField de recherche de communes */
    private TextField rechercheField;

    @FXML
    /** VBox pour afficher les infos */
    private VBox vBox_infos;

    @FXML
    /** Label pour afficher le nom de la commune choisie */
    private Label label_nomCommune;

    /**
     * Initialise le modèle, les communes et la commune à visualiser par défaut
     * @param model le modèle
     * @param commune la commune à afficher
     * @param valeurRecherche la valeur de la recherche
     * @param admin statut du compte
     */
    public void setModel(Model model, Commune commune, String valeurRecherche, boolean admin) {
        this.model = model;
        this.admin = admin;
        this.laCommune = commune;

        //On initialise les communes à afficher
        this.communeAfficher = this.determineCommuneAfficher(valeurRecherche);

        //On initialise les infos de la commune
        this.initialisationCommune();

        //On reprend la valeur recherche
        this.rechercheField.setText(valeurRecherche);
    }

    /**
     * Permet de déterminer les communes à afficher avec un String
     * @param valeurRecherche la valeur du TextField de recherche
     * @return Une liste des communes à afficher dans le tableau
     */
    private ArrayList<Commune> determineCommuneAfficher(String valeurRecherche) {
        ArrayList<Commune> ret = new ArrayList<Commune>();

        // On récupère la liste de toutes les communes Bretonnes
        ArrayList<Commune> lesCommunes = this.model.getCommuneDAO().findAll();

        //On garde les communes qui contiennent la chaine de caractère valeurRecherche
        for (Commune commune : lesCommunes) {
            if (commune.getNomCommune().toUpperCase().contains((CharSequence) valeurRecherche.toUpperCase())) {
                ret.add(commune);
            }
        }

        return ret;
    }

    /**
     * Permet d'initialiser les différentes infos par rapport à la commune choisie
     */
    private void initialisationCommune() {

        //On trie par ordre alphabétique les commmunes
        this.trieLesCommunes();

        //On garde le département de la commune
        this.leDepartement = this.laCommune.getLeDep();

        //On réinitialise la liste d'aéroport du dép ainsi que les gares de la commune
        this.leDepartement.setListeAeroports(new ArrayList<Aeroport>());
        this.laCommune.setGares(new ArrayList<Gare>());
        
        //On cherche tous les aéroports du département
        this.model.getAeroportDAO().findByIdDep(this.leDepartement.getIdDep());

        //On initialise la liste de toutes les communes
        ArrayList<Commune> lesCommunes = this.model.getCommuneDAO().findAll();

        //On initialise la CommuneAnneeDAO en fonction de toutes les communes
        this.model.setCommuneAnneeDAO(lesCommunes);

        //On initialise la gareDAO en fonction de toutes les communes
        this.model.setGareDAO(lesCommunes);

        //On initialise la liste des gares
        this.laCommune.setGares(this.model.getGareDAO().findByIdCommune(this.laCommune.getIdCommune()));

        //On cherche les voisins de la commune
        this.laCommune.setListeCommunesVoisines(this.model.getCommuneDAO().findVoisinById(this.laCommune.getIdCommune()));

        //On initialise la commune à visualiser
        this.label_nomCommune.setText(this.laCommune.getNomCommune());

        //On initialise la ComboBox
        this.initialiseComboBoxAnnee();

        //On remplie le tableau avec les communes
        this.remplieTable();
    }

    /**
     * Permet de trier l'ArrayList des communes par ordre alphabétique
     */
    private void trieLesCommunes() {
        for (int i = 0; i < this.communeAfficher.size(); i++) {
            int minimumIndex = this.minimumPosition(i);
            this.swap(i, minimumIndex);
        }
    }

    /**
     * Permet de trouver l'indice du nom le plus petit
     * @param debut debut de la recherche
     * @return l'indice du plus petit nom de commune
     */
    private int minimumPosition (int debut) {
        int ret = 0;

        Commune communeMini = this.communeAfficher.get(debut);
        ret = debut;

        for (int i = debut + 1; i < this.communeAfficher.size(); i++) {

            if (communeMini.getNomCommune().compareToIgnoreCase(this.communeAfficher.get(i).getNomCommune()) >= 1) {
                communeMini = this.communeAfficher.get(i);
                ret = i;
            }
        }
        return ret;
    }

    /**
     * Permet d'interchanger 2 Commune avec 2 indices
     * @param i indice 1
     * @param j indice 2
     */
    private void swap (int i, int j) {
        Commune tmp = this.communeAfficher.get(i);
        this.communeAfficher.set(i, this.communeAfficher.get(j));
        this.communeAfficher.set(j, tmp);
    }

    /**
     * Permet de remplir le tableau des communes une fois initialisé
     */
    private void remplieTable() {
        ObservableList<Commune> communes = FXCollections.observableArrayList(this.communeAfficher);

        //On remplie la table
        this.table_commune.setItems(communes);
    }

    @FXML
    /**
     * Permet de d'initialiser le tableau des communes dès le lancement de la page
     */
    private void initialize() {
        // Configuration initiale des colonnes du tableau

        // Configurer la colonne des départements
        this.dep_col.setCellValueFactory(new Callback<CellDataFeatures<Commune, Departement>, ObservableValue<Departement>>() {
            @Override
            public ObservableValue<Departement> call(CellDataFeatures<Commune, Departement> cellData) {

                //On crée un SimpleObjectProperty à partir du Département
                return new SimpleObjectProperty<>(cellData.getValue().getLeDep());
            }
        });

        //On configure l'affichage de la colonne des départements
        this.dep_col.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<Departement>() {

            @Override
            //Pour afficher dans le tableau
            public String toString(Departement departement) {
                return String.valueOf(departement.getIdDep());
            }

            @Override
            public Departement fromString(String string) {
                return null; 
            }
        }));

        commune_col.setCellValueFactory(new PropertyValueFactory<>("nomCommune"));

        // Ajout de la colonne d'action
        this.addActionToTable();
    }

    /**
     * Permet d'initialiser la colonne d'action dans le tableau
     */
    private void addActionToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "communes"
        Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>> cellFactory = new Callback<TableColumn<Commune, Void>, TableCell<Commune, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<Commune, Void> call(TableColumn<Commune, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<Commune, Void> cell = new TableCell<Commune, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Choisir");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                //On recharge la page avec la nouvelle commune de la même ligne que le bouton
                                Commune commune = getTableView().getItems().get(getIndex());
                                rechargePageAvecNouvelleCommune(commune);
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
     * Permet de recharger la page avec une nouvelle commune
     * @param nouvelleCommune une nouvelle commune
     */
    private void rechargePageAvecNouvelleCommune(Commune nouvelleCommune) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/visualizePage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
            VisualizeControler controler = loader.getController();
            controler.setModel(this.model, nouvelleCommune, this.rechercheField.getText(), this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.table_commune.getScene().getWindow();

            stage.setTitle("Page de visualisation des données");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet d'initialiser la combobox des années
     */
    private void initialiseComboBoxAnnee() {
        //On récupère les communesAnnees de la commune
        ArrayList<CommuneAnnee> communeAnnees = this.model.getCommuneAnneeDAO().findByIdCommune(this.laCommune.getIdCommune());
        ArrayList<Integer> anneesInt = new ArrayList<Integer>();

        //On récupère les années
        for (CommuneAnnee communeAnnee : communeAnnees) {
            anneesInt.add(communeAnnee.getAnnee().getAnnee());
        }

        //On obtient une ObservableList avec l'ArrayList
        ObservableList<Integer> lesAnnees = FXCollections.observableArrayList(anneesInt);

        this.comboBox_annee.setItems(lesAnnees);
        this.comboBox_annee.setValue(lesAnnees.get(0));
    }

    @FXML
    /**
     * Permet de mettre à jour les infos que l'ont souhaite avoir 
     * @param event event
     */
    public void handleCheckButton(ActionEvent event) {

        //On vérifie si le bouton est coché ou décoché 
        if (((CheckBox) (event.getSource())).isSelected()) {

            //On crée le texte avec les infos
            Label info = new Label();
            info.setFont(new Font(22));

            //On choisi quelle info ajouter et on la rajoute
            info.setText(this.chercheInfo(((CheckBox) (event.getSource())), this.comboBox_annee.getValue()));

            //On rajoute la VBox dans le conteneur des infos
            this.vBox_infos.getChildren().add(info);

        } else {
            this.removeInfo(((CheckBox) (event.getSource())));
        }
    }

    /**
     * Permet de supprimer un Label d'un conteneur
     * @param checkBox la checkBox
     */
    private void removeInfo(CheckBox checkBox) {
        Label label = null;

        //On vérifie quelle Checkbox a été modifié
        if (checkBox == this.checkPrixM2) {
            label = this.chercheLabelDansConteneur("Prix au M2 moyen");

        } else if (checkBox == this.checkSurf) {
            label = this.chercheLabelDansConteneur("Surface moyenne");

        } else if (checkBox == this.checkPrix) {
            label = this.chercheLabelDansConteneur("Prix moyen");

        } else if (checkBox == this.checkPop) {
            label = this.chercheLabelDansConteneur("Population");

        } else if (checkBox == this.checkDep) {
            label = this.chercheLabelDansConteneur("Département");

        } else if (checkBox == this.checkAero) {
            label = this.chercheLabelDansConteneur("Nombre d'aéroport dans le département");

        } else if (checkBox == this.checkBudget) {
            label = this.chercheLabelDansConteneur("Budget total");

        } else if (checkBox == this.checkDepenses) {
            label = this.chercheLabelDansConteneur("Dépenses culturelles totales");

        } else if (checkBox == this.checkApparts) {
            label = this.chercheLabelDansConteneur("Nombre d'appartements");

        } else if (checkBox == this.checkMaisons) {
            label = this.chercheLabelDansConteneur("Nombre de maisons");

        } else if (checkBox == this.checkFret) {
            label = this.chercheLabelDansConteneur("Nombre de gares fret");

        } else if (checkBox == this.checkVoisins) {
            label = this.chercheLabelDansConteneur("Nombre de communes voisines");

        } else if (checkBox == this.checkVoyage) {
            label = this.chercheLabelDansConteneur("Nombre de gares de voyage");

        }

        this.vBox_infos.getChildren().remove(label);
    }

    /**
     * Cherche le bon Label dans le conteneur à l'aide d'un String
     * @param text un texte qui permet de chercher le bon Label
     * @return Le Label qui contient le texte
     */
    private Label chercheLabelDansConteneur(String text) {
        Label ret = null;

        int i = 0;
        boolean trouve = false;

        while (i < this.vBox_infos.getChildren().size() && !trouve) {
            //On vérifie le texte de chaque Label
            Label label = ((Label) (this.vBox_infos.getChildren().get(i)));

            if (label.getText().startsWith(text)) {
                trouve = true;
                ret = label;
            }

            i++;
        }

        return ret;
    }

    /**
     * Permet de choisir les infos à visualiser sur la nouvelle ligne
     * @param checkBox la CheckBox activé
     * @return un String des infos
     */
    private String chercheInfo(CheckBox checkBox, int annee) {
        String ret = "";

        //On cherche les bonnes infos
    
        CommuneAnnee communeAnnees = this.model.getCommuneAnneeDAO().findByIdCommuneAndAnnee(this.laCommune.getIdCommune(), annee);
        
        //On vérifie quelle Checkbox a été modifié
        if (checkBox == this.checkPrixM2) {
            ret += "Prix au M2 moyen : " + communeAnnees.getPrixM2Moyen() + " €";

        } else if (checkBox == this.checkSurf) {
            ret += "Surface moyenne : " + communeAnnees.getSurfaceMoy() + " m²";

        } else if (checkBox == this.checkPrix) {
            ret += "Prix moyen : " + communeAnnees.getPrixMoyen() + " €";

        } else if (checkBox == this.checkPop) {
            if (communeAnnees.getPopulation() != -1) {
                ret += "Population : " + communeAnnees.getPopulation();
            } else{
                ret += "Population : Aucune données";
            }

        } else if (checkBox == this.checkDep) {
            ret += "Département : " + this.laCommune.getLeDep().getNomDep();

        } else if (checkBox == this.checkAero) {
            ret += "Nombre d'aéroport dans le département : " + this.leDepartement.getListeAeroports().size();

        } else if (checkBox == this.checkBudget) {
            if (communeAnnees.getBudgetTotal() != -1) {
                ret += "Budget total : " + communeAnnees.getBudgetTotal() + " €";
            } else {
                ret += "Budget total : Aucune données";
            }

        } else if (checkBox == this.checkDepenses) {
            if (communeAnnees.getDepCulturellesTotales() != -1) {
                ret += "Dépenses culturelles totales : " + communeAnnees.getDepCulturellesTotales() + " €";
            } else {
                ret += "Dépenses culturelles totales : Aucune données";
            }

        } else if (checkBox == this.checkApparts) {
            ret += "Nombre d'appartements : " + communeAnnees.getNbApparts();

        } else if (checkBox == this.checkMaisons) {
            ret += "Nombre de maisons : " + communeAnnees.getNbMaisons();

        } else if (checkBox == this.checkFret) {
            ret += "Nombre de gares fret : " + this.laCommune.howManyGareFret();

        } else if (checkBox == this.checkVoisins) {
            ret += "Nombre de communes voisines : " + this.laCommune.getVoisins().size();

        } else if (checkBox == this.checkVoyage) {
            ret += "Nombre de gares de voyage : " + this.laCommune.howManyGareVoyageur();
        }

        return ret;
    }

    @FXML
    /**
     * Permet d'aller vers la page de comparateurs et graphiques
     * @param event event
     */
    public void handleGraphPageButton(ActionEvent event) {
        try {
            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/graphPage.fxml"));
            Parent root = loader.load();

            //Rajout du modèle au controler
            GraphControler controler = loader.getController();
            controler.setModel(this.model, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Page des graphes");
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
     * Permet de mettre à jour les infos en fonction de l'année
     * @param event event
     */
    void handleComboBoxAnnee(ActionEvent event) {
        //On récupère les Label puis on les met à jour
        ObservableList<Node> infos = this.vBox_infos.getChildren();
        this.changeInfo(infos);
    }

    /**
     * Permet de mettre à jour les infos
     * @param infos une ObservableList
     */
    private void changeInfo(ObservableList<Node> infos) {
        for (Node node : infos) {
            Label label = ((Label) (node));
            label.setText(this.trouveNouvelleInfo(label, this.comboBox_annee.getValue()));
        }
    }

    /**
     * Permet d'avoir les infos de la bonne année à partir d'un label existant
     * @param label un label existant
     * @param annee une année
     * @return un String avec des bonnes infos
     */
    private String trouveNouvelleInfo(Label label, int annee) {
        String ret = "";

        //On cherche les bonnes infos
        CommuneAnnee communeAnnees = this.model.getCommuneAnneeDAO().findByIdCommuneAndAnnee(this.laCommune.getIdCommune(), annee);

        if (label.getText().startsWith("Prix au M2 moyen")) {
            ret += "Prix au M2 moyen : " + communeAnnees.getPrixM2Moyen() + " €";

        } else if (label.getText().startsWith("Prix moyen")) {
            ret += "Prix moyen : " + communeAnnees.getPrixMoyen() + " €";

        } else if (label.getText().startsWith("Surface moyenne")) {
            ret += "Surface moyenne : " + communeAnnees.getSurfaceMoy() + " m²";

        } else if (label.getText().startsWith("Population")) {
            if (communeAnnees.getPopulation() != -1) {
                ret += "Population : " + communeAnnees.getPopulation();
            } else{
                ret += "Population : Aucune données";
            }

        } else if (label.getText().startsWith("Département")) {
            ret += "Département : " + this.laCommune.getLeDep().getNomDep();

        } else if (label.getText().startsWith("Nombre d'aéroport dans le département")) {
            ret += "Nombre d'aéroport dans le département : " + this.leDepartement.getListeAeroports().size();

        } else if (label.getText().startsWith("Dépenses culturelles totales")) {
            if (communeAnnees.getDepCulturellesTotales() != -1) {
                ret += "Dépenses culturelles totales : " + communeAnnees.getDepCulturellesTotales() + " €";
            } else {
                ret += "Dépenses culturelles totales : Aucune données";
            }

        } else if (label.getText().startsWith("Budget total")) {
            if (communeAnnees.getBudgetTotal() != -1) {
                ret += "Budget total : " + communeAnnees.getBudgetTotal() + " €";
            } else {
                ret += "Budget total : Aucune données";
            }

        } else if (label.getText().startsWith("Nombre d'appartements")) {
            ret += "Nombre d'appartements : " + communeAnnees.getNbApparts();

        } else if (label.getText().startsWith("Nombre de maisons")) {
            ret += "Nombre de maisons : " + communeAnnees.getNbMaisons();

        } else if (label.getText().startsWith("Nombre de gares fret")) {
            ret += "Nombre de gares fret : " + this.laCommune.howManyGareFret();

        } else if (label.getText().startsWith("Nombre de communes voisines")) {
            ret += "Nombre de communes voisines : " + this.laCommune.getVoisins().size();

        } else if (label.getText().startsWith("Nombre de gares de voyage")) {
            ret += "Nombre de gares de voyage : " + this.laCommune.howManyGareVoyageur();

        }

        return ret;
    }

    @FXML
    /**
     * Permet d'actualiser les communes à afficher
     * @param event event
     */
    void handleAction(ActionEvent event) {
        //On récupère la valeur du textField
        String rechercheNom = this.rechercheField.getText();

        //On recharge la page avec la recherche
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/visualizePage.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            VisualizeControler controler = loader.getController();
            controler.setModel(this.model, this.laCommune, rechercheNom, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.table_commune.getScene().getWindow();

            stage.setTitle("Page de visualisation des données");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    
    @FXML
    /**
     * Permet d'exporter les données d'une commune dans un fichier csv
     * @param event event
     */
    void handleExport(ActionEvent event) {

        //On crée un nouveau FileChooser
        FileChooser fileChooser = new FileChooser();

        //On défini le titre de la fenêtre
        fileChooser.setTitle("Exporter les données en CSV");

        //On défini le répertoire initial
        fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));

        //On défini l'extension csv par défaut
        ExtensionFilter extension = new FileChooser.ExtensionFilter("Fichiers CSV (*.csv)", "*.csv");
        fileChooser.getExtensionFilters().add(extension);

        //On récupère le stage actuel
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

        //On affiche la fenêtre pour enregistrer le fichier
        File file = fileChooser.showSaveDialog(stage);

        //Si un fichier à été sélectionné
        if (file != null) {

            //On force le fichier à être en csv si il n'a pas l'extension .csv
            if (!file.getName().toLowerCase().endsWith(".csv")) {
                file = new File(file.getAbsolutePath() + ".csv");
            }

            //On crée un BufferedWriter pour écrire dans le csv
            try (BufferedWriter bf = new BufferedWriter(new FileWriter(file))) {

                //On crée les colonnes
                String colonne = "Annee,PrixMoyen,PrixM2Moyen,SurfaceMoyenne,NbMaisons,NbApparts,depensesCulturellesTotales,BudgetTotal,Population ";

                //On écris l'en-tête
                bf.write(colonne);
                bf.newLine();

                //On remplis avec les données de la commune
                ArrayList<CommuneAnnee> donnees = this.model.getCommuneAnneeDAO().findByIdCommune(this.laCommune.getIdCommune());

                for (CommuneAnnee donnee : donnees) {

                    //On trouve les données à afficher
                    String ligne = this.creeLigneCSV(donnee);

                    //On écris dans le csv
                    bf.write(ligne);
                    bf.newLine();
                }
            
                //On affiche une pop-up pour prévenir que l'export est fini
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/confirmationPage.fxml"));
                    Parent root = loader.load();

                    ConfirmationControler controler = loader.getController();
                    controler.setMessage("Export fini !");

                    //On crée un nouveau Stage
                    Stage newStage = new Stage();

                    newStage.initStyle(StageStyle.UNDECORATED);
                    newStage.setScene(new Scene(root));
                    newStage.show();
                    newStage.setResizable(false);

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Permet de rajouter les infos à chaques années
     * @param donnee les données d'une année
     * @return Une ligne à afficher dans le CSV
     */
    private String creeLigneCSV(CommuneAnnee donnee) {
        return donnee.getAnnee().getAnnee() + "," + donnee.getPrixMoyen() + "," + donnee.getPrixM2Moyen() + "," + donnee.getSurfaceMoy() + "," + donnee.getNbMaisons() + "," + donnee.getNbApparts() + "," + donnee.getDepCulturellesTotales() +  "," + donnee.getBudgetTotal() + "," + donnee.getPopulation();
    }
}