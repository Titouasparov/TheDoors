package com.project.model;

import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.modelItems.Portal;

import java.util.ArrayList;

/**
 * La classe Case représente une case sur la grille de jeu.
 * Chaque case peut contenir des objets (items) et avoir des murs dans les quatre directions (nord, sud, est, ouest).
 */
public class Case {
    private ArrayList<Item> items;
    private boolean WallN;
    private boolean WallS;
    private boolean WallE;
    private boolean WallW;
    private int x;
    private int y;
    private ArrayList<ItemListener> itemListeners;

    /**
     * Constructeur par défaut qui initialise une case vide sans murs et sans objets.
     */
    public Case(){
        this.items = new ArrayList<Item>();
        this.WallN = false;
        this.WallS = false;
        this.WallE = false;
        this.WallW = false;
        int x = 0;
        int y = 0;
        this.itemListeners = new ArrayList<>();
    }

    /**
     * Ajoute un objet à la case et notifie les écouteurs d'objets.
     *
     * @param item l'objet à ajouter à la case
     */
    public void addItem(Item item){
        this.items.add(item);
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, this.items, items));
        }
    }

    /**
     * Retire une liste d'objets de la case et notifie les écouteurs d'objets.
     *
     * @param items les objets à retirer de la case
     */
    public void removeItems(ArrayList<Item> items){
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, this.items, items));
        }
        this.items.removeAll(items);
    }

    /**
     * Retire un objet de la case et notifie les écouteurs d'objets.
     *
     * @param item l'objet à retirer de la case
     */
    public void removeItem(Item item) {
        ArrayList<Item> oldItems = items;
        this.items.remove(item);
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, oldItems, items));
        }
    }

    /**
     * Définit la liste d'objets de la case et notifie les écouteurs d'objets.
     *
     * @param items la nouvelle liste d'objets de la case
     */
    public void setItems(ArrayList<Item> items) {
        this.items = items;
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, this.items, items));
        }
    }

    /**
     * Définit la présence d'un mur au nord de la case.
     *
     * @param wallN true si un mur est présent au nord, false sinon
     */
    public void setWallN(boolean wallN) {
        WallN = wallN;
    }

    /**
     * Définit la présence d'un mur au sud de la case.
     *
     * @param wallS true si un mur est présent au sud, false sinon
     */
    public void setWallS(boolean wallS) {
        WallS = wallS;
    }

    /**
     * Définit la présence d'un mur à l'est de la case.
     *
     * @param wallE true si un mur est présent à l'est, false sinon
     */
    public void setWallE(boolean wallE) {
        WallE = wallE;
    }

    /**
     * Définit la présence d'un mur à l'ouest de la case.
     *
     * @param wallW true si un mur est présent à l'ouest, false sinon
     */
    public void setWallW(boolean wallW) {
        WallW = wallW;
    }

    /**
     * Vérifie la présence d'un mur au nord de la case.
     *
     * @return true si un mur est présent au nord, false sinon
     */
    public boolean isWallN() {
        return WallN;
    }

    /**
     * Vérifie la présence d'un mur au sud de la case.
     *
     * @return true si un mur est présent au sud, false sinon
     */
    public boolean isWallS() {
        return WallS;
    }

    /**
     * Vérifie la présence d'un mur à l'est de la case.
     *
     * @return true si un mur est présent à l'est, false sinon
     */
    public boolean isWallE() {
        return WallE;
    }

    /**
     * Vérifie la présence d'un mur à l'ouest de la case.
     *
     * @return true si un mur est présent à l'ouest, false sinon
     */
    public boolean isWallW() {
        return WallW;
    }

    /**
     * Définit la coordonnée x de la case.
     *
     * @param x la coordonnée x de la case
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Définit la coordonnée y de la case.
     *
     * @param y la coordonnée y de la case
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Obtient la coordonnée x de la case.
     *
     * @return la coordonnée x de la case
     */
    public int getX() {
        return x;
    }

    /**
     * Obtient la coordonnée y de la case.
     *
     * @return la coordonnée y de la case
     */
    public int getY() {
        return y;
    }

    /**
     * Obtient la liste d'objets présents dans la case.
     *
     * @return la liste d'objets présents dans la case
     */
    public ArrayList<Item> getItems() {
        return items;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de la case.
     *
     * @return une chaîne de caractères représentant la case
     */
    @Override
    public String toString() {
        return "Case{" +
                ", WallN=" + WallN +
                ", WallS=" + WallS +
                ", WallE=" + WallE +
                ", WallW=" + WallW +
                '}';
    }

    /**
     * Ajoute un écouteur d'objets à la liste des écouteurs de la case.
     *
     * @param listener l'écouteur d'objets à ajouter
     */
    public void addIemsListener(ItemListener listener){
        this.itemListeners.add(listener);
    }

    /**
     * Retire un écouteur d'objets de la liste des écouteurs de la case.
     *
     * @param listener l'écouteur d'objets à retirer
     */
    public void removeItemsListener(ItemListener listener){
        this.itemListeners.remove(listener);
    }

    /**
     * Retire tous les écouteurs d'objets de la liste des écouteurs de la case.
     */
    public void removeItemListeners(){
        this.itemListeners.clear();
    }
}
