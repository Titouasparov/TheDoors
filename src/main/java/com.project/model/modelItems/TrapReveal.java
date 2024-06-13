package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public class TrapReveal extends Item {
    public TrapReveal( Boolean isVisible) {
        super("texture/lunette.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
