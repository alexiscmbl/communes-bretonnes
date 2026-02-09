package controller;

import java.util.ArrayList;
import java.util.function.UnaryOperator;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.TextFormatter.Change;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.FloatStringConverter;
import javafx.util.converter.IntegerStringConverter;
import model.dao.Model;
import model.data.Annee;
import model.data.Commune;
import model.data.CommuneAnnee;
/** 
 * Controleur de la page de manipulation des données qui permet de gérer les liaisons entre modèle et vue pour l'application "Communes Bretonnes"
 * @author Alexis Cesmat-Belliard
 * @version 0.0.1
 */
public class ManipulateDonneesControler {
    
    /** Modele */
    private Model model;

    /** Permet de savoir si le compte est admin ou non */
    private boolean admin;

    /** La commune */
    private Commune commune;

    @FXML
    /** Colonne d'action */
    private TableColumn<CommuneAnnee, Void> action_col;

    @FXML
    /** Bouton pour rajouter des données */
    private Button addButton;

    @FXML
    /** Colonne des années */
    private TableColumn<CommuneAnnee, Annee> annee_col;

    @FXML
    /** ComboBox des années disponibles */
    private ComboBox<Integer> annee_comboBox;

    @FXML
    /** Colonne des apparts*/
    private TableColumn<CommuneAnnee, Integer> appart_col;

    @FXML
    /** TextField des apparts */
    private TextField appartsField;

    @FXML
    /** TextField des budgets */
    private TextField budgetField;

    @FXML
    /** Colonne des budgets */
    private TableColumn<CommuneAnnee, Float> budget_col;

    @FXML
    /** TextField des dépenses culturelles totales */
    private TextField depCulturelleField;

    @FXML
    /** Colonne des dépenses culturelles totales */
    private TableColumn<CommuneAnnee, Float> depCulturelle_col;

    @FXML
    /** Tableau des données */
    private TableView<CommuneAnnee> donnees_table;

    @FXML
    /** Bouton pour revenir à la page principale */
    private Button mainPageButton;

    @FXML
    /** Colonne des maisons */
    private TableColumn<CommuneAnnee, Integer> maison_col;

    @FXML
    /** TextField des maisons */
    private TextField maisonsField;

    @FXML
    /** textField de la population */
    private TextField populationField;

    @FXML
    /** Colonne des populations */
    private TableColumn<CommuneAnnee, Float> population_col;

    @FXML
    /** TextField des prixMoyen */
    private TextField prixMoyenField;

    @FXML
    /** Colonne des prix moyen au M2*/
    private TableColumn<CommuneAnnee, Float> prixMoyenM2_col;

    @FXML
    /** bouton pour retourner à la page précédente */
    private Button returnManipulateCommuneButton;

    @FXML
    /** TextField des surfaces moyenne */
    private TextField surfMoyenneField;

    @FXML
    /** Label du nom de la ville */
    private Label nomVille_label;

    @FXML
    /** Colonne des surface moyenne */
    private TableColumn<CommuneAnnee, Float> surfMoyenne_col;

    @FXML
    /** Bouton qui permet de retourner à la page des voisins */
    private Button returnManipulateVoisinsButton;

    /**
     * Permet d'initialiser le modèle et la commune
     * @param model le model
     * @param commune la commune
     * @param admin statut du compte
     */
    public void setModel(Model model, Commune commune, boolean admin) {
        this.model = model;
        this.admin = admin;
        this.commune = commune;

        //On crée une arraylist avec seulement la commune des données
        ArrayList<Commune> laCommune = new ArrayList<Commune>();
        laCommune.add(this.commune);

        //On initialise le model avec la commune
        this.model.setCommuneAnneeDAO(laCommune);

        //On remplit les données
        this.remplieTable();

        //On initialise la comboBox des années à rajouter
        this.initialiseComboBoxAnnee();

        //On initialise les propriétés des TextField
        this.initialiseTextField();

        //initialisation du nom de la ville
        this.nomVille_label.setText(this.commune.getNomCommune());
        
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
        TextFormatter<String> maisonFormatter = new TextFormatter<>(integerFilter);
        TextFormatter<String> appartFormatter = new TextFormatter<>(integerFilter);
        
        TextFormatter<String> prixFormatter = new TextFormatter<>(floatFilter);
        TextFormatter<String> surfaceFormatter = new TextFormatter<>(floatFilter);
        TextFormatter<String> depCultureFormatter = new TextFormatter<>(floatFilter);
        TextFormatter<String> budgetFormatter = new TextFormatter<>(floatFilter);
        TextFormatter<String> populationFormatter = new TextFormatter<>(floatFilter);

        //On initialise les propriétés des entiers
        this.maisonsField.setTextFormatter(maisonFormatter);
        this.appartsField.setTextFormatter(appartFormatter);

        //On initialise les propriétés des floats
        this.prixMoyenField.setTextFormatter(prixFormatter);
        this.surfMoyenneField.setTextFormatter(surfaceFormatter);
        this.depCulturelleField.setTextFormatter(depCultureFormatter);
        this.budgetField.setTextFormatter(budgetFormatter);
        this.populationField.setTextFormatter(populationFormatter);
    }

