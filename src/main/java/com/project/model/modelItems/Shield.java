package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

/**
 * Classe représentant un objet "Shield" (bouclier) dans le jeu, héritant de la classe Item.
 * Lorsqu'activé, cet objet confère temporairement à joueur une invincibilité pendant un certain temps.
 */
public class Shield extends Item {

    /**
     * Constructeur de la classe Shield.
     *
     * @param isVisible Indique si le bouclier est visible ou non.
     */
    public Shield(Boolean isVisible) {
        super("texture/invincible.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
    }

    /**
     * Méthode déclenchée lorsqu'on active l'objet "Shield" dans le jeu.
     * Retire l'objet "Shield" de la case sur la grille et confère temporairement à joueur une invincibilité.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        grille.getCase(getY(), getX()).removeItem(this);  // Retire l'objet "Shield" de la case sur la grille

        game.getPlayer().setInvincibilite(5, true);  // Confère une invincibilité au joueur pendant 5 secondes
    }

}
