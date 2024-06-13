package com.project.controller;
import com.project.Game;
import com.project.model.*;
import javafx.scene.input.KeyCode;


import java.util.ArrayList;

public class ControllerGame {
    private Jeu modelJeu;

    public ControllerGame(Jeu modelJeu) {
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
    public int getPlayerX() {
        return modelJeu.getPlayer().getX();
    }
    public int getPlayerY() {
        return modelJeu.getPlayer().getY();
    }
    public Player getPlayer(){return modelJeu.getPlayer();}
    public Jeu getModelJeu() {
        return modelJeu;
    }
    public ArrayList<Mob> getMobs() {
        return modelJeu.getMobs();
    }

    public void move(KeyCode code) {
        int x = modelJeu.getPlayer().getX();
        int y = modelJeu.getPlayer().getY();
        Grille grille = modelJeu.getGrilles().get(modelJeu.getLevel()-1);


        Case casePlayer = grille.getCase(y, x);

        int nextX = x;
        int nextY = y;

        switch (code) {
            case UP -> nextY--;
            case DOWN -> nextY++;
            case LEFT -> nextX--;
            case RIGHT -> nextX++;
        }

        if (isMob(nextX, nextY)) {
            modelJeu.getPlayer().setHealth(modelJeu.getPlayer().getHealth()-1);
        }

        if (code == KeyCode.UP && !casePlayer.isWallN()) {
            modelJeu.getPlayer().move(Entity.Direction.UP);
        } else if (code == KeyCode.DOWN && !casePlayer.isWallS()) {
            modelJeu.getPlayer().move(Entity.Direction.DOWN);
        } else if (code == KeyCode.LEFT && !casePlayer.isWallW()) {
            modelJeu.getPlayer().move(Entity.Direction.LEFT);
        } else if (code == KeyCode.RIGHT && !casePlayer.isWallE()) {
            modelJeu.getPlayer().move(Entity.Direction.RIGHT);
        }
    }

    private boolean isMob(int x, int y) {
        for (Mob mob : modelJeu.getMobs()) {
            if (mob.getX() == x && mob.getY() == y) {
                return true;
            }
        }
        return false;
    }
}
