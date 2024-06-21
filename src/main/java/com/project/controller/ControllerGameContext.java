package com.project.controller;

import com.project.Main;
import com.project.audio.Media;
import com.project.model.Jeu;
import com.project.model.TimelineManager;
import com.project.view.ViewGame;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;

/**
 * La classe ControllerGameContext gère le contexte du jeu, y compris l'interface utilisateur,
 * les événements du joueur et les mises à jour de l'état du jeu.
 */
public class ControllerGameContext {

    @FXML
    public ImageView imageVie3;
    @FXML
    public ImageView imageVie2;
    @FXML
    public ImageView imageVie1;

    private Jeu modelJeu;
    @FXML
    private AnchorPane board;
    @FXML
    Label timer;
    @FXML
    Label levelLabel;
    @FXML
    ImageView jackImage;
    @FXML
    ImageView lunetteImage;
    @FXML
    ImageView glueImage;
    @FXML
    ImageView bg;

    private Timeline timeline;
    private ControllerGame controllerGame;

    /**
     * Méthode appelée automatiquement après le chargement du fichier FXML.
     * Elle initialise le minuteur.
     */
    @FXML
    public void initialize() {
        startTimer();
        Media.playMainTheme();
    }

    /**
     * Définit le modèle de jeu et initialise la vue.
     *
     * @param modelJeu Le modèle de jeu.
     */
    public void setModel(Jeu modelJeu) {
        this.modelJeu = modelJeu;
        controllerGame = new ControllerGame(modelJeu);
        initializeView();
    }


