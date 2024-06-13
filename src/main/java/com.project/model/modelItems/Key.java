package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public abstract class Key extends Item {
    public Key(String texture, Boolean isVisible) {
        super(texture, isVisible);
    }
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
