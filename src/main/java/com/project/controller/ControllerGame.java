package com.project.controller;

import com.project.audio.Media;
import com.project.model.*;
import com.project.model.modelItems.*;
import javafx.scene.input.KeyCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * La classe ControllerGame est responsable de gérer les interactions et mouvements du joueur
 * ainsi que les collisions avec les mobs et les items dans le jeu.
 */
public class ControllerGame {
    private final Jeu modelJeu;

    /**
     * Constructeur de la classe ControllerGame.
     *
     * @param modelJeu Le modèle de jeu.
     */
    public ControllerGame(Jeu modelJeu) {
        this.modelJeu = modelJeu;
    }

    /**
     * Retourne les grilles du jeu.
     *
     * @return Une liste des grilles.
     */
    public ArrayList<Grille> getGrilles() {
        return modelJeu.getGrilles();
    }

    /**
     * Retourne le niveau actuel du jeu.
     *
     * @return Le niveau actuel.
     */
    public int getLevel() {
        return modelJeu.getLevel();
    }

    /**
     * Retourne le skin du joueur.
     *
     * @return Le skin du joueur.
     */
    public String getPlayerSkin() {
        return modelJeu.getPlayer().getSkinBody();
    }

    /**
     * Retourne le joueur.
     *
     * @return Le joueur.
     */
    public Player getPlayer() {
        return modelJeu.getPlayer();
    }

    /**
     * Retourne le modèle de jeu.
     *
     * @return Le modèle de jeu.
     */
    public Jeu getModelJeu() {
        return modelJeu;
    }

    /**
     * Retourne les mobs du jeu.
     *
     * @return Une liste des mobs.
     */
    public ArrayList<Mob> getMobs() {
        return modelJeu.getMobs();
    }

    /**
     * Gère le mouvement du joueur en fonction de la touche pressée.
     *
     * @param code La touche pressée.
     */
    public void move(KeyCode code) {
        int x = modelJeu.getPlayer().getX();
        int y = modelJeu.getPlayer().getY();

        Grille grille = modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
        Case casePlayer = grille.getCase(y, x);
        Random random = new Random();
        boolean cinquante = random.nextBoolean();

        if (getPlayer().getjacked()) {
            if ((code == KeyCode.UP || code == KeyCode.Z) && !casePlayer.isWallS()) {
                modelJeu.getPlayer().move(Entity.Direction.DOWN);
                checkCollision(x, y, KeyCode.DOWN);
            } else if ((code == KeyCode.DOWN ||code == KeyCode.S) && !casePlayer.isWallN()) {
                modelJeu.getPlayer().move(Entity.Direction.UP);
                checkCollision(x, y, KeyCode.UP);
            } else if ((code == KeyCode.LEFT || code == KeyCode.Q )&& !casePlayer.isWallE()) {
                modelJeu.getPlayer().move(Entity.Direction.RIGHT);
                checkCollision(x, y, KeyCode.RIGHT);
            } else if ((code == KeyCode.RIGHT || code == KeyCode.D)&& !casePlayer.isWallW()) {
                modelJeu.getPlayer().move(Entity.Direction.LEFT);
                checkCollision(x, y, KeyCode.LEFT);
            }
        } else if (getPlayer().isGlued() && cinquante || getPlayer().isGlued() && cinquante && getPlayer().getjacked()) {
            // Si le joueur est collé, ne rien faire.
        } else {
            if ((code == KeyCode.UP || code == KeyCode.Z) && !casePlayer.isWallN()) {
                modelJeu.getPlayer().move(Entity.Direction.UP);
                checkCollision(x, y, KeyCode.UP);
            } else if ((code == KeyCode.DOWN || code == KeyCode.S) && !casePlayer.isWallS()) {
                modelJeu.getPlayer().move(Entity.Direction.DOWN);
                checkCollision(x, y, KeyCode.DOWN);
            } else if ((code == KeyCode.LEFT || code == KeyCode.Q)&& !casePlayer.isWallW()) {
                modelJeu.getPlayer().move(Entity.Direction.LEFT);
                checkCollision(x, y, KeyCode.LEFT);
            } else if ((code == KeyCode.RIGHT || code == KeyCode.D)&& !casePlayer.isWallE()) {
                modelJeu.getPlayer().move(Entity.Direction.RIGHT);
                checkCollision(x, y, KeyCode.RIGHT);
            }
        }
    }

