package com.project.model;

import com.project.event.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.ArrayList;
/**
 * Représente un joueur dans le jeu, héritant de la classe Entity.
 * Le joueur possède une position, une santé, une texture de corps, et plusieurs états tels que l'invincibilité,
 * la possession de clé, l'état collant, l'état jacked, et l'état lunettes. Il gère les écouteurs pour les événements
 * liés à la santé, l'invincibilité, les clés, les lunettes, la colle et jacked.
 */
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


    /**
     * Renvoie l'état actuel des lunettes du joueur.
     *
     * @return True si le joueur porte des lunettes, sinon false
     */
    public boolean getIslunette() {
        return islunette;
    }

    /**
     * Définit si le joueur porte des lunettes.
     *
     * @param islunette True si le joueur porte des lunettes, sinon false
     */
    public void setIslunette(boolean islunette) {
        this.islunette = islunette;
        for (LunettesListener listener : lunettesListeners) {
            listener.lunettesChanged(new LunettesEvent(this, islunette));
        }
    }




    /**
     * Renvoie l'état actuel de l'action de "jacking" du joueur.
     *
     * @return True si le joueur est en mode "jacked", sinon false
     */
    public boolean getjacked() {
        return isjacked;
    }

    /**
     * Définit l'état du joueur pour l'action de "jacking".
     *
     * @param isjacked True pour activer le mode "jacked", false pour le désactiver
     */
    public void setJacked(boolean isjacked) {
        this.isjacked = isjacked;
        for (JackListener listener : jackListeners) {
            listener.jackChanged(new JackEvent(this, isjacked));
        }
    }




    /**
     * Définit l'état de colle du joueur.
     *
     * @param glued True si le joueur est collé, false sinon
     */
    public void setGlued(boolean glued) {
        isGlued = glued;
        for (GlueListener listener : glueListeners) {
            listener.glueChanged(new GlueEvent(this, glued));
        }
    }



    /**
     * Définit le skin du chapeau du joueur.
     *
     * @param skinHat Le chemin vers le skin du chapeau du joueur
     */
    public void setSkinHat(String skinHat) {
        this.skinHat = skinHat;
    }


    /**
     * Constructeur de la classe Player.
     *
     * @param x         La position initiale en abscisse du joueur
     * @param y         La position initiale en ordonnée du joueur
     * @param health    La santé initiale du joueur
     * @param skinBody  Le chemin vers le skin du corps du joueur
     */
    public Player(int x, int y, int health, String skinBody) {
        super(x, y, health, skinBody);
        this.invicibilityListeners = new ArrayList<>();
        this.healthListeners = new ArrayList<>();
        this.keyListeners = new ArrayList<>();
        this.lunettesListeners = new ArrayList<>();
        this.glueListeners = new ArrayList<>();
        this.jackListeners = new ArrayList<>();
        this.setSkinHat("texture/hatNoel.png");
    }


    public String getSkinHat() {
        return skinHat;
    }

    /**
     * Diminue la santé du joueur de 1 s'il n'est pas invincible et que sa santé est supérieure à 0.
     * Notifie les auditeurs de changement de santé après la modification.
     */
    public void retirerVie() {
        // Vérifier si le joueur n'est pas invincible et sa santé actuelle est supérieure à 0
        if (!invincible && this.health > 0) {
            int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
            this.health--; // Diminuer la santé du joueur de 1
            // Informer tous les auditeurs de changement de santé
            for (HealthListener listener : healthListeners) {
                listener.healthChanged(new HealthEvent(this, oldHealth, this.health));
            }
        }
    }


    public void addLunettesListener(LunettesListener lunettesListener) {
        this.lunettesListeners.add(lunettesListener);
    }

    /**
     * Supprime tous les auditeurs de lunettes associés au joueur.
     */
    public void removeLunettesListeners() {
        this.lunettesListeners.clear();
    }

    /**
     * Ajoute une unité de vie au joueur si sa santé actuelle est inférieure à 3.
     * Notifie les auditeurs de changement de santé après l'ajout.
     */
    public void ajouterVie() {
        // Vérifier si la santé actuelle du joueur est inférieure à 3
        if (this.health < 3) {
            int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
            this.health++; // Augmenter la santé du joueur de 1
            // Informer tous les auditeurs de changement de santé
            for (HealthListener listener : healthListeners) {
                listener.healthChanged(new HealthEvent(this, oldHealth, this.health));
            }
        }
    }

    /**
     * Réinitialise la position du joueur aux coordonnées (0, 0).
     */
    public void resetPosition(){
        setX(0);
        setY(0);
    }

    /**
     * Modifie la santé du joueur et notifie les auditeurs de tout changement.
     * Si la nouvelle valeur de santé est comprise entre 0 et 3 inclusivement,
     * les auditeurs sont informés du changement de santé.
     *
     * @param health La nouvelle valeur de santé à définir pour le joueur.
     */
    public void setVie(int health) {
        int oldHealth = this.health; // Sauvegarde de l'ancienne valeur de santé
        this.health = health; // Mise à jour de la santé avec la nouvelle valeur

        // Vérifier si la santé est dans la plage valide (0 à 3 inclus)
        if (health >= 0 && health <= 3) {
            this.health = health; // Mettre à jour la santé avec la nouvelle valeur

            // Informer tous les auditeurs de changement de santé
            for (HealthListener listener : healthListeners) {
                listener.healthChanged(new HealthEvent(this, oldHealth, this.health));
            }
        }
    }


    public void addHealthListener(HealthListener healthListener) {
        this.healthListeners.add(healthListener);
    }

    /**
     * Active l'invincibilité du joueur pour une durée spécifiée en secondes.
     * Pendant cette période, informe les auditeurs de l'état d'invincibilité.
     * Une fois la durée écoulée, désactive l'invincibilité et notifie à nouveau les auditeurs.
     *
     * @param seconds    Durée en secondes pendant laquelle le joueur est invincible.
     * @param camouflage Indique si le joueur est camouflé pendant l'invincibilité.
     */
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

    /**
     * Ajoute un auditeur pour écouter les changements d'invincibilité du joueur.
     *
     * @param invicibilityListener Auditeur à ajouter.
     */
    public void setInvicibilityListener(InvicibilityListener invicibilityListener) {
        this.invicibilityListeners.add(invicibilityListener);
    }

    /**
     * Vérifie si le joueur est actuellement invincible.
     *
     * @return true si le joueur est invincible, sinon false.
     */
    public boolean isInvincible() {
        return invincible;
    }

    /**
     * Vérifie si le joueur possède actuellement une clé.
     *
     * @return true si le joueur possède une clé, sinon false.
     */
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
