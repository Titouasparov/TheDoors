package com.project.controller;

import com.project.Main;
import com.project.model.Jeu;
import com.project.model.Player;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;


public class ControllerEnd {
    @FXML
    private Button buttonRejouer;
    @FXML
    private Button buttonMenu;
    @FXML
    private Label timer;
    @FXML
    private Label victory;
    @FXML
    private Label best1;
    @FXML
    private Label best2;
    @FXML
    private Label best3;
    private Jeu modelJeu;

    public void setModelJeu(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        init();

    }


    private void init() {
        if (modelJeu.getLevel() == 3 && modelJeu.getPlayer().getHealth() > 0){
            victory.setText("Victoire !");
        } else {
            victory.setText("Défaite !");
        }

        timer.setText("Temps : " +formatTime(modelJeu.getSecondsElapsed())  + " secondes");

        buttonRejouer.setOnAction(e -> {
            modelJeu.reset();
            modelJeu.generateMobs();
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewGameContext.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerGameContext controllerGameContext = fxmlLoader.getController();
                controllerGameContext.setModel(modelJeu);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Stage stage = (Stage) buttonRejouer.getScene().getWindow();
            stage.setScene(scene);
        });
        buttonMenu.setOnAction(e -> {
            modelJeu.reset();
            modelJeu.init();
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewMenu.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                ControllerMenu controllerMenu = fxmlLoader.getController();
                controllerMenu.setModel(modelJeu);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Stage stage = (Stage) buttonMenu.getScene().getWindow();
            stage.setScene(scene);
        });
    }
    @FXML
    public void initialize() {

    }

    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }
}
