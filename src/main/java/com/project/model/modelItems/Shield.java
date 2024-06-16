package com.project.model.modelItems;

import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Shield extends Item {
    public Shield( Boolean isVisible) {
        super("texture/invincible.png", isVisible);
    }
    @Override
    public void trigger(Jeu game) {
        Grille grille = game.getGrilles().get(game.getLevel() - 1);
        grille.getCase(getY(), getX()).removeItem(this);

        game.getPlayer().setInvincibilite(5, true);

        /*// Création d'un ScheduledExecutorService pour exécuter une tâche après un délai
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        // Planification de la tâche de décollement après 5 secondes
        scheduler.schedule(() -> {
            game.getPlayer().setCamouflage(false);
        }, 5, TimeUnit.SECONDS);

        // Fermeture du scheduler après exécution de la tâche
        scheduler.shutdown();*/
    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
