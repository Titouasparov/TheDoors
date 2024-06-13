package com.project.model.modelItems;

import com.project.model.Jeu;

public class DoorRed extends Door {
    public DoorRed(Boolean isVisible) {
        super("texture/porte_rouge.png", isVisible);
    }

    ;
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
