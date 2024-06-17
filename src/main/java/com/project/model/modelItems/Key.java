package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

/**
 * Classe abstraite représentant une clé dans le jeu, héritant de la classe Item.
 * Cette classe définit le comportement commun à toutes les clés.
 */
public abstract class Key extends Item {

    /**
     * Constructeur de la classe Key.
     *
     * @param texture   Chemin vers la texture de la clé.
     * @param isVisible Indique si la clé est visible ou non.
     */
    public Key(String texture, Boolean isVisible) {
        super(texture, isVisible);  // Appel du constructeur de la classe mère (Item)
    }

    /**
     * Méthode déclenchée lorsqu'on active la clé dans le jeu.
     * Affiche la texture de la clé, attribue à joueur la possession de la clé et retire la clé de la case sur la grille.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        game.getPlayer().setHasKey(true);  // Indique que le joueur a maintenant la clé
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        grille.getCase(getY(), getX()).removeItem(this);  // Retire la clé de la case sur la grille
    }

    /**
     * Méthode pour définir si la clé est visible ou non (pas implémentée ici).
     *
     * @param isVisible Indique si la clé est visible ou non.
     */
    @Override
    public void setIsVisible(Boolean isVisible) {
        // Cette méthode est abstraite dans Item, donc elle devrait être implémentée dans les sous-classes concrètes si nécessaire.
        // Dans cette classe Key, elle n'est pas utilisée, donc elle ne fait rien.
    }
}
