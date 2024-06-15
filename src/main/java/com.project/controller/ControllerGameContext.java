package com.project.controller;

import com.project.Main;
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
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;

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
    private Timeline timeline;
    private int timeSeconds = 0;
    private ControllerGame controllerGame;

    @FXML
    public void initialize() {
        startTimer();
    }

    public void setModel (Jeu modelJeu){
        this.modelJeu = modelJeu;
        controllerGame = new ControllerGame(modelJeu);
        initializeView();
    }

    private void updateBoard() {
        board.getChildren().clear();
        ViewGame viewGame = new ViewGame(controllerGame);
        board.getChildren().add(viewGame);
    }

    private void initializeView() {

        board.getChildren().clear();
        //On crée la vue qui va contenir le labyrinthe, joueurs, mobs et items
        ControllerGame controllerGame = new ControllerGame(modelJeu);
        ViewGame viewGame = new ViewGame(controllerGame);
        controllerGame.setVuew(viewGame);
        board.getChildren().add(viewGame);

        //On affiche les vies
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
        }
        ;

        //Ajout des listeners
        //Ajout ecouteurs changement de vie
        modelJeu.getPlayer().addHealthListener(healthEvent -> {
            if (healthEvent.getOld_health() > healthEvent.getNew_health() && modelJeu.getPlayer().isInvincible() == false) {
                switch (healthEvent.getNew_health()) {
                    case 2 -> {retirerVie1();
                    }

                    case 1 -> retirerVie2();
                    case 0 -> {
                        retirerVie3();
                        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewFin.fxml"));
                        try {
                            TimelineManager.stopAllTimelines();
                            TimelineManager.removeTimelines();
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
                modelJeu.getPlayer().setInvincibilite(3,false);
            } else if (healthEvent.getOld_health() < healthEvent.getNew_health()) {
                switch (healthEvent.getNew_health()) {
                    case 1 -> afficherVie1();
                    case 2 -> afficherVie2();
                    case 3 -> afficherVie3();
                }
            }
        });

        //Ajout ecouteurs changement de niveau
        modelJeu.addLevelListener(levelEvent -> {
            int level = levelEvent.getNew_level();
            if (level == 1) {
                TimelineManager.stopAllTimelines();
                TimelineManager.removeTimelines();
                levelLabel.setText("Niveau 1");
                modelJeu.getPlayer().resetPosition();
                modelJeu.generateMobs();
            } else if (level == 2) {
                TimelineManager.stopAllTimelines();
                TimelineManager.removeTimelines();
                levelLabel.setText("Niveau 2");
                modelJeu.getPlayer().resetPosition();
                modelJeu.generateMobs();
                updateBoard();
            } else if (level == 3) {
                TimelineManager.stopAllTimelines();
                TimelineManager.removeTimelines();
                levelLabel.setText("Niveau 3");
                modelJeu.getPlayer().resetPosition();
                modelJeu.generateMobs();
                updateBoard();
            }
        });

        modelJeu.addVictoryListener(victoryEvent -> {
            if (victoryEvent.getVictory()) {
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewFin.fxml"));
                try {
                    TimelineManager.stopAllTimelines();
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
    }


    public void updateTimer() {
        modelJeu.updateTimer();
    }

    public String getTime() {
        return modelJeu.getTime();
    }

    public int getLevel() {
        return modelJeu.getLevel();
    }

    private void startTimer() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            timeSeconds++;
            timer.setText("Temps : "+formatTime(timeSeconds));
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

    }

    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }

    private void afficherVie1(){
        String imagePath = "src\\main\\resources\\texture\\coeur_pixel.png";
        Image image = new Image(new File(imagePath).toURI().toString());
        imageVie1.setImage(image);
    }
    private void afficherVie2(){
        String imagePath = "src\\main\\resources\\texture\\coeur_pixel.png";
        Image image = new Image(new File(imagePath).toURI().toString());
        imageVie2.setImage(image);
    }
    private void afficherVie3(){
        String imagePath = "src\\main\\resources\\texture\\coeur_pixel.png";
        Image image = new Image(new File(imagePath).toURI().toString());
        imageVie3.setImage(image);
    }

    private void retirerVie1(){
        imageVie3.setImage(null);
    }
    private void retirerVie2(){
        imageVie2.setImage(null);
    }
    private void retirerVie3(){
        imageVie1.setImage(null);
    }


}
