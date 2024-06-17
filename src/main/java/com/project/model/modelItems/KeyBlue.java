package com.project.model.modelItems;

/**
 * Classe représentant une clé bleue dans le jeu, héritant de la classe abstraite Key.
 * Cette clé spécifique utilise une texture particulière et peut être visible ou non dans le jeu.
 */
public class KeyBlue extends Key {

    /**
     * Constructeur de la classe KeyBlue.
     *
     * @param isVisible Indique si la clé bleue est visible ou non.
     */
    public KeyBlue(Boolean isVisible) {
        super("texture/cle_bleue.png", isVisible);  // Appel du constructeur de la classe parente Key avec la texture spécifique et la visibilité donnée
    }
}
