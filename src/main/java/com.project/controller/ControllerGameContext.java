package com.project.controller;

import com.project.Game;
import com.project.model.Jeu;
import com.project.view.ViewGame;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class ControllerGameContext {

    private Jeu modelJeu;
    @FXML
    private AnchorPane board;

    @FXML
    public void initialize() {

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

}
