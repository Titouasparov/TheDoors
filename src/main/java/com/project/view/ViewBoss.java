package com.project.view;

import com.project.controller.ControllerBoss;
import com.project.event.PositionEvent;
import com.project.event.PositionListener;
import com.project.model.Grille;
import com.project.model.Boss;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Classe ViewBoss étend ImageView et implémente PositionListener.
 * Cette classe représente la vue graphique du boss dans le jeu.
 */
public class ViewBoss extends ImageView implements PositionListener {
    private Boss boss; // Le modèle du Boss associé à cette vue
    private ControllerBoss controllerBoss; // Le contrôleur gérant le comportement du boss

    /**
     * Constructeur de la classe ViewBoss.
     * Initialise la vue avec le ControllerBoss fourni, configure l'image initiale et la position.
     *
     * @param controllerBoss Le contrôleur gérant le personnage du boss.
     */
    public ViewBoss(ControllerBoss controllerBoss) {
        this.controllerBoss = controllerBoss;
        this.boss = controllerBoss.getBoss();
        this.setImage(new Image("file:src/main/resources/" + boss.getSkinBody())); // Définit l'image du boss
        this.setFitWidth(25); // Définit la largeur de l'image du boss
        this.setFitHeight(25); // Définit la hauteur de l'image du boss
        this.setX(boss.getX() * this.controllerBoss.getGrille().getCaseSize()); // Définit la position initiale en X
        this.setY(boss.getY() * this.controllerBoss.getGrille().getCaseSize()); // Définit la position initiale en Y
        this.controllerBoss = this.controllerBoss; // Affecte le contrôleur du boss
        this.controllerBoss.startMovement(); // Démarre le mouvement du boss
    }

    /**
     * Méthode getter pour obtenir l'instance de ControllerBoss associée à cette vue.
     *
     * @return L'instance de ControllerBoss gérant le personnage du boss.
     */
    public ControllerBoss getControllerBoss() {
        return controllerBoss;
    }

    /**
     * Méthode override de l'interface PositionListener.
     * Met à jour la position de la vue du boss lorsque sa position change dans le modèle.
     *
     * @param event Le PositionEvent contenant les nouvelles coordonnées de position.
     */
    @Override
    public void positionChanged(PositionEvent event) {
        Grille grille = controllerBoss.getGrille();
        int caseSize = grille.getCaseSize();
        this.setX(event.getNew_x() * caseSize); // Met à jour la position en X
        this.setY(event.getNew_y() * caseSize); // Met à jour la position en Y
    }
}
