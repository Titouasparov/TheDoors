package com.project.controller;

import com.project.model.*;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class ControllerMob {
    private Mob mob;
    private Timeline timeline;
    private Jeu modelJeu;

    public ControllerMob(Mob mob, Jeu modelJeu) {
        this.mob = mob;
        this.modelJeu = modelJeu;

        // Création de la Timeline avec un KeyFrame
        timeline = new Timeline(new KeyFrame(Duration.ZERO, e -> moveMob()),
                new KeyFrame(Duration.millis(500)));
        timeline.setCycleCount(Animation.INDEFINITE); // Pour une répétition indéfinie
        TimelineManager.addTimeline(timeline);
    }

    // Méthode pour démarrer le mouvement du mob
    public void startMovement() {
        timeline.playFromStart();
    }

    // Méthode pour arrêter le mouvement du mob
    public void stopMovement() {
        timeline.stop();
    }

    private void moveMob() {
        Entity.Direction direction = randomDirection();
        // Try to find a valid move up to maxAttempts times
        while (!isValidMove(mob.getX(), mob.getY(), direction) ) {
            direction = randomDirection();
        }
        // If a valid move was found within the allowed attempts
        if (isValidMove(mob.getX(), mob.getY(), direction)) {
            mob.move(direction);
            int newx = mob.getX();
            int newy = mob.getY();
            if (isPlayer(newx, newy)) {
                System.out.println("mob to player");
                System.out.println(mob.getX());
                System.out.println(mob.getY());
                System.out.println(modelJeu.getLevel());
                modelJeu.getPlayer().retirerVie();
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
