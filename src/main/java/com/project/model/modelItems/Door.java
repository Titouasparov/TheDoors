package com.project.model.modelItems;

import com.project.event.OpenDoorEvent;
import com.project.event.OpenDoorListener;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.ArrayList;

/**
 * Classe abstraite représentant une porte dans le jeu.
 * Cette classe gère l'état d'ouverture de la porte et notifie les écouteurs d'événements en cas de changement d'état.
 */
public abstract class Door extends Item {
    private Boolean isOpen = false;  // Indique si la porte est ouverte ou fermée
    private ArrayList<OpenDoorListener> listeners = new ArrayList<OpenDoorListener>();  // Liste des listeners pour les événements de porte ouverte

    /**
     * Constructeur de la classe Door.
     *
     * @param texture   Chemin vers la texture de la porte.
     * @param isVisible Indique si la porte est visible ou non.
     */
    public Door(String texture, Boolean isVisible) {
        super(texture, isVisible);  // Appel du constructeur de la classe mère (Item)
    }

    /**
     * Méthode déclenchée lorsqu'on active la porte dans le jeu.
     * Augmente le niveau du jeu si la porte est ouverte et vérifie les conditions de victoire.
     *
     * @param game Instance du jeu en cours.
     */
    @Override
    public void trigger(Jeu game) {
        int newLvl = game.getLevel() + 1;  // Calcul du nouveau niveau
        System.out.println("Door triggered");  // Message de débogage
        if (isOpen) {  // Vérifie si la porte est ouverte
            // Si le joueur est au niveau 3 et a encore de la santé, la victoire est atteinte
            if(game.getLevel() == 3 && game.getPlayer().getHealth() > 0) {
                game.setVictoire(true);
            }
            System.out.println("Door is open");  // Message de débogage
            if (game.getLevel() < 3) {  // Augmente le niveau du jeu si ce n'est pas le dernier niveau
                game.setLevel(newLvl);
            }
        }
    }


    /**
     * Méthode pour définir si la porte est ouverte ou fermée.
     *
     * @param isOpen Boolean indiquant l'état de la porte (ouverte ou fermée).
     */
    public void setIsOpen(Boolean isOpen) {
        this.isOpen = isOpen;  // Met à jour l'état de la porte
        // Notifie tous les listeners que la porte a été ouverte ou fermée
        for (OpenDoorListener listener : listeners) {
            listener.doorOpened(new OpenDoorEvent(this, isOpen));
        }
    }

    /**
     * Méthode pour ajouter un listener pour les événements de porte ouverte.
     *
     * @param listener Instance de OpenDoorListener à ajouter.
     */
    public void addOpenDoorListener(OpenDoorListener listener) {
        listeners.add(listener);  // Ajoute le listener à la liste
    }

    /**
     * Méthode pour supprimer un listener pour les événements de porte ouverte.
     *
     * @param listener Instance de OpenDoorListener à supprimer.
     */
    public void removeOpenDoorListener(OpenDoorListener listener) {
        listeners.remove(listener);  // Supprime le listener de la liste
    }
}
