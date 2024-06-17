package com.project.model.modelItems;

import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.Case;
import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.ArrayList;

/**
 * Classe représentant un objet "Portal" (portail) dans le jeu, héritant de la classe Item.
 * Un portail permet au joueur de se déplacer instantanément vers un autre portail associé dans le jeu.
 */
public class Portal extends Item {
    private Portal portal2;  // Référence vers le deuxième portail associé

    /**
     * Constructeur de la classe Portal avec position spécifiée.
     *
     * @param x         Position X du portail sur la grille.
     * @param y         Position Y du portail sur la grille.
     * @param portal2   Référence vers le deuxième portail associé.
     * @param isVisible Indique si le portail est visible ou non.
     */
    public Portal(int x, int y, Portal portal2, Boolean isVisible) {
        super("texture/portail_pixel.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
        this.portal2 = portal2;
    }

    /**
     * Constructeur de la classe Portal sans position spécifiée.
     *
     * @param isVisible Indique si le portail est visible ou non.
     */
    public Portal(Boolean isVisible) {
        super("texture/portail_pixel.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
    }

    /**
     * Méthode pour obtenir le deuxième portail associé.
     *
     * @return Le deuxième portail associé.
     */
    public Portal getPortal2() {
        return portal2;
    }

    /**
     * Méthode pour définir le deuxième portail associé.
     *
     * @param portal2 Le deuxième portail à associer.
     */
    public void setPortal2(Portal portal2) {
        this.portal2 = portal2;
    }

    /**
     * Méthode déclenchée lorsqu'on active l'objet "Portal" dans le jeu.
     * Déplace le joueur vers les coordonnées du deuxième portail associé.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        game.getPlayer().setX(portal2.getX());  // Déplace le joueur vers la position X du deuxième portail
        game.getPlayer().setY(portal2.getY());  // Déplace le joueur vers la position Y du deuxième portail
    }
}
