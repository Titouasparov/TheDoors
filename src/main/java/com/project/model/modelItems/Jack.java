package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Classe représentant un objet "Jack" dans le jeu, héritant de la classe Item.
 * Lorsqu'activé, cet objet affecte le joueur d'une manière spécifique pendant un certain temps avant de restaurer l'état initial.
 */
public class Jack extends Item {

    /**
     * Constructeur de la classe Jack.
     *
     * @param isVisible Indique si l'objet "Jack" est visible ou non.
     */
    public Jack(Boolean isVisible) {
        super("texture/Jack-Daniels-PNG-Isolated-Photo.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
    }

    /**
     * Méthode déclenchée lorsqu'on active l'objet "Jack" dans le jeu.
     * Retire l'objet "Jack" de la case sur la grille, affecte le joueur et rétablit l'état initial après 5 secondes.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        grille.getCase(getY(), getX()).removeItem(this);  // Retire l'objet "Jack" de la case sur la grille

        game.getPlayer().setJacked(true);  // Indique que le joueur est affecté par l'objet "Jack"

        // Création d'un ScheduledExecutorService pour exécuter une tâche après un délai
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        // Planification de la tâche de restauration de l'état initial après 5 secondes
        scheduler.schedule(() -> {
            game.getPlayer().setJacked(false);  // Rétablit l'état initial du joueur après le délai
        }, 5, TimeUnit.SECONDS);

        // Fermeture du scheduler après exécution de la tâche
        scheduler.shutdown();
    }

    /**
     * Méthode pour définir si l'objet "Jack" est visible ou non (pas implémentée ici).
     *
     * @param isVisible Indique si l'objet "Jack" est visible ou non.
     */
    @Override
    public void setIsVisible(Boolean isVisible) {
        // Cette méthode est abstraite dans Item, donc elle devrait être implémentée dans les sous-classes concrètes si nécessaire.
        // Dans cette classe Jack, elle n'est pas utilisée, donc elle ne fait rien.
    }

}
