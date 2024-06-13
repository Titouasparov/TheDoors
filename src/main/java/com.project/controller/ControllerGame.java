package com.project.controller;
import com.project.model.*;
import com.project.model.modelItems.Key;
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

        if (code == KeyCode.UP && !casePlayer.isWallN()) {
            checkCollision(x, y, code);
            modelJeu.getPlayer().move(Entity.Direction.UP);
        } else if (code == KeyCode.DOWN && !casePlayer.isWallS()) {
            checkCollision(x, y, code);
            modelJeu.getPlayer().move(Entity.Direction.DOWN);
        } else if (code == KeyCode.LEFT && !casePlayer.isWallW()) {
            checkCollision(x, y, code);
            modelJeu.getPlayer().move(Entity.Direction.LEFT);
        } else if (code == KeyCode.RIGHT && !casePlayer.isWallE()) {
            checkCollision(x, y, code);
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

    private boolean isKey(int x, int y) {
        Case c = modelJeu.getGrilles().get(modelJeu.getLevel()-1).getCase(y, x);
        for (Item item : c.getItems()) {
            if (item instanceof Key) {
                return true;
            }
        }
        return false;
    }

    private void checkCollision(int x, int y, KeyCode code){
        int nextX = x;
        int nextY = y;

        switch (code) {
            case UP -> nextY--;
            case DOWN -> nextY++;
            case LEFT -> nextX--;
            case RIGHT -> nextX++;
        }

        if (isMob(nextX, nextY)) {
            modelJeu.getPlayer().retirerVie();
        }
        if (isKey(nextX, nextY)) {
            Case c = modelJeu.getGrilles().get(modelJeu.getLevel()-1).getCase(nextY, nextX);
            for (Item item : c.getItems()) {
                if (item instanceof Key) {
                    modelJeu.getPlayer().setHasKey(true);
                    c.getItems().remove(item);
                    break;
                }
            }
        }
    }
}
