package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public class Shield extends Item {
    public Shield( Boolean isVisible) {
        super("texture/invincible.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