    /**
     * Permet d'initialiser la ComboBox des années à rajouter
     */
    private void initialiseComboBoxAnnee() {
        //On cherche toutes les années disponibles à rajouter
        ArrayList<Integer> lesAnneesDispo = this.chercheAnnee();

        //On obtient une ObservableList avec l'ArrayList
        ObservableList<Integer> lesAnnees = FXCollections.observableArrayList(lesAnneesDispo);

        //On initialise la comboBox des années avec les années disponibles
        this.annee_comboBox.setItems(lesAnnees);
        this.annee_comboBox.setValue(lesAnneesDispo.get(0));
    }

    /**
     * Cherche les années disponibles à rajouter dans la BDD
     * @return une liste des années disponibless
     */
    private ArrayList<Integer> chercheAnnee() {
        ArrayList<Integer> ret = new ArrayList<Integer>();
        ArrayList<Annee> annees = this.model.getAnneeDAO().findAll();

        for (Annee annee : annees) {
            //Si l'année n'existe pas dans la BDD on rajoute aux années dispo
            if (!this.existeDeja(annee.getAnnee())) {
                ret.add(annee.getAnnee());
            }
        }

        return ret;
    }

    /**
     * Permet de vérifier si une année existe déjà dans le tableau
     * @param annee une année
     * @return true si l'année existe déjà, false sinon
     */
    private boolean existeDeja(int annee) {
        boolean ret = false;

        ObservableList<CommuneAnnee> donnees = donnees_table.getItems();

        //On parcours le tableau
        int i = 0;
        while (i < donnees.size() && !ret) {
            if (donnees.get(i).getAnnee().getAnnee() == annee) {
                ret = true;
            }
            i++;
        }

        return ret;
    }

