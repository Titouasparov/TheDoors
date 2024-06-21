package com.project.controller;

import com.project.Main;
import com.project.audio.Media;
import com.project.model.Jeu;
import com.project.model.Player;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

/**
 * Le contrôleur `ControllerSkinSelection` gère la sélection des skins du joueur.
 */
public class ControllerSkinSelection {

    private Player player; // Joueur associé à ce contrôleur
    private Jeu modelJeu; // Modèle de jeu associé à ce contrôleur

    @FXML
    private Button ButtonLeft1; // Bouton pour changer de chapeau vers la gauche
    @FXML
    private Button ButtonRight1; // Bouton pour changer de chapeau vers la droite
    @FXML
    private Button ButtonLeft2; // Bouton pour changer de skin vers la gauche
    @FXML
    private Button ButtonRight2; // Bouton pour changer de skin vers la droite
    @FXML
    private Button ButtonMenu; // Bouton pour retourner au menu principal
    @FXML
    private Button ButtonValider; // Bouton pour valider les choix de skin

    @FXML
    private ImageView imageHat; // ImageView pour afficher le chapeau sélectionné
    @FXML
    private ImageView imageSkin; // ImageView pour afficher le skin sélectionné
    @FXML
    private Button buttonAleatoire;

    private int currentHatIndex = 0; // Index du chapeau actuellement sélectionné
    private int currentSkinIndex = 0; // Index du skin actuellement sélectionné

    // Tableau des noms de fichiers de chapeaux disponibles
    private String[] hats = {
            "hatNoel.png",
            "hatDetective.png",
            "hatSam.png",
            "couronne.png"
    };

    // Tableau des noms de fichiers de skins disponibles
    private String[] skins = {
            "shrek.png",
            "toad.png",
            "ours.png",
            "ny.png",
            "morgan.png",
            "titouan.png",
            "nassim.png",
            "Valentin.png",
            "robin.png",
    };

    /**
     * Méthode pour définir le modèle de jeu à utiliser par ce contrôleur.
     *
     * @param modelJeu Le modèle de jeu à associer.
     */
    public void setModelJeu(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        this.player = modelJeu.getPlayer(); // Associe le joueur du modèle de jeu à ce contrôleur
        String currentSkin = "file:src/main/resources/" + player.getSkinBody();
        String currentHat = "file:src/main/resources/" + player.getSkinHat();
        this.imageSkin.setImage(new Image(currentSkin));
        this.imageHat.setImage(new Image(currentHat));
    }

    /**
     * Méthode appelée lors de l'initialisation de la vue.
     * Elle configure les actions des boutons et initialise l'affichage des skins.
     */
    @FXML
    public void initialize() {
        updateHat(); // Met à jour l'affichage du chapeau initial
        updateSkin(); // Met à jour l'affichage du skin initial

        // Configuration des actions des boutons
        configureButtonActions();
    }

