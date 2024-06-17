package com.project.model;

import com.project.event.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.ArrayList;

public class Player extends Entity {
    private String skinHat;
    private ArrayList<HealthListener> healthListeners;
    private ArrayList<InvicibilityListener> invicibilityListeners;
    private ArrayList<KeyListener> keyListeners;
    private ArrayList<LunettesListener> lunettesListeners;
    private ArrayList<GlueListener> glueListeners;
    private ArrayList<JackListener> jackListeners;
    private boolean invincible = false;
    private boolean hasKey;
    private boolean isGlued;
    private boolean isjacked;
    private boolean islunette;
    private Timeline timeline;



    public boolean getIslunette() {
        return islunette;
    }

    public void setIslunette(boolean islunette) {
        this.islunette = islunette;
        for (LunettesListener listener : lunettesListeners) {
            listener.lunettesChanged(new LunettesEvent(this, islunette));
        }
    }




    public boolean getjacked() {
        return isjacked;
    }

    public void setJacked(boolean isjacked) {
        this.isjacked = isjacked;
        for (JackListener listener : jackListeners) {
            listener.jackChanged(new JackEvent(this, isjacked));
        }
    }



    public void setGlued(boolean glued) {
        isGlued = glued;
        for (GlueListener listener : glueListeners) {
            listener.glueChanged(new GlueEvent(this, glued));
        }
    }


    public void setSkinHat(String skinHat) {
        this.skinHat = skinHat;
    }

    public Player(int x, int y, int health, String skinBody) {
        super(x,y, health, skinBody);
        this.invicibilityListeners = new ArrayList<>();
        this.healthListeners = new ArrayList<>();
        this.keyListeners = new ArrayList<>();
        this.lunettesListeners = new ArrayList<>();
        this.glueListeners = new ArrayList<>();
        this.jackListeners = new ArrayList<>();
    }

    public String getSkinHat() {
        return skinHat;
    }

    public void retirerVie() {
        if(!invincible && this.health > 0) {
            int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
            this.health--; // Mise à jour de la santé avec la nouvelle valeur
            for (HealthListener listener : healthListeners) {
                listener.healthChanged(new HealthEvent(this, oldHealth, this.health)); // Informer les auditeurs que la santé a changé
            }
        }
    }

    public void addLunettesListener(LunettesListener lunettesListener) {
        this.lunettesListeners.add(lunettesListener);
    }

    public void removeLunettesListeners() {
        this.lunettesListeners.clear();
    }
    public void ajouterVie() {
        if (this.health < 3) {
            int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
            this.health++; // Mise à jour de la santé avec la nouvelle valeur
            for (HealthListener listener : healthListeners) {
                listener.healthChanged(new HealthEvent(this, oldHealth, this.health)); // Informer les auditeurs que la santé a changé
            }
        }
    }
    public void resetPosition(){
        setX(0);
        setY(0);
    }
    public void setVie(int health) {
        int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
        this.health = health; // Mise à jour de la santé avec la nouvelle valeur
        if (health>= 0 && health <= 3) {
            this.health = health;
            for (HealthListener listener : healthListeners) {
                listener.healthChanged(new HealthEvent(this, oldHealth, this.health)); // Informer les auditeurs que la santé a changé
            }
        }
    }

    public void addHealthListener(HealthListener healthListener) {
        this.healthListeners.add(healthListener);
    }

    public void setInvincibilite(int seconds, boolean camouflage) {
        this.invincible = true;

        // Informer les auditeurs que l'invincibilité a changé
        for (InvicibilityListener listener : invicibilityListeners) {
            listener.invicibilityChanged(new InvicibilityEvent(this, true, camouflage));
        }

        // Vérifier si une timeline existe déjà et l'arrêter si c'est le cas
        if (timeline != null) {
            timeline.stop();
        }

        // Créer une nouvelle Timeline pour gérer la durée de l'invincibilité
        timeline = new Timeline(new KeyFrame(Duration.seconds(seconds), event -> {
            this.invincible = false;

            // Informer les auditeurs que l'invincibilité a changé
            for (InvicibilityListener listener : invicibilityListeners) {
                listener.invicibilityChanged(new InvicibilityEvent(this, false, camouflage));
            }
        }));

        timeline.setCycleCount(1); // Exécuter une seule fois
        timeline.play(); // Démarrer la timeline
    }

    public void setInvicibilityListener(InvicibilityListener invicibilityListener) {
        this.invicibilityListeners.add(invicibilityListener);
    }


    public boolean isInvincible() {
        return invincible;
    }

    public boolean isHasKey() {
        return hasKey;
    }

    public void setHasKey(boolean hasKey) {
        this.hasKey = hasKey;
        for (KeyListener listener : keyListeners) {
            listener.keyChanged(new KeyEvent(this, hasKey));
        }
    }

    public void removeInvicibilityListeners(){
        invicibilityListeners.clear();
    }

    public void removeHealthListeners(){
        healthListeners.clear();
    }

    public boolean isGlued() {return isGlued;
    }

    public void addKeyListener(KeyListener keyListener) {
        this.keyListeners.add(keyListener);
    }

    public void removeKeyListeners() {
        this.keyListeners.clear();
    }

    public void addGlueListener(GlueListener glueListener) {
        this.glueListeners.add(glueListener);
    }

    public void removeGlueListeners() {
        this.glueListeners.clear();
    }

    public void addJackListener(JackListener jackListener) {
        this.jackListeners.add(jackListener);
    }

    public void removeJackListeners() {
        this.jackListeners.clear();
    }
}
