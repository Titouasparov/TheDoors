package com.project.model;

import java.util.Random;

/**
 * Classe représentant un Mob dans le jeu, héritant de la classe Entity.
 * Un Mob est un personnage non joueur qui a une position, une santé, une vitesse et peut infliger des dégâts.
 */
public class Mob extends Entity {

    private float speed;   // Vitesse du mob
    private int damage;    // Dégâts infligés par le mob

    /**
     * Constructeur pour initialiser un Mob avec une position, une santé, une apparence, une vitesse et des dégâts.
     *
     * @param x         Position en x du Mob
     * @param y         Position en y du Mob
     * @param health    Santé initiale du Mob
     * @param skinBody  Apparence (skin) du Mob
     * @param speed     Vitesse du Mob
     * @param damage    Dégâts infligés par le Mob
     */
    public Mob(int x, int y, int health, String skinBody, float speed, int damage) {
        super(x, y, health, skinBody);  // Appel du constructeur de la classe parente Entity
        this.speed = speed;
        this.damage = damage;
    }

    /**
     * Obtient la vitesse actuelle du Mob.
     *
     * @return La vitesse du Mob
     */
    public float getSpeed() {
        return speed;
    }

    /**
     * Définit une nouvelle position aléatoire pour le Mob dans une plage donnée.
     *
     * @param minx La limite minimale en x
     * @param maxx La limite maximale en x (exclusive)
     * @param miny La limite minimale en y
     * @param maxy La limite maximale en y (exclusive)
     */
    public void setRandomPosition(int minx, int maxx, int miny, int maxy) {
        Random random = new Random();
        int x = random.nextInt(maxx - minx) + minx;
        int y = random.nextInt(maxy - miny) + miny;
        super.setX(x);
        super.setY(y);
    }

    /**
     * Définit une nouvelle vitesse pour le Mob.
     *
     * @param speed La nouvelle vitesse à définir pour le Mob
     */
    public void setSpeed(float speed) {
        this.speed = speed;
    }

    /**
     * Calcule la distance de Manhattan entre le Mob et une autre entité.
     *
     * @param entity L'entité avec laquelle calculer la distance
     * @return La distance de Manhattan entre le Mob et l'entité spécifiée
     */
    public int distance(Entity entity) {
        return Math.abs(entity.getX() - getX()) + Math.abs(entity.getY() - getY());
    }
}
