package com.project.controller;

import com.project.model.*;

import java.util.Timer;
import java.util.TimerTask;

public class ControllerMob {
    private Mob mob;
    private Timer timer;
    private Jeu modelJeu;

    public ControllerMob(Mob mob, Jeu modelJeu) {
        this.mob = mob;
        this.timer = new Timer();
        this.modelJeu = modelJeu;
    }

    // Méthode pour démarrer le mouvement du mob
    public void startMovement() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                moveMob();
            }
        }, 0, (long) mob.getSpeed());
    }

    // Méthode pour arrêter le mouvement du mob
    public void stopMovement() {
        timer.cancel();
    }

    private void moveMob() {
        Entity.Direction direction = randomDirection();
        if (isValidMove(mob.getX(), mob.getY(), direction)) {
            mob.move(direction);
            int newx = mob.getX();
            int newy = mob.getY();
            switch (direction) {
                case UP -> newx--;
                case DOWN -> newx++;
                case LEFT -> newy--;
                case RIGHT -> newy++;
            }
            if (isPlayer(newx, newy)) {
                modelJeu.getPlayer().setHealth(modelJeu.getPlayer().getHealth()-1);
            }
        }
    }

    private Entity.Direction randomDirection() {
        int random = (int) (Math.random() * 4);
        return switch (random) {
            case 0 -> Entity.Direction.UP;
            case 1 -> Entity.Direction.DOWN;
            case 2 -> Entity.Direction.LEFT;
            case 3 -> Entity.Direction.RIGHT;
            default -> null;
        };
    }

    public Mob getMob() {
        return mob;
    }

    public Grille getGrille() {
        return modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
    }

    private boolean isValidMove(int x, int y, Entity.Direction direction) {
        if (x < 0 || x >= this.getGrille().getNbColonnes() || y < 0 || y >= this.getGrille().getNbLignes()) {
            return false;
        }
        Case currentCase = this.getGrille().getCase(y, x);

        return switch (direction) {
            case UP -> !currentCase.isWallN();
            case DOWN -> !currentCase.isWallS();
            case LEFT -> !currentCase.isWallW();
            case RIGHT -> !currentCase.isWallE();
        };
    }

    private boolean isPlayer(int x, int y) {
        return modelJeu.getPlayer().getX() == x && modelJeu.getPlayer().getY() == y;
    }
}
