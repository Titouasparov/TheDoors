package com.project.controller;

import com.project.Game;
import com.project.Main;
import com.project.model.Jeu;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerMenu {
    @FXML
    Button buttonJouer;
    @FXML
    Button buttonSkin;
    private Jeu modelJeu;

    public void initialize() throws IOException {
        buttonJouer.setOnAction(e -> {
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
    }

    public void setModel(Jeu modelJeu) {
        this.modelJeu = modelJeu;
    }
}

