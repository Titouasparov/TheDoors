package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public class Life extends Item {
    public Life(Boolean isVisible) {
        super("texture/coeur_pixel.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
