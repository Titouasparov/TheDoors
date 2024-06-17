package com.project.model.modelItems;

import com.project.model.Jeu;

// Classe représentant une porte rouge dans le jeu, héritant de la classe abstraite Door
public class DoorRed extends Door {

    // Constructeur de la classe DoorRed
    public DoorRed(Boolean isVisible) {
        super("texture/porte_rouge.png", isVisible);  // Appelle le constructeur de la classe parente Door avec la texture spécifique et la visibilité donnée
    }

}