    /**
     * Méthode pour configurer les actions des boutons.
     */
    private void configureButtonActions() {
        // Action lorsque le bouton gauche pour les chapeaux est cliqué
        ButtonLeft1.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            if (currentHatIndex > 0) {
                currentHatIndex--; // Décrémente l'index du chapeau sélectionné
                updateHat(); // Met à jour l'affichage du nouveau chapeau
            } else {
                currentHatIndex = hats.length - 1; // Passe au dernier chapeau si on est au premier
                updateHat(); // Met à jour l'affichage du nouveau chapeau
            }
        });

        // Action lorsque le bouton droit pour les chapeaux est cliqué
        ButtonRight1.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            if (currentHatIndex < hats.length - 1) {
                currentHatIndex++; // Incrémente l'index du chapeau sélectionné
                updateHat(); // Met à jour l'affichage du nouveau chapeau
            } else {
                currentHatIndex = 0; // Revient au premier chapeau si on est au dernier
                updateHat(); // Met à jour l'affichage du nouveau chapeau
            }
        });

        // Action lorsque le bouton gauche pour les skins est cliqué
        ButtonLeft2.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            if (currentSkinIndex > 0) {
                currentSkinIndex--; // Décrémente l'index du skin sélectionné
                updateSkin(); // Met à jour l'affichage du nouveau skin
            } else {
                currentSkinIndex = skins.length - 1; // Passe au dernier skin si on est au premier
                updateSkin(); // Met à jour l'affichage du nouveau skin
            }
        });

        // Action lorsque le bouton droit pour les skins est cliqué
        ButtonRight2.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            if (currentSkinIndex < skins.length - 1) {
                currentSkinIndex++; // Incrémente l'index du skin sélectionné
                updateSkin(); // Met à jour l'affichage du nouveau skin
            } else {
                currentSkinIndex = 0; // Revient au premier skin si on est au dernier
                updateSkin(); // Met à jour l'affichage du nouveau skin
            }
        });

        // Action lorsque le bouton Valider est cliqué
        ButtonValider.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            applySkinChanges(); // Applique les changements de skin
            goToMainMenu(); // Retourne au menu principal
        });

        // Action lorsque le bouton Menu est cliqué
        ButtonMenu.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            goToMainMenu(); // Retourne au menu principal
        });

        buttonAleatoire.setOnAction(e -> {
            Media.playClick(); // Joue un son de clic
            setRandomSkin();
            goToMainMenu(); // Retourne au menu principal
        });
    }

    /**
     * Méthode privée pour appliquer les changements de skin sélectionnés par le joueur.
     */
    private void applySkinChanges() {
        String newSkin = skins[currentSkinIndex]; // Obtient le nouveau skin à partir du tableau skins
        player.setSkinBody("texture/" + newSkin); // Modifie le skin du corps du joueur via le setter

        String newHat = hats[currentHatIndex]; // Obtient le nouveau chapeau à partir du tableau hats
        player.setSkinHat("texture/" + newHat); // Modifie le skin du chapeau du joueur via le setter
    }

    private void setRandomSkin(){
        int randomHat = (int) (Math.random() * hats.length);
        int randomSkin = (int) (Math.random() * skins.length);
        String newSkin = skins[randomSkin]; // Obtient le nouveau skin à partir du tableau skins
        player.setSkinBody("texture/" + newSkin); // Modifie le skin du corps du joueur via le setter

        String newHat = hats[randomHat]; // Obtient le nouveau chapeau à partir du tableau hats
        player.setSkinHat("texture/" + newHat); // Modifie le skin du chapeau du joueur via le setter
    }

    /**
     * Méthode privée pour retourner au menu principal.
     */
    private void goToMainMenu() {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewMenu.fxml"));
        Scene scene = null;
        try {
            scene = new Scene(fxmlLoader.load(), 1000, 800); // Charge la vue du menu principal
            ControllerMenu controllerMenu = fxmlLoader.getController(); // Récupère le contrôleur du menu principal
            controllerMenu.setModel(modelJeu); // Définit le modèle de jeu pour le contrôleur du menu principal
        } catch (IOException ex) {
            throw new RuntimeException(ex); // En cas d'erreur, lance une exception
        }
        Stage stage = (Stage) ButtonMenu.getScene().getWindow(); // Récupère la fenêtre actuelle
        stage.setScene(scene); // Change la scène de la fenêtre pour afficher le menu principal
    }

    /**
     * Méthode privée pour mettre à jour l'affichage du chapeau sélectionné.
     */
    private void updateHat() {
        String imagePath = "src\\main\\resources\\texture\\" + hats[currentHatIndex];
        Image image = new Image(new File(imagePath).toURI().toString()); // Convertit le chemin en image
        imageHat.setImage(image); // Met à jour l'image affichée pour le chapeau
    }

    /**
     * Méthode privée pour mettre à jour l'affichage du skin sélectionné.
     */
    private void updateSkin() {
        String imagePath = "src\\main\\resources\\texture\\" + skins[currentSkinIndex];
        Image image = new Image(new File(imagePath).toURI().toString()); // Convertit le chemin en image
        imageSkin.setImage(image); // Met à jour l'image affichée pour le skin
    }
}
