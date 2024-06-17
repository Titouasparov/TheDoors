package com.project.view;

import com.project.controller.ControllerGame;
import com.project.event.*;
import com.project.model.Grille;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Scale;

import java.io.File;

public class ViewPlayerWithHat extends Pane implements InvicibilityListener, PositionListener, LunettesListener {
    private ControllerGame controllerGame;
    private ImageView playerImage;
    private ImageView hatImage;
    private Circle invincibleCircle;
    private ImageView lunetteImage;

    public ViewPlayerWithHat(ControllerGame controllerGame) {
        this.controllerGame = controllerGame;

        // Configure the player image
        playerImage = new ImageView(new Image("file:src/main/resources/" + controllerGame.getPlayerSkin()));
        playerImage.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-10);
        playerImage.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-10);

        // Configure the hat image
        System.out.println(controllerGame.getPlayer().getSkinHat());
        hatImage = new ImageView(new Image("file:src/main/resources/"+controllerGame.getPlayer().getSkinHat()));
        hatImage.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-13); // Adjust the size as necessary
        hatImage.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-13); // Adjust the size as necessary
        hatImage.setLayoutY(-13); // Adjust the position as necessary to sit on top of the player's head

        //Creation d'un cercle
        invincibleCircle = new Circle(12); // Rayon du cercle (à ajuster selon vos besoins)
        invincibleCircle.setFill(Color.rgb(255, 0, 0, 0.5)); // Rouge avec opacité 50%
        invincibleCircle.setStroke(Color.RED); // Couleur de la bordure du cercle
        invincibleCircle.setStrokeWidth(1.5); // Épaisseur de la bordure du cercle
        invincibleCircle.setVisible(false); // Rendre le cercle invisible

        //ajout des lunettes
        lunetteImage = new ImageView(new Image("file:src/main/resources/texture/lunette.png"));
        lunetteImage.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-10);
        lunetteImage.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-10);
        lunetteImage.setVisible(false);
        // Apply horizontal flip to lunetteImage by adjusting its scaleX property
        lunetteImage.setScaleX(-1);



        // Add both images to the Pane
        getChildren().addAll(playerImage, hatImage, invincibleCircle, lunetteImage);

    }

    public void setPlayerPosition(double x, double y) {
        playerImage.setX(x);
        playerImage.setY(y);
        hatImage.setX(x);
        hatImage.setY(y - 5); // Adjust the position as necessary to sit on top of the player's head
        invincibleCircle.setCenterX(x + 12); // Position du cercle en x (à ajuster selon vos besoins)
        invincibleCircle.setCenterY(y + 12); // Position du cercle en y (à ajuster selon vos besoins)
        lunetteImage.setX(x);
        lunetteImage.setY(y-4);
    }

    @Override
    public void invicibilityChanged(InvicibilityEvent event) {
        if(event.isInvincible()){
            if (event.isCamouflage()){
                playerImage.setImage(new Image("file:src/main/resources/texture/mob2.png"));
            }
            else{
                invincibleCircle.setVisible(true);
            }
        } else {
            playerImage.setImage(new Image("file:src/main/resources/" + controllerGame.getPlayerSkin()));
            invincibleCircle.setVisible(false);
        }
    }

    @Override
    public void positionChanged(PositionEvent event) {
        Grille grille = controllerGame.getGrilles().get(controllerGame.getLevel() - 1);
        int caseSize = grille.getCaseSize();
        setPlayerPosition(event.getNew_x() * caseSize, event.getNew_y() * caseSize);
    }


    @Override
    public void lunettesChanged(LunettesEvent event) {
        System.out.println("Lunettes changed: " + event.isLunettes());
        lunetteImage.setVisible(event.isLunettes());
        // Apply horizontal flip to lunetteImage

    }
}
