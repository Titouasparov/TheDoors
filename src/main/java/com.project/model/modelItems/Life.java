package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

public class Life extends Item {
    public Life(Boolean isVisible) {
        super("texture/coeur_pixel.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);
        grille.getCase(getY(), getX()).removeItem(this);
        if(!(game.getDifficulty() == Jeu.Difficulty.HARD) ){
            game.getPlayer().ajouterVie();
        }
    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
