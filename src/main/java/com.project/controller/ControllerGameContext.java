package com.project.controller;

import com.project.Game;
import com.project.model.Jeu;
import com.project.view.ViewGame;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

public class ControllerGameContext {

    private Jeu modelJeu;
    @FXML
    private AnchorPane board;
    @FXML
    Label timer;
    private Timeline timeline;
    private int timeSeconds = 0;

    @FXML
    public void initialize() {
        startTimer();

    }
    
    private void initializeView() {
        ControllerGame controllerGame = new ControllerGame(modelJeu);
        ViewGame viewGame = new ViewGame(controllerGame);
        board.getChildren().add(viewGame);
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

    public void setModel (Jeu modelJeu){
        this.modelJeu = modelJeu;
        initializeView();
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

}
