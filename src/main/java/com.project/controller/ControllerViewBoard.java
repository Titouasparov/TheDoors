package com.project.controller;
import com.project.model.Grille;
import com.project.model.Jeu;
import javafx.scene.input.KeyCode;


import java.util.ArrayList;

public class ControllerViewBoard {
    private Jeu modelJeu;

    public ControllerViewBoard(Jeu modelJeu) {
        this.modelJeu = modelJeu;
    }

    public ArrayList<Grille> getGrilles() {
        return modelJeu.getGrilles();
    }

    public int getLevel() {
        return modelJeu.getLevel();
    }
    public String getPlayerSkin() {
        return modelJeu.getPlayer().getSkinBody();
    }
    public void move(KeyCode code) {
        if (code == KeyCode.UP) {
            modelJeu.getPlayer().move(Direction.UP);
        } else if (code == KeyCode.DOWN) {
            modelJeu.getPlayer().move(Direction.DOWN);
        } else if (code == KeyCode.LEFT) {
            modelJeu.getPlayer().move(Direction.LEFT);
        } else if (code == KeyCode.RIGHT) {
            modelJeu.getPlayer().move(Direction.RIGHT);
        }
    }
}
