package com.project.model;

import com.project.event.HealthEvent;
import com.project.event.HealthListener;
import com.project.event.InvicibilityEvent;
import com.project.event.InvicibilityListener;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class Player extends Entity {
    private String skinHat;
    private HealthListener healthListener;
    private InvicibilityListener invicibilityListener;
    private boolean invincible = false;

    public void setSkinHat(String skinHat) {
        this.skinHat = skinHat;
    }

    public Player(int x, int y, int health, String skinBody) {
        super(x,y, health, skinBody);
    }

    public String getSkinHat() {
        return skinHat;
    }

    public void setHealth(int newHealth) {
        if (newHealth <= 3 && newHealth >= 0 && !invincible) {
            int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
            this.health = newHealth; // Mise à jour de la santé avec la nouvelle valeur
            if (healthListener != null) {
                healthListener.healthChanged(new HealthEvent(this, oldHealth, newHealth)); // Notification du changement de santé avec l'ancienne et la nouvelle valeur
            }
        }
    }

    public void addHealthListener(HealthListener healthListener) {
        this.healthListener = healthListener;
    }

    public void setInvincibilite(int seconds) {
        this.invincible = true;

        // Informer les auditeurs que l'invincibilité a changé
        if (invicibilityListener != null) {
            invicibilityListener.invicibilityChanged(new InvicibilityEvent(this, true));
        }

        // Créer une Timeline pour gérer la durée de l'invincibilité
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(seconds), event -> {
            this.invincible = false;

            // Informer les auditeurs que l'invincibilité a changé
            if (invicibilityListener != null) {
                invicibilityListener.invicibilityChanged(new InvicibilityEvent(this, false));
            }
        }));

        timeline.setCycleCount(1); // Exécuter une seule fois
        timeline.play(); // Démarrer la timeline
    }

    public void setInvicibilityListener(InvicibilityListener invicibilityListener) {
        this.invicibilityListener = invicibilityListener;
    }

    public boolean isInvincible() {
        return invincible;
    }
}
