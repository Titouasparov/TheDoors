package com.project.model.modelItems;

import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.Case;
import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

public class Portal extends Item {
    private Portal portal2;
    public Portal(int x, int y,Portal portal2,Boolean isVisible) {
        super("texture/portail_pixel.png", isVisible);
        this.portal2 = portal2;
    }

    public Portal(Boolean isVisible) {
        super("texture/portail_pixel.png", isVisible);
    }

    public Portal getPortal2() {
        return portal2;
    }


    public void setPortal2(Portal portal2) {
        this.portal2 = portal2;
    }
    @Override
    public void trigger(Jeu game) {
        Case caseP1 = game.getGrilles().get(game.getLevel() - 1).getCase(super.getX(), super.getY());
        Case caseP2 = game.getGrilles().get(game.getLevel() - 1).getCase(portal2.getX(), portal2.getY());
        Grille grille = game.getGrilles().get(game.getLevel() - 1);
        game.getPlayer().setX(portal2.getX());
        game.getPlayer().setY(portal2.getY());
        removePortal(grille);
        for (ItemListener itemListener : super.getItemListeners()) {
            itemListener.itemTriggered(new ItemEvent(this, caseP1.getItems()));
            itemListener.itemTriggered(new ItemEvent(this, caseP2.getItems()));
        }
    }


    private void removePortal(Grille grille) {
        grille.getCase(super.getX(), super.getY()).removeItem(this);
        grille.getCase(portal2.getX(), portal2.getY()).removeItem(portal2);
    }
}
