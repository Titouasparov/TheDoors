package com.project.model;

import com.project.event.ItemListener;

import java.util.ArrayList;
import java.util.List;

public abstract class Item {
    String texture;
    Boolean isVisible;
    private int x;
    private int y;

    public Item(String texture, Boolean isVisible) {
        this.texture = texture;
        this.isVisible = isVisible;
    }

    public abstract void trigger(Jeu game);
    public void setIsVisible(Boolean isVisible){
        this.isVisible = isVisible;
    };

    public String getTexture() {
        return texture;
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
