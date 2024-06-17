package com.project.model;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/**
 * La classe Boss représente une entité de boss dans le jeu.
 * Elle étend la classe Mob, héritant des propriétés telles que la position, la santé, la vitesse et les dégâts.
 */
public class Boss extends Mob {

    /**
     * Construit un nouveau Boss avec les propriétés spécifiées.
     *
     * @param x        la coordonnée x de la position initiale du boss
     * @param y        la coordonnée y de la position initiale du boss
     * @param health   la santé initiale du boss
     * @param skinBody le chemin vers l'image de texture pour le boss
     * @param speed    la vitesse du boss
     * @param damage   les dégâts infligés par le boss
     */
    public Boss(int x, int y, int health, String skinBody, float speed, int damage) {
        super(x, y, health, skinBody, speed, damage);
    }

    /**
     * Calcule la distance entre ce boss et une autre entité.
     *
     * @param entity l'autre entité dont on veut calculer la distance par rapport au boss
     * @return la distance entre ce boss et l'autre entité
     */
    public int distance(Entity entity) {
        return Math.abs(entity.getX() - getX()) + Math.abs(entity.getY() - getY());
    }
}
