package com.project.model;

import com.project.event.ItemListener;

import java.util.ArrayList;
import java.util.List;

public abstract class Item {
    String texture;
    Boolean isVisible;
    private List<ItemListener> itemListeners;
    private int x;
    private int y;

    public Item(String texture, Boolean isVisible) {
        this.texture = texture;
        this.isVisible = isVisible;
        this.itemListeners = new ArrayList<>();
    }

    public abstract void trigger(Jeu game);
    public void setIsVisible(Boolean isVisible){
        this.isVisible = isVisible;
    };

    public String getTexture() {
        return texture;
    }

    public void addListener(ItemListener listener) {
        itemListeners.add(listener);
    }

    public void removeListener(ItemListener listener) {
        itemListeners.remove(listener);
    }

    // New protected method to access itemListeners
    protected List<ItemListener> getItemListeners() {
        return itemListeners;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
