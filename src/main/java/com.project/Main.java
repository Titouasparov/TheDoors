package com.project;

import com.project.controller.ControllerJeu;
import com.project.model.Grille;
import com.project.model.Jeu;
import com.project.model.Mob;
import com.project.model.Player;
import com.project.view.ViewBoard;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewMenu.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
        stage.setTitle("TheDoors");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}