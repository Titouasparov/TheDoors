package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

public class Glue extends Item {
    public Glue( Boolean isVisible) {
        super("texture/colle.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);
        grille.getCase(getY(),getX()).removeItem(this);
    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
