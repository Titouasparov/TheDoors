package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public abstract class Door extends Item {
    public Door(String texture, Boolean isVisible) {
        super(texture, isVisible);
    };
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
