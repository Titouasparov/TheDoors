package com.project.controller;

import com.project.Main;
import com.project.audio.Media;
import com.project.model.Jeu;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class ControllerMenu {
    @FXML
    Button buttonJouer;
    @FXML
    Button buttonSkin;
    @FXML
    ToggleGroup diff;
    @FXML
    Button buttonRegle;

    private Jeu modelJeu;

    public void initialize() throws IOException {
        Media.playMainTheme();
    }

    private void init(){
        buttonJouer.setOnAction(e -> {
            Media.playClick();
            if (diff.getSelectedToggle() != null) {
                RadioButton selectedRadioButton = (RadioButton) diff.getSelectedToggle();
                String diffString = selectedRadioButton.getText();
                switch (diffString) {
                    case "Facile" -> modelJeu.setDifficulty(Jeu.Difficulty.EASY);
                    case "Moyen" -> modelJeu.setDifficulty(Jeu.Difficulty.MEDIUM);
                    case "Difficile" -> modelJeu.setDifficulty(Jeu.Difficulty.HARD);
                }
            }
            modelJeu.init();
            modelJeu.generateMobs();
            //modelJeu.generateBoss();
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewGameContext.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerGameContext controllerGameContext = fxmlLoader.getController();
                controllerGameContext.setModel(modelJeu);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Stage stage = (Stage) buttonJouer.getScene().getWindow();
            stage.setScene(scene);
        });
        buttonSkin.setOnAction(e -> {
            Media.playClick();
            if(modelJeu.getPlayer() == null){
                modelJeu.createPlayer();
            }
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewSkin.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerSkinSelection controllerSkinSelection = fxmlLoader.getController();
                controllerSkinSelection.setModelJeu(modelJeu);
                Stage stage = (Stage) buttonJouer.getScene().getWindow();
                stage.setScene(scene);

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        buttonRegle.setOnAction(e -> {
            Media.playClick();
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewRegle.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerRegle controllerRegle = fxmlLoader.getController();
                controllerRegle.setModel(modelJeu);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Stage stage = (Stage) buttonRegle.getScene().getWindow();
            stage.setScene(scene);
        });
    }

    public void setModel(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        init();
    }
}

