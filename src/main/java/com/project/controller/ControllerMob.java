package com.project.controller;

import com.project.audio.Media;
import com.project.model.*;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * Le contrôleur `ControllerMob` gère le mouvement et les interactions des Mobs dans le jeu.
 */
public class ControllerMob {
    private Mob mob;
    private Timeline timeline;
    private Jeu modelJeu;

    /**
     * Constructeur de la classe ControllerMob.
     *
     * @param mob      Le mob contrôlé par ce contrôleur.
     * @param modelJeu Le modèle de jeu associé.
     */
    public ControllerMob(Mob mob, Jeu modelJeu) {
        this.mob = mob;
        this.modelJeu = modelJeu;

        // Création d'une Timeline pour gérer le mouvement périodique du mob
        timeline = new Timeline(
                new KeyFrame(Duration.ZERO, e -> moveMob()), // Démarre dès le début
                new KeyFrame(Duration.millis(500)) // Toutes les 500 millisecondes
        );
        timeline.setCycleCount(Animation.INDEFINITE); // Répétition indéfinie
        TimelineManager.addTimeline(timeline); // Ajout à la gestion des timelines du jeu
    }

    /**
     * Méthode pour démarrer le mouvement du mob.
     */
    public void startMovement() {
        timeline.playFromStart();
    }

    /**
     * Méthode pour arrêter le mouvement du mob.
     */
    public void stopMovement() {
        timeline.stop();
    }

    /**
     * Méthode pour déplacer le mob dans une direction aléatoire valide.
     */
    private void moveMob() {
        Entity.Direction direction = randomDirection(); // Sélection d'une direction aléatoire
        int maxAttempts = 4; // Nombre maximal d'essais pour trouver un déplacement valide

        // Tentatives de trouver un déplacement valide jusqu'à maxAttempts fois
        while (maxAttempts > 0 && !isValidMove(mob.getX(), mob.getY(), direction)) {
            direction = randomDirection();
            maxAttempts--;
        }

        // Si un déplacement valide est trouvé
        if (isValidMove(mob.getX(), mob.getY(), direction)) {
            mob.move(direction); // Effectue le déplacement du mob
            int newx = mob.getX();
            int newy = mob.getY();

            // Vérifie s'il y a une collision avec le joueur
            if (isPlayer(newx, newy)) {
                if (!modelJeu.getPlayer().isInvincible()) {
                    Media.playHit(); // Joue le son de collision
                }
                modelJeu.getPlayer().retirerVie(); // Retire une vie au joueur
            }
        }
    }

    /**
     * Méthode pour sélectionner une direction aléatoire parmi les quatre directions possibles.
     *
     * @return La direction sélectionnée.
     */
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

    /**
     * Méthode pour obtenir le mob associé à ce contrôleur.
     *
     * @return Le mob associé.
     */
    public Mob getMob() {
        return mob;
    }

    /**
     * Méthode pour obtenir la grille actuelle à partir du modèle de jeu.
     *
     * @return La grille actuelle.
     */
    public Grille getGrille() {
        return modelJeu.getGrilles().get(modelJeu.getLevel() - 1); // Récupère la grille du niveau en cours
    }

    /**
     * Méthode pour vérifier si un déplacement dans une direction est valide pour le mob.
     *
     * @param x         La position en x du mob.
     * @param y         La position en y du mob.
     * @param direction La direction du déplacement.
     * @return true si le déplacement est valide, false sinon.
     */
    private boolean isValidMove(int x, int y, Entity.Direction direction) {
        // Vérifie les limites de la grille
        if (x < 0 || x >= this.getGrille().getNbColonnes() || y < 0 || y >= this.getGrille().getNbLignes()) {
            return false;
        }

        // Récupère la case actuelle du mob dans la grille
        Case currentCase = this.getGrille().getCase(y, x);

        // Vérifie s'il y a un mur dans la direction du déplacement
        return switch (direction) {
            case UP -> !currentCase.isWallN();
            case DOWN -> !currentCase.isWallS();
            case LEFT -> !currentCase.isWallW();
            case RIGHT -> !currentCase.isWallE();
        };
    }

    /**
     * Méthode pour vérifier si le joueur se trouve aux coordonnées spécifiées.
     *
     * @param x La position en x à vérifier.
     * @param y La position en y à vérifier.
     * @return true si le joueur se trouve aux coordonnées spécifiées, false sinon.
     */
    private boolean isPlayer(int x, int y) {
        return modelJeu.getPlayer().getX() == x && modelJeu.getPlayer().getY() == y;
    }
}
