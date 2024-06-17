package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Classe représentant un objet de colle dans le jeu, héritant de la classe Item.
 * Lorsqu'activé, cet objet colle le joueur pendant un certain temps avant de le libérer automatiquement.
 */
public class Glue extends Item {

    /**
     * Constructeur de la classe Glue.
     *
     * @param isVisible Indique si l'objet de colle est visible ou non.
     */
    public Glue(Boolean isVisible) {
        super("texture/colle.png", isVisible);  // Appelle le constructeur de la classe parente Item avec la texture spécifique et la visibilité donnée
    }

    /**
     * Méthode déclenchée lorsqu'on active l'objet de colle dans le jeu.
     * Retire l'objet de colle de la case sur la grille, colle le joueur et le libère après 5 secondes.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);  // Récupère la grille correspondant au niveau actuel du jeu
        grille.getCase(getY(), getX()).removeItem(this);  // Retire l'objet de colle de la case sur la grille

        game.getPlayer().setGlued(true);  // Indique que le joueur est collé par la colle

        // Création d'un ScheduledExecutorService pour exécuter une tâche après un délai
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        // Planification de la tâche de décollage après 5 secondes
        scheduler.schedule(() -> {
            game.getPlayer().setGlued(false);  // Définit que le joueur n'est plus collé après le délai
        }, 5, TimeUnit.SECONDS);

        // Fermeture du scheduler après exécution de la tâche
        scheduler.shutdown();
    }

    /**
     * Méthode pour définir si l'objet de colle est visible ou non (pas implémentée ici).
     *
     * @param isVisible Indique si l'objet de colle est visible ou non.
     */
    @Override
    public void setIsVisible(Boolean isVisible) {
        // Cette méthode est abstraite dans Item, donc elle devrait être implémentée dans les sous-classes concrètes si nécessaire.
        // Dans cette classe Glue, elle n'est pas utilisée, donc elle ne fait rien.
    }

}
