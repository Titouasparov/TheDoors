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

/**
 * Le contrôleur `ControllerRegle` gère les actions liées à la vue des règles du jeu.
 */
public class ControllerRegle {
    @FXML
    private Button buttonSuivant;
    private Jeu modelJeu; // Modèle de jeu associé à ce contrôleur

    /**
     * Méthode pour définir le modèle de jeu à utiliser par ce contrôleur.
     *
     * @param modelJeu Le modèle de jeu à associer.
     */
    public void setModel(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        init(); // Initialise les actions et les événements du contrôleur
    }

    /**
     * Méthode privée pour initialiser les actions et les événements du contrôleur.
     */
    private void init() {
        // Action lorsque le bouton menu est cliqué
        buttonSuivant.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewRegle2.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 1000, 800); // Charge la vue du menu principal
                ControllerRegle2 controllerRegle = fxmlLoader.getController(); // Récupère le contrôleur du menu principal
                controllerRegle.setModel(modelJeu); // Définit le modèle de jeu pour le contrôleur du menu principal
            } catch (IOException ex) {
                throw new RuntimeException(ex); // En cas d'erreur, lance une exception
            }
            Stage stage = (Stage) buttonSuivant.getScene().getWindow(); // Récupère la fenêtre actuelle
            stage.setScene(scene); // Change la scène de la fenêtre pour afficher le menu principal
        });
    }
}
