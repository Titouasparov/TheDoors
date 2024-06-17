package com.project.model.modelItems;

import com.project.model.Jeu;

// Classe représentant une porte violette dans le jeu, héritant de la classe abstraite Door
public class DoorPurple extends Door {

    // Constructeur de la classe DoorPurple
    public DoorPurple(Boolean isVisible) {
        super("texture/porte_violette_1.png", isVisible);  // Appelle le constructeur de la classe parente Door avec la texture spécifique et la visibilité donnée
    }

}
