package com.project.model;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;

import java.util.ArrayList;

/**
 * La classe abstraite Entity représente une entité dans le jeu.
 * Chaque entité a une position (x, y), des points de vie, et une apparence (skinBody).
 * Les entités peuvent se déplacer dans quatre directions (haut, bas, gauche, droite) et notifier les écouteurs de position lorsqu'elles changent de position.
 */
public abstract class Entity {
    int x;
    int y;
    int health;
    String skinBody;
    private ArrayList<PositionListener> positionListeners;

    /**
     * Constructeur pour initialiser une entité avec des coordonnées, des points de vie et une apparence spécifiques.
     *
     * @param x        la coordonnée x de l'entité
     * @param y        la coordonnée y de l'entité
     * @param health   les points de vie de l'entité
     * @param skinBody l'apparence de l'entité
     */
    public Entity(int x, int y, int health, String skinBody) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.skinBody = skinBody;
        this.positionListeners = new ArrayList<>();
    }

    /**
     * Enumération des directions possibles pour le déplacement d'une entité.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    /**
     * Déplace l'entité dans la direction spécifiée et notifie les écouteurs de position.
     *
     * @param direction la direction dans laquelle déplacer l'entité
     */
    public void move(Direction direction) {
        switch (direction) {
            case UP:
                setY(y - 1);  // Déplacer vers le haut
                break;
            case DOWN:
                setY(y + 1);  // Déplacer vers le bas
                break;
            case LEFT:
                setX(x - 1);  // Déplacer vers la gauche
                break;
            case RIGHT:
                setX(x + 1);  // Déplacer vers la droite
                break;
        }
    }

    /**
     * Obtient l'apparence de l'entité.
     *
     * @return l'apparence de l'entité
     */
    public String getSkinBody() {
        return skinBody;
    }

    /**
     * Obtient la coordonnée x de l'entité.
     *
     * @return la coordonnée x de l'entité
     */
    public int getX() {
        return x;
    }

    /**
     * Obtient la coordonnée y de l'entité.
     *
     * @return la coordonnée y de l'entité
     */
    public int getY() {
        return y;
    }

    /**
     * Définit la coordonnée x de l'entité et notifie les écouteurs de position.
     *
     * @param x la nouvelle coordonnée x de l'entité
     */
    public void setX(int x) {
        this.x = x;
        for (PositionListener listener : positionListeners) {
            listener.positionChanged(new PositionEvent(this, x, y));
        }
    }

    /**
     * Obtient les points de vie de l'entité.
     *
     * @return les points de vie de l'entité
     */
    public int getHealth() {
        return health;
    }

    /**
     * Définit la coordonnée y de l'entité et notifie les écouteurs de position.
     *
     * @param y la nouvelle coordonnée y de l'entité
     */
    public void setY(int y) {
        this.y = y;
        for (PositionListener listener : positionListeners) {
            listener.positionChanged(new PositionEvent(this, x, y));
        }
    }

    /**
     * Définit l'apparence de l'entité.
     *
     * @param skinBody la nouvelle apparence de l'entité
     */
    public void setSkinBody(String skinBody){
        this.skinBody = skinBody;
    }

    /**
     * Ajoute un écouteur de position à la liste des écouteurs de l'entité.
     *
     * @param listener l'écouteur de position à ajouter
     */
    public void setPositionListener(PositionListener listener) {
        this.positionListeners.add(listener);
    }

    /**
     * Retire tous les écouteurs de position de la liste des écouteurs de l'entité.
     */
    public void removePositionListeners(){
        this.positionListeners.clear();
    }
}
