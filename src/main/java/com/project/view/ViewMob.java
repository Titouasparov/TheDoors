package com.project.view;

import com.project.controller.ControllerMob;
import com.project.event.PositionEvent;
import com.project.event.PositionListener;
import com.project.model.Grille;
import com.project.model.Mob;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ViewMob extends ImageView implements PositionListener {
    private Mob mob;
    private ControllerMob controllerMob;

    /**
     * Constructeur de ViewMob.
     *
     * @param controllerMob Le contrôleur Mob associé pour gérer les mouvements du Mob.
     */
    public ViewMob(ControllerMob controllerMob) {
        this.mob = controllerMob.getMob(); // Récupère l'instance de Mob à partir du contrôleur
        this.setImage(new Image("file:src/main/resources/" + mob.getSkinBody())); // Charge l'image du Mob
        this.setFitWidth(controllerMob.getGrille().getCaseSize() - 10); // Définit la largeur de l'image
        this.setFitHeight(controllerMob.getGrille().getCaseSize() - 10); // Définit la hauteur de l'image
        this.setX(mob.getX() * controllerMob.getGrille().getCaseSize()); // Position X initiale du Mob
        this.setY(mob.getY() * controllerMob.getGrille().getCaseSize()); // Position Y initiale du Mob
        this.controllerMob = controllerMob; // Référence au contrôleur Mob
        controllerMob.startMovement(); // Démarre le mouvement du Mob via le contrôleur
    }

    /**
     * Méthode appelée lorsqu'il y a un changement de position du Mob.
     *
     * @param event Événement de changement de position contenant les nouvelles coordonnées.
     */
    @Override
    public void positionChanged(PositionEvent event) {
        Grille grille = controllerMob.getGrille(); // Récupère la grille du contrôleur
        int caseSize = grille.getCaseSize(); // Taille d'une case dans la grille
        this.setX(event.getNew_x() * caseSize); // Met à jour la position X du Mob
        this.setY(event.getNew_y() * caseSize); // Met à jour la position Y du Mob
    }
}
