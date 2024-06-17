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
import java.util.Objects;

public class ControllerSkinSelection {

    private Player player;
    private Jeu modelJeu;
    @FXML
    private Button ButtonLeft1;

    @FXML
    private Button ButtonRight1;

    @FXML
    Button ButtonLeft2;

    @FXML
    Button ButtonRight2;

    @FXML
    private Button ButtonMenu;

    @FXML
    private Button ButtonValider;

    @FXML
    private ImageView imageHat;

    @FXML
    private ImageView imageSkin;

    private int currentHatIndex = 0;
    private int currentSkinIndex = 0;

    private String[] hats = {
            "hatNoel.png",
            "hatDetective.png",
            "hatSam.png",
            "couronne.png"
    };

    private String[] skins = {
            "shrek.png",
            "toad.png",
            "ours.png",
            "titouan.png",
            "nassim.png",
            "Valentin.png"
    };

    public void setModelJeu(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        this.player = modelJeu.getPlayer();
    }

    @FXML
    public void initialize() {

        updateHat();
        updateSkin();

        ButtonLeft1.setOnAction(e -> {
            Media.playClick();
            if (currentHatIndex > 0) {
                currentHatIndex--;
                updateHat();
            }
            else {
                currentHatIndex = hats.length - 1;
                updateHat();
            }
        });

        ButtonRight1.setOnAction(e -> {
            Media.playClick();
            if (currentHatIndex < hats.length - 1) {
                currentHatIndex++;
                updateHat();
            }
            else {
                currentHatIndex = 0;
                updateHat();
            }
        });

        ButtonLeft2.setOnAction(e -> {
            Media.playClick();
            if (currentSkinIndex > 0) {
                currentSkinIndex--;
                updateSkin();
            }
            else {
                currentSkinIndex = skins.length - 1;
                updateSkin();
            }
        });

        ButtonRight2.setOnAction(e -> {
            Media.playClick();
            if (currentSkinIndex < skins.length - 1) {
                currentSkinIndex++;
                updateSkin();
            }
            else {
                currentSkinIndex = 0;
                updateSkin();
            }
        });

        ButtonValider.setOnAction(e -> {
            Media.playClick();
            String newSkin = skins[currentSkinIndex]; // Obtenez le nouveau skin à partir du tableau skins
            player.setSkinBody("texture/"+newSkin); // Modifie skin joueur via setter

            String newHat = hats[currentHatIndex]; // Obtenez le nouveau skin à partir du tableau skins
            player.setSkinHat("texture/"+newHat); // Modifie skin joueur via setter

        });

        ButtonMenu.setOnAction(e -> {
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
            Stage stage = (Stage) ButtonMenu.getScene().getWindow();
            stage.setScene(scene);
        });
    }

    private void updateHat() {
        String imagePath = "src\\main\\resources\\texture\\"+hats[currentHatIndex];
        Image image = new Image(new File(imagePath).toURI().toString()); //converti string en image et modifie image du skin

        imageHat.setImage(image);
    }

    private void updateSkin() {


        String imagePath = "src\\main\\resources\\texture\\"+skins[currentSkinIndex];
        Image image = new Image(new File(imagePath).toURI().toString()); //converti string en image et modifie image du skin

        imageSkin.setImage(image);
    }
}
