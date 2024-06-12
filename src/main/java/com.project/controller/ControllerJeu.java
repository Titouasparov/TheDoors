package com.project.controller;

import com.project.model.Grille;
import com.project.model.Jeu;
import com.project.model.Mob;
import com.project.model.Player;
import com.project.view.ViewBoard;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Timer;

public class ControllerJeu {

    private Jeu modelJeu;
    @FXML
    private AnchorPane board;

    @FXML
    public void initialize() {
        initializeGame();
        initializeView();

    }
    public void setPlayer(Player player) {
        modelJeu.setPlayer(player);
    }
    private void initializeGame() {
        Grille niv1 = new Grille(20, 26,35);
        Grille niv2 = new Grille(20, 26,35);
        Grille niv3 = new Grille(20, 26,35);
        ArrayList<Grille> grilles = new ArrayList<>();
        grilles.add(niv1);
        grilles.add(niv2);
        grilles.add(niv3);

        Player player = new Player(0,0, 100, "texture/ours.png");
        ArrayList<Mob> mobs = new ArrayList<>();
        Mob mob1 = new Mob(15, 15, 100, "texture/mob1.png",500,1);
        mobs.add(mob1);
        modelJeu = new Jeu(grilles, player, mobs);
    }


    private void initializeView() {
        ControllerViewBoard controllerViewBoard = new ControllerViewBoard(modelJeu);
        ViewBoard viewBoard = new ViewBoard(controllerViewBoard);
        board.getChildren().add(viewBoard);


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

}