    /**
     * Vérifie si une case contient un mob.
     *
     * @param x La position x de la case.
     * @param y La position y de la case.
     * @return true si un mob est présent, sinon false.
     */
    private boolean isMob(int x, int y) {
        for (Mob mob : modelJeu.getMobs()) {
            if (mob.getX() == x && mob.getY() == y) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si une case contient un item.
     *
     * @param x La position x de la case.
     * @param y La position y de la case.
     * @return true si un item est présent, sinon false.
     */
    private boolean isItem(int x, int y) {
        Case c = modelJeu.getGrilles().get(modelJeu.getLevel() - 1).getCase(y, x);
        return !c.getItems().isEmpty();
    }

    /**
     * Vérifie et gère les collisions après le mouvement du joueur.
     *
     * @param x    La position x initiale du joueur.
     * @param y    La position y initiale du joueur.
     * @param code La direction du mouvement.
     */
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
            if (!modelJeu.getPlayer().isInvincible()) {
                Media.playHit();
            }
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

    /**
     * Retourne la clé courante.
     *
     * @return L'item clé.
     */
    public Item getCurrentKey() {
        return modelJeu.getKey();
    }

    /**
     * Retourne la position x de l'affichage de la clé.
     *
     * @return La position x.
     */
    public double getXKey() {
        int caseSize = modelJeu.getGrilles().getFirst().getCaseSize();
        return modelJeu.getGrilles().getFirst().getNbColonnes() * caseSize + 20;
    }

    /**
     * Retourne la position y de l'affichage de la clé.
     *
     * @return La position y.
     */
    public double getYKey() {
        return 10;
    }

    /**
     * Mappe une position x en coordonnées de case.
     *
     * @param x La position x.
     * @return La coordonnée x de la case.
     */
    public int mapXtoCaseX(double x) {
        return (int) x / modelJeu.getGrilles().getFirst().getCaseSize();
    }

    /**
     * Mappe une position y en coordonnées de case.
     *
     * @param y La position y.
     * @return La coordonnée y de la case.
     */
    public int mapYtoCaseY(double y) {
        return (int) y / modelJeu.getGrilles().getFirst().getCaseSize();
    }

    /**
     * Ouvre les portes autour d'une certaine position si la clé correspondante est présente.
     *
     * @param x La position x de la clé drop.
     * @param y La position y de la clé drop.
     */
    public void openDoor(int x, int y) {
        Grille grille = modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
        Key key = (Key) modelJeu.getKey();

        // Vérifier les cases dans un carré de 3x3 autour de (x, y)
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int newX = x + j;
                int newY = y + i;

                // Vérifier les limites de la grille
                if (newX >= 0 && newX < grille.getNbColonnes() && newY >= 0 && newY < grille.getNbLignes()) {
                    Case c = grille.getCase(newY, newX);
                    ArrayList<Item> items = c.getItems();

                    for (Item item : items) {
                        if (item instanceof Door door && isRightDoor((Door) item, key)) {
                            Media.playDoor();
                            door.setIsOpen(true);
                        }
                        else if (item instanceof Door door && !isRightDoor((Door) item, key)) {
                            Media.playDoorRefused();
                        }
                    }
                }
            }
        }
    }

    /**
     * Vérifie si la porte et la clé sont de la même couleur.
     *
     * @param door La porte.
     * @param key  La clé.
     * @return true si la clé correspond à la porte, sinon false.
     */
    private boolean isRightDoor(Door door, Key key) {
        return (key instanceof KeyBlue && door instanceof DoorBlue) ||
                (key instanceof KeyRed && door instanceof DoorRed) ||
                (key instanceof KeyPurple && door instanceof DoorPurple);
    }

    /**
     * Retourne la liste des portes pour le niveau actuel.
     *
     * @return Une liste des portes.
     */
    public ArrayList<Door> getDoors() {
        return modelJeu.getDoors(getLevel() - 1);
    }
}
