package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public abstract class Door extends Item {
    private Boolean isOpen = false;
    public Door(String texture, Boolean isVisible) {
        super(texture, isVisible);
    };
    @Override
    public void trigger(Jeu game) {
        if (game.getPlayer().isHasKey()) {
            isOpen = true;
        }
    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
