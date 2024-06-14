package com.project.controller;

import com.project.model.*;
import com.project.view.ViewGame;
import javafx.scene.input.KeyCode;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ControllerGame {
    private Jeu modelJeu;
    private ViewGame viewGame;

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


    public Player getPlayer() {
        return modelJeu.getPlayer();
    }

    public Jeu getModelJeu() {
        return modelJeu;
    }

    public ArrayList<Mob> getMobs() {
        return modelJeu.getMobs();
    }


    public void move(KeyCode code) {
        int x = modelJeu.getPlayer().getX();
        int y = modelJeu.getPlayer().getY();
        Grille grille = modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
        Case casePlayer = grille.getCase(y, x);
        Random random = new Random();
        boolean cinquante = random.nextBoolean();
        if (getPlayer().getjacked()) {
            if (code == KeyCode.UP && !casePlayer.isWallS()) {
                modelJeu.getPlayer().move(Entity.Direction.DOWN);
                checkCollision(x, y, code);
            } else if (code == KeyCode.DOWN && !casePlayer.isWallN()) {
                modelJeu.getPlayer().move(Entity.Direction.UP);
                checkCollision(x, y, code);
            } else if (code == KeyCode.LEFT && !casePlayer.isWallE()) {
                modelJeu.getPlayer().move(Entity.Direction.RIGHT);
                checkCollision(x, y, code);
            } else if (code == KeyCode.RIGHT && !casePlayer.isWallW()) {
                modelJeu.getPlayer().move(Entity.Direction.LEFT);
                checkCollision(x, y, code);
            }
        } else if (getPlayer().isGlued() && cinquante ||getPlayer().isGlued() && cinquante && getPlayer().getjacked()) {
        }
        else{
            if (code == KeyCode.UP && !casePlayer.isWallN()) {
                modelJeu.getPlayer().move(Entity.Direction.UP);
                checkCollision(x, y, code);
            } else if (code == KeyCode.DOWN && !casePlayer.isWallS()) {
                modelJeu.getPlayer().move(Entity.Direction.DOWN);
                checkCollision(x, y, code);
            } else if (code == KeyCode.LEFT && !casePlayer.isWallW()) {
                modelJeu.getPlayer().move(Entity.Direction.LEFT);
                checkCollision(x, y, code);
            } else if (code == KeyCode.RIGHT && !casePlayer.isWallE()) {
                modelJeu.getPlayer().move(Entity.Direction.RIGHT);
                checkCollision(x, y, code);
            }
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

    private boolean isItem(int x, int y) {
        Case c = modelJeu.getGrilles().get(modelJeu.getLevel() - 1).getCase(y, x);
        return c.getItems().size() > 0;
    }

    private void checkCollision(int x, int y, KeyCode code) {
        int nextX = x;
        int nextY = y;

        switch (code) {
            case UP:
                nextY--;
                break;
            case DOWN:
                nextY++;
                break;
            case LEFT:
                nextX--;
                break;
            case RIGHT:
                nextX++;
                break;
        }

        if (isMob(nextX, nextY)) {
            modelJeu.getPlayer().retirerVie();
        }

        if (isItem(nextX, nextY)) {
            Grille grille = modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
            Case c = grille.getCase(nextY, nextX);

            // Utilisation d'une copie sécurisée des items à supprimer
            List<Item> itemsToTrigger = new ArrayList<>(c.getItems());

            // Parcourir et traiter les items
            for (Item item : itemsToTrigger) {
                item.trigger(modelJeu);
            }
        }
    }
    public void stopMobs() {
        viewGame.stopMobs();
    }

    public void setVuew(ViewGame viewGame) {
        this.viewGame = viewGame;
    }

    public Item getCurrentKey() {
        return modelJeu.getKey();
    }

    public double getXKey() {
        int caseSize = modelJeu.getGrilles().get(0).getCaseSize();
        return modelJeu.getGrilles().get(0).getNbColonnes()*caseSize+20;
    }

    public double getYKey() {
        return 10;
    }
}
