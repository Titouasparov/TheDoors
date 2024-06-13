package com.project.model.modelItems;

import com.project.model.Item;
import com.project.model.Jeu;

public class Jack extends Item {
    public Jack( Boolean isVisible) {
        super("texture/Jack-Daniels-PNG-Isolated-Photo.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