    /**
     * Permet de remplir le tableau avec des données
     */
    private void remplieTable() {
        //On cherche les données de la commune
        ArrayList<CommuneAnnee> donnees = this.model.getCommuneAnneeDAO().findByIdCommune(this.commune.getIdCommune());

        // On la convertit en ObservableList
        ObservableList<CommuneAnnee> lesDonnees = FXCollections.observableArrayList(donnees);

        // On rajoute les données au tableau de données
        this.donnees_table.setItems(lesDonnees);
    }

    
    @FXML
    /**
     * Initialise le tableau des données dès le lancement de la page
     */
    public void initialize() {
        
        // Configuration initiale des colonnes du tableau
        
        // Configurer la colonne des années
        this.annee_col.setCellValueFactory(new Callback<CellDataFeatures<CommuneAnnee, Annee>, ObservableValue<Annee>>() {
            @Override
            public ObservableValue<Annee> call(CellDataFeatures<CommuneAnnee, Annee> cellData) {

                //On crée un SimpleObjectProperty à partir de l'Annee
                return new SimpleObjectProperty<>(cellData.getValue().getAnnee());
            }
        });

        //On configure l'affichage de la colonne des années
        this.annee_col.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<Annee>() {

            @Override
            //Pour afficher dans le tableau
            public String toString(Annee annee) {
                return String.valueOf(annee.getAnnee());
            }

            @Override
            public Annee fromString(String string) {
                int anneeInt = Integer.parseInt(string);
                return new Annee(anneeInt, 0);
            }
        }));

        this.prixMoyenM2_col.setCellValueFactory(new PropertyValueFactory<>("prixM2Moyen"));
        this.surfMoyenne_col.setCellValueFactory(new PropertyValueFactory<>("surfaceMoy"));
        this.maison_col.setCellValueFactory(new PropertyValueFactory<>("nbMaisons"));
        this.appart_col.setCellValueFactory(new PropertyValueFactory<>("nbApparts"));
        this.depCulturelle_col.setCellValueFactory(new PropertyValueFactory<>("depCulturellesTotales"));
        this.budget_col.setCellValueFactory(new PropertyValueFactory<>("budgetTotal"));
        this.population_col.setCellValueFactory(new PropertyValueFactory<>("population"));

        //On rend éditables les colonnes
        
        this.prixMoyenM2_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));
        this.surfMoyenne_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));
        this.maison_col.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        this.appart_col.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        this.depCulturelle_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));
        this.budget_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));
        this.population_col.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));

        //Création de la colonne d'action
        this.addActionToTable();
        
    }

    /**
     * Permet de créer la colonne d'action du tableau
     */
    private void addActionToTable() {
        //Classe anonyme pour définir le créateur de cellules de la colonne "actions"
        Callback<TableColumn<CommuneAnnee, Void>, TableCell<CommuneAnnee, Void>> cellFactory = new Callback<TableColumn<CommuneAnnee, Void>, TableCell<CommuneAnnee, Void>>() {

            //Redéfinition de la méthode call qui permet de renvoyer un cellule avec un bouton
            @Override
            public TableCell<CommuneAnnee, Void> call(TableColumn<CommuneAnnee, Void> param) {

                //Classe anonyme pour définir le contenu de la cellule
                TableCell<CommuneAnnee, Void> cell = new TableCell<CommuneAnnee, Void>() {
                    
                    //Création d'un bouton
                    private Button btn = new Button("Supprimer");
                    
                    {   
                        // On écoute le bouton
                        btn.setOnAction(new EventHandler<ActionEvent>() {
                            
                            // Quand le bouton est pressé
                            @Override
                            public void handle(ActionEvent event) {

                                //On garde la donnée de la même ligne
                                CommuneAnnee donnee = getTableView().getItems().get(getIndex());

                                // On supprime la gare de la BDD
                                deleteDonnee(donnee);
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
     * Permet de supprimer une donnée de la BDD
     * @param donnee une donnée
     */
    private void deleteDonnee(CommuneAnnee donnee) {
        //On supprime la donnée de la BDD
        this.model.getCommuneAnneeDAO().delete(donnee);

        //On réactualise la page en la rechargeant après avoir supprimé la donnée
        try {

            // Chargement du FXML pour la nouvelle page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateDonnees.fxml"));
            Parent root = loader.load();

            //rajout du modèle au controler
            ManipulateDonneesControler controler = loader.getController();
            controler.setModel(this.model, this.commune, this.admin);

            //On récupère le Stage pour changer la scene
            Stage stage = (Stage) this.donnees_table.getScene().getWindow();

            stage.setTitle("Page de manipulation des données - Données Annuelles");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Permet de vérifier si les champs TextField sont valide ou non
     * @return true si ils sont valident, false sinon
     */
    private boolean valide() {
        boolean ret = true;

        if (this.appartsField.getText().trim().equals("")) {
            ret = false;
        }

        if (this.maisonsField.getText().trim().equals("")) {
            ret = false;
        }

        if (this.prixMoyenField.getText().trim().equals("")) {
            ret = false;
        }

        if (this.surfMoyenneField.getText().trim().equals("")) {
            ret = false;
        }

        return ret;
    }

    @FXML
    /**
     * Permet de rajouter une donnée à la BDD
     * @param event event
     */
    void handleAddButton(ActionEvent event) {

        //On vérifie si les champs sont valides
        if (this.valide()) {
            //On récupère toutes les infos des TextField
            float prixM2Moyen = Float.parseFloat(this.prixMoyenField.getText());
            float surfaceMoyenne = Float.parseFloat(this.surfMoyenneField.getText());
            float prixMoyen = prixM2Moyen * surfaceMoyenne;

            float depenseCulturelle;
            //Si il n'y à rien on met à -1
            if (this.depCulturelleField.getText().trim().equals("")) {
                depenseCulturelle = -1f;
            } else {
                depenseCulturelle = Float.parseFloat(this.depCulturelleField.getText());
            }

            float budgetTotal;
            //Si il n'y à rien on met à -1
            if (this.budgetField.getText().trim().equals("")) {
                budgetTotal = -1f;
            } else {
                budgetTotal = Float.parseFloat(this.budgetField.getText());
            }

            float population;
            //Si il n'y à rien on met à -1
            if (this.populationField.getText().trim().equals("")) {
                population = -1f;
            } else {
                population = Float.parseFloat(this.populationField.getText());
            }

            int nbMaisons = Integer.parseInt(this.maisonsField.getText());
            int nbApparts = Integer.parseInt(this.appartsField.getText());

            //On récupère l'année de la ComboBox
            int annee = this.annee_comboBox.getValue();

            //On cherche l'objet année correspondant
            Annee lAnnee = this.model.getAnneeDAO().findByAnnee(annee);

            //On crée un nouvel objet CommuneAnnee
            CommuneAnnee donnee = new CommuneAnnee(this.commune, lAnnee, nbMaisons, nbApparts, prixMoyen, prixM2Moyen, surfaceMoyenne, depenseCulturelle, budgetTotal, population);

            //On rajoute à la BDD
            this.model.getCommuneAnneeDAO().create(donnee);

            //On recharge la page après avoir rajouté la donnée
            try {

                // Chargement du FXML pour la nouvelle page
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/manipulateDonnees.fxml"));
                Parent root = loader.load();

                //rajout du modèle au controlers
                ManipulateDonneesControler controler = loader.getController();
                controler.setModel(this.model, this.commune, this.admin);

                //On récupère le Stage pour changer la scene
                Stage stage = (Stage) this.donnees_table.getScene().getWindow();

                stage.setTitle("Page de manipulation des données - Données Annuelles");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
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

    @FXML
    /**
     * Permet de revenir à la page des communes
     * @param event event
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

    @FXML
    /**
     * Permet de mettre à jour le nombre d'appartements
     * @param event un event
     */
    void commitApparts(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        //On vérifie la valeur
        if (newValue != null && newValue.intValue() >= 0) {
            donnee.setNbApparts(newValue.intValue());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }

    @FXML
    /**
     * Permet de mettre à jour le budget
     * @param event un event
     */
    void commitBudget(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        if (newValue != null && (newValue.floatValue() >= 0 || newValue.floatValue() == -1)) {
            donnee.setBudgetTotal(newValue.floatValue());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }

    @FXML
    /**
     * Permet de mettre à jour les dépenses culturelles totales
     * @param event un event
     */
    void commitDepenses(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        if (newValue != null && (newValue.floatValue() >= 0 || newValue.floatValue() == -1)) {
            donnee.setDepCulturellesTotales(newValue.floatValue());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }

    @FXML
    /**
     * Permet de mettre à jour le nombre de maisons
     * @param event un event
     */
    void commitMaisons(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        if (newValue != null && newValue.intValue() >= 0) {
            donnee.setNbMaisons(newValue.intValue());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }

    @FXML
    /**
     * Permet de mettre à jour la population
     * @param event un event
     */
    void commitPop(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        if (newValue != null && (newValue.floatValue() >= 0 || newValue.floatValue() == -1)) {
            donnee.setPopulation(newValue.floatValue());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }

    @FXML
    /**
     * Permet de mettre à jour le prix moyen au M2
     * @param event un event
     */
    void commitPrix(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        if (newValue != null && newValue.floatValue() >= 0) {
            donnee.setPrixM2Moyen(newValue.floatValue());

            //On actualise le prix Moyen
            donnee.setPrixMoyen(donnee.getPrixM2Moyen() * donnee.getSurfaceMoy());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }

    @FXML
    /**
     * Permet de mettre à jour la surface moyenne
     * @param event un event
     */
    void commitSurface(CellEditEvent<CommuneAnnee, Integer> event) {
        //On récupère la donnée et on change la valeur par la nouvelle
        CommuneAnnee donnee = (CommuneAnnee) (event.getRowValue());

        Number newValue = event.getNewValue();

        if (newValue != null && newValue.floatValue() >= 0) {
            donnee.setSurfaceMoy(newValue.floatValue());

            //On actualise le prix Moyen
            donnee.setPrixMoyen(donnee.getPrixM2Moyen() * donnee.getSurfaceMoy());

            //On change la valeur dans la BDD
            this.model.getCommuneAnneeDAO().update(donnee);
        }
    }
}