    /**
     * Initialise la vue du jeu en ajoutant les composants nécessaires.
     */
    private void initializeView() {

        bg.fitHeightProperty().bind(timer.getScene().heightProperty());
        bg.fitWidthProperty().bind(timer.getScene().widthProperty());
        board.getChildren().clear();
        ViewGame viewGame = new ViewGame(controllerGame);
        board.getChildren().add(viewGame);

        // Afficher les vies du joueur
        int nbrVies = modelJeu.getPlayer().getHealth();
        switch (nbrVies) {
            case 1 -> afficherVie1();
            case 2 -> {
                afficherVie2();
                afficherVie1();
            }
            case 3 -> {
                afficherVie3();
                afficherVie2();
                afficherVie1();
            }
        };

        // Ajout des écouteurs pour les changements d'état du joueur
        modelJeu.getPlayer().addLunettesListener(lunettesEvent -> {
            if (lunettesEvent.isLunettes()) {
                Image image = new Image("file:src/main/resources/texture/lunette.png");
                lunetteImage.setImage(image);
            } else {
                lunetteImage.setImage(null);
            }
        });

        modelJeu.getPlayer().addGlueListener(glueEvent -> {
            if (glueEvent.isGlue()) {
                Media.playGlue();
                Image image = new Image("file:src/main/resources/texture/colle.png");
                glueImage.setImage(image);
            } else {
                glueImage.setImage(null);
            }
        });

        modelJeu.getPlayer().addJackListener(jackEvent -> {
            if (jackEvent.isJack()) {
                Media.playJack();
                Image image = new Image("file:src/main/resources/texture/Jack-Daniels-PNG-Isolated-Photo.png");
                jackImage.setImage(image);
            } else {
                jackImage.setImage(null);
            }
        });

        // Ajout des écouteurs pour les changements de vie du joueur
        modelJeu.getPlayer().addHealthListener(healthEvent -> {
            if (healthEvent.getOld_health() > healthEvent.getNew_health() && !modelJeu.getPlayer().isInvincible()) {
                switch (healthEvent.getNew_health()) {
                    case 2 -> retirerVie1();
                    case 1 -> retirerVie2();
                    case 0 -> {
                        retirerVie3();
                        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewFin.fxml"));
                        try {
                            TimelineManager.stopMovementTimeLines();
                            TimelineManager.removeTimelines();
                            timeline.stop();
                            Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
                            ControllerEnd controllerEnd = fxmlLoader.getController();
                            controllerEnd.setModelJeu(modelJeu);
                            Stage stage = (Stage) board.getScene().getWindow();
                            stage.setScene(scene);

                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
                modelJeu.getPlayer().setInvincibilite(3, false);
            } else if (healthEvent.getOld_health() < healthEvent.getNew_health()) {
                switch (healthEvent.getNew_health()) {
                    case 1 -> afficherVie1();
                    case 2 -> afficherVie2();
                    case 3 -> afficherVie3();
                }
            }
        });

        // Ajout des écouteurs pour les changements de niveau
        modelJeu.addLevelListener(levelEvent -> {
            int level = levelEvent.getNew_level();
            levelLabel.setText("Niveau " + level);
        });

        // Ajout des écouteurs pour la victoire du joueur
        modelJeu.addVictoryListener(victoryEvent -> {
            if (victoryEvent.getVictory()) {
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewFin.fxml"));
                try {
                    TimelineManager.stopMovementTimeLines();
                    TimelineManager.removeTimelines();
                    timeline.stop();
                    Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
                    ControllerEnd controllerEnd = fxmlLoader.getController();
                    controllerEnd.setModelJeu(modelJeu);
                    Stage stage = (Stage) board.getScene().getWindow();
                    stage.setScene(scene);

                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        board.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            if (code == KeyCode.ESCAPE) {
                TimelineManager.stopMovementTimeLines();
                TimelineManager.removeTimelines();
                timeline.stop();
                modelJeu.reset();
                controllerGame.getModelJeu().reset();
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewMenu.fxml"));
                Scene scene = null;
                try {
                    scene = new Scene(fxmlLoader.load(), 1000, 800);
                    ControllerMenu controllerMenu = fxmlLoader.getController();
                    controllerMenu.setModel(controllerGame.getModelJeu());
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                Stage stage = (Stage) board.getScene().getWindow();
                stage.setScene(scene); // Met en pause le jeu si la touche Echap est pressée);
            }
        });
    }


    /**
     * Retourne le niveau actuel du jeu.
     *
     * @return Le niveau actuel.
     */
    public int getLevel() {
        return modelJeu.getLevel();
    }

    /**
     * Démarre le minuteur pour mettre à jour le temps de jeu toutes les secondes.
     */
    private void startTimer() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            modelJeu.updateTimer();
            timer.setText("Temps : " + formatTime(modelJeu.getSecondsElapsed()));
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    /**
     * Formate le temps en secondes en format mm:ss.
     *
     * @param seconds Le temps en secondes.
     * @return Le temps formaté en mm:ss.
     */
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }

    /**
     * Affiche la première vie du joueur.
     */
    private void afficherVie1() {
        String imagePath = "src\\main\\resources\\texture\\coeur_pixel.png";
        Image image = new Image(new File(imagePath).toURI().toString());
        imageVie1.setImage(image);
    }

    /**
     * Affiche la deuxième vie du joueur.
     */
    private void afficherVie2() {
        String imagePath = "src\\main\\resources\\texture\\coeur_pixel.png";
        Image image = new Image(new File(imagePath).toURI().toString());
        imageVie2.setImage(image);
    }

    /**
     * Affiche la troisième vie du joueur.
     */
    private void afficherVie3() {
        String imagePath = "src\\main\\resources\\texture\\coeur_pixel.png";
        Image image = new Image(new File(imagePath).toURI().toString());
        imageVie3.setImage(image);
    }

    /**
     * Retire la première vie du joueur.
     */
    private void retirerVie1() {
        imageVie3.setImage(null);
    }

    /**
     * Retire la deuxième vie du joueur.
     */
    private void retirerVie2() {
        imageVie2.setImage(null);
    }

    /**
     * Retire la troisième vie du joueur.
     */
    private void retirerVie3() {
        imageVie1.setImage(null);
    }
}
