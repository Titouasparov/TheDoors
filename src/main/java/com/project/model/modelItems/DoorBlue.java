package com.project.model.modelItems;


// Classe représentant une porte bleue dans le jeu, héritant de la classe abstraite Door
public class DoorBlue extends Door {

    // Constructeur de la classe DoorBlue
    public DoorBlue(Boolean isVisible) {
        super("texture/porte_bleue_1.png", isVisible);  // Appelle le constructeur de la classe parente Door avec la texture spécifique et la visibilité donnée
    }

}
