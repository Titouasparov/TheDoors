package com.project.model;

public abstract class Item {
    String texture;
    Boolean isVisible;

    public Item(String texture, Boolean isVisible) {
        this.texture = texture;
        this.isVisible = isVisible;
    }

    public abstract void trigger();
    public abstract void setIsVisible(Boolean isVisible);

    public String getTexture() {
        return texture;
    }
}
