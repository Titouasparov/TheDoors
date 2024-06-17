package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Classe représentant un objet "lunette" dans le jeu, héritant de la classe Item.
 * Lorsqu'activé, cet objet affecte le joueur d'une manière spécifique pendant un certain temps avant de restaurer l'état initial.
 */
public class lunette extends Item {

    /**
     * Constructeur de la classe lunette.
     *
     * @param isVisible Indique si l'objet "lunette" est visible ou non.
     */
    public lunette(Boolean isVisible) {
        super("texture/lunette.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
    }

    /**
     * Méthode déclenchée lorsqu'on active l'objet "lunette" dans le jeu.
     * Retire l'objet "lunette" de la case sur la grille, affecte le joueur et rétablit l'état initial après 5 secondes.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        grille.getCase(getY(), getX()).removeItem(this);  // Retire l'objet "lunette" de la case sur la grille

        game.getPlayer().setIslunette(true);  // Indique que le joueur est affecté par l'objet "lunette"

        // Création d'un ScheduledExecutorService pour exécuter une tâche après un délai
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        // Planification de la tâche de restauration de l'état initial après 5 secondes
        scheduler.schedule(() -> {
            game.getPlayer().setIslunette(false);  // Rétablit l'état initial du joueur après le délai
        }, 5, TimeUnit.SECONDS);

        // Fermeture du scheduler après exécution de la tâche
        scheduler.shutdown();
    }

}
