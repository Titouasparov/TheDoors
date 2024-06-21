package com.project.controller;

import com.project.Main;
import com.project.audio.Media;
import com.project.model.Jeu;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * La classe ControllerEnd est responsable de gérer l'interface de fin de jeu, que ce soit une victoire ou une défaite.
 * Elle permet de rejouer ou de retourner au menu principal.
 */
public class ControllerEnd {

    @FXML
    private Button buttonRejouer; // Bouton pour rejouer
    @FXML
    private Button buttonMenu; // Bouton pour retourner au menu principal
    @FXML
    private Label timer; // Label pour afficher le temps écoulé
    @FXML
    private Label victory; // Label pour afficher "Victoire !" ou "Défaite !"
    @FXML
    private Label best1; // Label pour le meilleur temps 1 (non utilisé ici)
    @FXML
    private Label best2; // Label pour le meilleur temps 2 (non utilisé ici)
    @FXML
    private Label best3; // Label pour le meilleur temps 3 (non utilisé ici)

    private Jeu modelJeu; // Référence au modèle du jeu

    /**
     * Méthode pour définir le modèle du jeu et initialiser l'interface de fin de jeu.
     *
     * @param modelJeu Le modèle du jeu.
     */
    public void setModelJeu(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        init();
    }

    /**
     * Méthode privée pour initialiser l'interface en fonction du résultat du jeu.
     */
    private void init() {
        // Affiche "Victoire !" si le joueur a gagné, sinon "Défaite !"
        if (modelJeu.getLevel() == 3 && modelJeu.getPlayer().getHealth() > 0) {
            Media.stopMainTheme();
            Media.playVictory();
            victory.setText("Victoire !");
        } else {
            Media.stopMainTheme();
            Media.playGameOver();
            victory.setText("Défaite !");
        }

        // Affiche le temps écoulé
        timer.setText(formatTime(modelJeu.getSecondsElapsed()) + " secondes");

        // Action du bouton Rejouer
        buttonRejouer.setOnAction(e -> {
            Media.stopLoseTheme();
            Media.playClick();
            modelJeu.reset();
            modelJeu.init(modelJeu.getNbLines(), modelJeu.getNbColumns());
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

        // Action du bouton Menu
        buttonMenu.setOnAction(e -> {
            Media.stopLoseTheme();
            Media.playClick();
            modelJeu.reset();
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

    /**
     * Méthode d'initialisation appelée automatiquement après le chargement du fichier FXML.
     */
    @FXML
    public void initialize() {
        // Méthode d'initialisation vide
    }

    /**
     * Méthode privée pour formater le temps en minutes et secondes.
     *
     * @param seconds Le temps en secondes.
     * @return Le temps formaté en "mm:ss".
     */
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }
}
