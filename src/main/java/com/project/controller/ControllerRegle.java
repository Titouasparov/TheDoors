package com.project.controller;

import com.project.Main;
import com.project.audio.Media;
import com.project.model.Jeu;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerRegle {
    @FXML
    private Button buttonMenu;
    private Jeu modelJeu;
    public void setModel(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        init();

    }
    private void init() {
        buttonMenu.setOnAction(e -> {
            Media.playClick();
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
}
