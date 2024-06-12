package com.project.controller;

import com.project.Main;
import com.project.model.Entity;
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




    public void initialize() throws IOException {
        buttonJouer.setOnAction(e -> {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewJeu.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Stage stage = (Stage) buttonJouer.getScene().getWindow();
            stage.setScene(scene);
        });
        buttonSkin.setOnAction(e -> {
            System.out.println("Skin");
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewSkin.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
                Stage stage = (Stage) buttonJouer.getScene().getWindow();
                stage.setScene(scene);

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }
}
