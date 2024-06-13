package com.project.controller;

import com.project.Main;
import com.project.model.Jeu;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

import static com.project.Game.*;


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
    }

    @FXML
    public void initialize() {
        buttonRejouer.setOnAction(e -> {

            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewGameContext.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
                modelJeu.getPlayer().setVie(3);
                createGrille(modelJeu);
                createPortes(modelJeu);
                createPortails(modelJeu);
                createKey(modelJeu);
                createLife(modelJeu);
                createGlue(modelJeu);
                createJack(modelJeu);
                createlunnette(modelJeu);
                createShield(modelJeu);

                modelJeu.getPlayer().resetPosition();
                ControllerGameContext controllerGameContext = fxmlLoader.getController();
                controllerGameContext.setModel(modelJeu);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Stage stage = (Stage) buttonRejouer.getScene().getWindow();
            stage.setScene(scene);
        });
        buttonMenu.setOnAction(e -> {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewMenu.fxml"));
            Scene scene = null;
            modelJeu.getPlayer().setVie(3);
            createGrille(modelJeu);
            createPortes(modelJeu);
            createPortails(modelJeu);
            createKey(modelJeu);
            createLife(modelJeu);
            createGlue(modelJeu);
            createJack(modelJeu);
            createlunnette(modelJeu);
            createShield(modelJeu);

            modelJeu.getPlayer().resetPosition();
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
    }
