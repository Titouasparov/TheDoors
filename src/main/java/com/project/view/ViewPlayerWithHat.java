package com.project.view;

import com.project.audio.Media;
import com.project.controller.ControllerGame;
import com.project.event.*;
import com.project.model.Grille;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class ViewPlayerWithHat extends Pane implements InvicibilityListener, PositionListener, LunettesListener {
    private ControllerGame controllerGame;
    private ImageView playerImage;
    private ImageView hatImage;
    private Circle invincibleCircle;
    private ImageView lunetteImage;

    /**
     * Constructeur de ViewPlayerWithHat.
     *
     * @param controllerGame Le contrôleur de jeu associé.
     */
    public ViewPlayerWithHat(ControllerGame controllerGame) {
        this.controllerGame = controllerGame;

        // Configuration de l'image du joueur
        playerImage = new ImageView(new Image("file:src/main/resources/" + controllerGame.getPlayerSkin()));
        playerImage.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 10);
        playerImage.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 10);

        // Configuration de l'image du chapeau
        hatImage = new ImageView(new Image("file:src/main/resources/" + controllerGame.getPlayer().getSkinHat()));
        hatImage.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 13);
        hatImage.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 13);
        hatImage.setLayoutY(-10); // Ajuster la position pour que le chapeau soit sur la tête du joueur

        // Création d'un cercle pour représenter l'invincibilité
        invincibleCircle = new Circle(12); // Rayon du cercle (à ajuster selon vos besoins)
        invincibleCircle.setFill(Color.rgb(255, 0, 0, 0.5)); // Rouge avec opacité 50%
        invincibleCircle.setStroke(Color.RED); // Couleur de la bordure du cercle
        invincibleCircle.setStrokeWidth(1.5); // Épaisseur de la bordure du cercle
        invincibleCircle.setVisible(false); // Rendre le cercle invisible par défaut

        // Configuration de l'image des lunettes
        lunetteImage = new ImageView(new Image("file:src/main/resources/texture/lunette.png"));
        lunetteImage.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 10);
        lunetteImage.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 10);
        lunetteImage.setVisible(false); // Rendre l'image des lunettes invisible par défaut

        // Appliquer un retournement horizontal à lunetteImage en ajustant sa propriété scaleX
        lunetteImage.setScaleX(-1);

        // Ajouter les images à la vue
        getChildren().addAll(playerImage, hatImage, invincibleCircle, lunetteImage);

        this.setPlayerPosition(0, 0); // Définir la position initiale du joueur
    }

    /**
     * Méthode pour définir la position du joueur et des éléments associés (chapeau, cercle d'invincibilité, lunettes).
     *
     * @param x Position en X du joueur.
     * @param y Position en Y du joueur.
     */
    public void setPlayerPosition(double x, double y) {
        playerImage.setX(x);
        playerImage.setY(y);
        hatImage.setX(x);
        hatImage.setY(y - 5); // Ajuster la position pour que le chapeau soit sur la tête du joueur
        invincibleCircle.setCenterX(x + 12); // Position du cercle d'invincibilité en X (à ajuster selon vos besoins)
        invincibleCircle.setCenterY(y + 12); // Position du cercle d'invincibilité en Y (à ajuster selon vos besoins)
        lunetteImage.setX(x);
        lunetteImage.setY(y - 4); // Ajuster la position des lunettes (à ajuster selon vos besoins)
    }

    /**
     * Méthode appelée lorsqu'il y a un changement d'invincibilité du joueur.
     *
     * @param event Événement d'invincibilité contenant l'état d'invincibilité du joueur.
     */
    @Override
    public void invicibilityChanged(InvicibilityEvent event) {
        if (event.isInvincible()) {
            if (event.isCamouflage()) {
                Media.playShield();
                playerImage.setImage(new Image("file:src/main/resources/texture/mob2.png")); // Changer l'image du joueur en mode camouflage
            } else {
                invincibleCircle.setVisible(true); // Afficher le cercle d'invincibilité
            }
        } else {
            Media.stopShield();
            playerImage.setImage(new Image("file:src/main/resources/" + controllerGame.getPlayerSkin())); // Rétablir l'image normale du joueur
            invincibleCircle.setVisible(false); // Cacher le cercle d'invincibilité
        }
    }

    /**
     * Méthode appelée lorsqu'il y a un changement de position du joueur.
     *
     * @param event Événement de changement de position contenant les nouvelles coordonnées du joueur.
     */
    @Override
    public void positionChanged(PositionEvent event) {
        Grille grille = controllerGame.getGrilles().get(controllerGame.getLevel() - 1);
        int caseSize = grille.getCaseSize();
        setPlayerPosition(event.getNew_x() * caseSize, event.getNew_y() * caseSize);
    }

    /**
     * Méthode appelée lorsqu'il y a un changement d'état des lunettes du joueur.
     *
     * @param event Événement de changement d'état des lunettes contenant l'état des lunettes du joueur.
     */
    @Override
    public void lunettesChanged(LunettesEvent event) {
        lunetteImage.setVisible(event.isLunettes()); // Afficher ou cacher l'image des lunettes en fonction de l'état des lunettes
        // Appliquer un retournement horizontal à lunetteImage si nécessaire
        if (event.isLunettes()) {
            lunetteImage.setScaleX(-1); // Appliquer un retournement horizontal
        } else {
            lunetteImage.setScaleX(1); // Rétablir l'échelle normale
        }
    }

}
