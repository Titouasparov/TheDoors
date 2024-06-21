package com.project.controller;

import com.project.Main;
import com.project.audio.Media;
import com.project.model.Jeu;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * La classe ControllerMenu gère les interactions de l'utilisateur dans le menu principal du jeu.
 */
public class ControllerMenu {

    @FXML
    Button buttonJouer;
    @FXML
    Button buttonSkin;
    @FXML
    ToggleGroup diff;
    @FXML
    Button buttonRegle;
    @FXML
    ImageView bg;
    @FXML
    Slider slider;

    private Jeu modelJeu;

    /**
     * Méthode appelée automatiquement après le chargement du fichier FXML.
     * Elle initialise la lecture du thème principal du jeu.
     *
     * @throws IOException Si une erreur survient lors du chargement du thème principal.
     */
    public void initialize() throws IOException {
        Media.playMainTheme();
    }

    /**
     * Initialise les actions des boutons du menu.
     */
    private void init() {
        if (modelJeu.getDifficulty() == Jeu.Difficulty.EASY){
            diff.selectToggle(diff.getToggles().get(0));
        } else if (modelJeu.getDifficulty() == Jeu.Difficulty.MEDIUM){
            diff.selectToggle(diff.getToggles().get(1));
        } else {
            diff.selectToggle(diff.getToggles().get(2));
        }
        initSlider();
        initButtons();
    }

    private void applyDifficulty() {
        // Vérification de la difficulté sélectionnée
        if (diff.getSelectedToggle() != null) {
            RadioButton selectedRadioButton = (RadioButton) diff.getSelectedToggle();
            String diffString = selectedRadioButton.getText();

            // Affectation de la difficulté sélectionnée au modèle de jeu
            switch (diffString) {
                case "Facile" -> modelJeu.setDifficulty(Jeu.Difficulty.EASY);
                case "Moyen" -> modelJeu.setDifficulty(Jeu.Difficulty.MEDIUM);
                case "Difficile" -> modelJeu.setDifficulty(Jeu.Difficulty.HARD);
            }
        }
    }

    private void initButtons(){
        // Action du bouton "Jouer"
        buttonJouer.setOnAction(e -> {
            Media.playClick(); // Son de clic pour l'interaction utilisateur

            applyDifficulty();
            // Initialisation du modèle de jeu et génération des ennemis
            modelJeu.init((int) Math.round(slider.getValue()), (int) Math.round(slider.getValue())+6);
            modelJeu.generateMobs();

            // Chargement de la vue du jeu
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewGameContext.fxml"));
            Scene scene;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerGameContext controllerGameContext = fxmlLoader.getController();
                controllerGameContext.setModel(modelJeu); // Passage du modèle de jeu au contrôleur de vue du jeu
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

            // Changement de la scène actuelle pour afficher la vue du jeu
            Stage stage = (Stage) buttonJouer.getScene().getWindow();
            stage.setScene(scene);
        });

        // Action du bouton "Skin"
        buttonSkin.setOnAction(e -> {
            applyDifficulty();
            applySize();
            Media.playClick(); // Son de clic pour l'interaction utilisateur

            // Création du joueur s'il n'existe pas encore
            if (modelJeu.getPlayer() == null) {
                modelJeu.createPlayer();
            }

            // Chargement de la vue de sélection de skin
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewSkin.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerSkinSelection controllerSkinSelection = fxmlLoader.getController();
                controllerSkinSelection.setModelJeu(modelJeu); // Passage du modèle de jeu au contrôleur de sélection de skin
                Stage stage = (Stage) buttonJouer.getScene().getWindow();
                stage.setScene(scene);

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        // Action du bouton "Règle"
        buttonRegle.setOnAction(e -> {
            Media.playClick(); // Son de clic pour l'interaction utilisateur
            applyDifficulty();
            applySize();
            // Chargement de la vue des règles du jeu
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewRegle.fxml"));
            Scene scene;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerRegle controllerRegle = fxmlLoader.getController();
                controllerRegle.setModel(modelJeu); // Passage du modèle de jeu au contrôleur des règles
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

            // Changement de la scène actuelle pour afficher la vue des règles
            Stage stage = (Stage) buttonRegle.getScene().getWindow();
            stage.setScene(scene);
        });
        bg.fitHeightProperty().bind(buttonJouer.getScene().heightProperty());
        bg.fitWidthProperty().bind(buttonJouer.getScene().widthProperty());
    }

    /**
     * Initialise le modèle de jeu pour ce contrôleur.
     *
     * @param modelJeu Le modèle de jeu à initialiser.
     */
    public void setModel(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        init(); // Appel de la méthode d'initialisation des actions des boutons
    }

    private void initSlider() {
        slider.setMax(20);
        slider.setMin(10);

        // Définir l'incrément majeur à 2
        slider.setMajorTickUnit(2);
        slider.setMinorTickCount(1); // Vous pouvez ajuster cela pour les ticks mineurs si nécessaire
        slider.setSnapToTicks(true); // Assurer que le curseur s'aligne sur les ticks
        slider.setShowTickMarks(true); // Afficher les ticks
        slider.setShowTickLabels(true); // Afficher les labels des ticks

        // Si le modèle a une valeur de lignes définie, l'utiliser comme valeur initiale du slider
        if (modelJeu.getNbLines() != 0) {
            slider.setValue(modelJeu.getNbLines());
        }
    }

    private void applySize(){
        modelJeu.setNbLines((int) Math.round(slider.getValue()));
        modelJeu.setNbColumns((int) Math.round(slider.getValue())+6);
    }
}
