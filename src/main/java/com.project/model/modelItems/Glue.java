package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public class Glue extends Item {
    public Glue( Boolean isVisible) {
        super("texture/colle.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
