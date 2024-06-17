package com.project.model.modelItems;

/**
 * Classe représentant une clé violette dans le jeu, héritant de la classe abstraite Key.
 * Cette clé spécifique utilise une texture particulière et peut être visible ou non dans le jeu.
 */
public class KeyPurple extends Key {

    /**
     * Constructeur de la classe KeyPurple.
     *
     * @param isVisible Indique si la clé violette est visible ou non.
     */
    public KeyPurple(Boolean isVisible) {
        super("texture/cle_violette.png", isVisible);  // Appel du constructeur de la classe parente Key avec la texture spécifique et la visibilité donnée
    }
}
