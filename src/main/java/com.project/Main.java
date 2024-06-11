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

        /*Grille grille = new Grille(20,26);
        grille.buildGrille();
        ArrayList<Grille> grilles = new ArrayList<>();
        grilles.add(grille);
        grilles.add(grille);
        grilles.add(grille);
        Player player = new Player(grille.getGrille().get(0).get(0), 100, "");
        ArrayList<Mob> mobs = new ArrayList<>();
        Jeu jeu = new Jeu(grilles,player,mobs);

        ControllerJeu controllerJeu = new ControllerJeu(jeu);*/

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewFin.fxml"));
        //fxmlLoader.setController(controllerJeu);

        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
        stage.setTitle("TheDoors");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}