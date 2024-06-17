package com.project.model.modelItems;

/**
 * Classe représentant une clé rouge dans le jeu, héritant de la classe abstraite Key.
 * Cette clé spécifique utilise une texture particulière et peut être visible ou non dans le jeu.
 */
public class KeyRed extends Key {

    /**
     * Constructeur de la classe KeyRed.
     *
     * @param isVisible Indique si la clé rouge est visible ou non.
     */
    public KeyRed(Boolean isVisible) {
        super("texture/cle-rouge.png", isVisible);  // Appel du constructeur de la classe parente Key avec la texture spécifique et la visibilité donnée
    }
}
