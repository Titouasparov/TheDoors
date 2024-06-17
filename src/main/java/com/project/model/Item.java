package com.project.model;

/**
 * La classe abstraite Item représente un objet dans le jeu avec une texture et une visibilité.
 * Chaque objet a une position (x, y) et peut déclencher une action spécifique dans le jeu.
 */
public abstract class Item {
    String texture;
    Boolean isVisible;
    private int x;
    private int y;

    /**
     * Constructeur pour initialiser un objet avec une texture et une visibilité spécifiées.
     *
     * @param texture la texture de l'objet
     * @param isVisible la visibilité de l'objet
     */
    public Item(String texture, Boolean isVisible) {
        this.texture = texture;
        this.isVisible = isVisible;
    }

    /**
     * Méthode abstraite qui doit être implémentée par les sous-classes pour définir
     * l'action spécifique déclenchée par l'objet dans le jeu.
     *
     * @param game le jeu dans lequel l'objet déclenche une action
     */
    public abstract void trigger(Jeu game);

    /**
     * Définit la visibilité de l'objet.
     *
     * @param isVisible la nouvelle visibilité de l'objet
     */
    public void setIsVisible(Boolean isVisible) {
        this.isVisible = isVisible;
    }

    /**
     * Obtient la texture de l'objet.
     *
     * @return la texture de l'objet
     */
    public String getTexture() {
        return texture;
    }

    /**
     * Obtient la coordonnée x de l'objet.
     *
     * @return la coordonnée x de l'objet
     */
    public int getX() {
        return x;
    }

    /**
     * Obtient la coordonnée y de l'objet.
     *
     * @return la coordonnée y de l'objet
     */
    public int getY() {
        return y;
    }

    /**
     * Définit la coordonnée x de l'objet.
     *
     * @param x la nouvelle coordonnée x de l'objet
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Définit la coordonnée y de l'objet.
     *
     * @param y la nouvelle coordonnée y de l'objet
     */
    public void setY(int y) {
        this.y = y;
    }
}
