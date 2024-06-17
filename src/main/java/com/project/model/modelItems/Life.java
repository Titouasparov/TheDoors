package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

/**
 * Classe représentant un objet "Life" (vie) dans le jeu, héritant de la classe Item.
 * Lorsqu'activé, cet objet ajoute une vie au joueur, sauf si la difficulté du jeu est réglée sur "HARD".
 */
public class Life extends Item {

    /**
     * Constructeur de la classe Life.
     *
     * @param isVisible Indique si l'objet "Life" est visible ou non.
     */
    public Life(Boolean isVisible) {
        super("texture/coeur_pixel.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
    }

    /**
     * Méthode déclenchée lorsqu'on active l'objet "Life" dans le jeu.
     * Retire l'objet "Life" de la case sur la grille et ajoute une vie au joueur si la difficulté n'est pas réglée sur "HARD".
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        grille.getCase(getY(), getX()).removeItem(this);  // Retire l'objet "Life" de la case sur la grille

        if (!(game.getDifficulty() == Jeu.Difficulty.HARD)) {  // Vérifie si la difficulté du jeu n'est pas "HARD"
            game.getPlayer().ajouterVie();  // Ajoute une vie au joueur
        }
    }
}
