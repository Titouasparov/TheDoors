package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

public abstract class Key extends Item {
    public Key(String texture, Boolean isVisible) {
        super(texture, isVisible);
    }
    @Override
    public void trigger(Jeu game) {
        System.out.println(this.getTexture());
        game.getPlayer().setHasKey(true);
        Grille grille = game.getGrilles().get(game.getLevel() - 1);
        grille.getCase(getY(),getX()).removeItem(this);
    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
