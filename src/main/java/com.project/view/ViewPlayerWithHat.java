package com.project.view;

import com.project.controller.ControllerGame;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class ViewPlayerWithHat extends Pane {
    private ControllerGame controllerGame;
    private ImageView playerImage;
    private ImageView hatImage;

    public ViewPlayerWithHat(ControllerGame controllerGame) {
        this.controllerGame = controllerGame;

        // Configure the player image
        playerImage = new ImageView(new Image("file:src/main/resources/" + controllerGame.getPlayerSkin()));
        playerImage.setFitWidth(25);
        playerImage.setFitHeight(25);

        // Configure the hat image
        System.out.println(controllerGame.getPlayer().getSkinHat());
        hatImage = new ImageView(new Image("file:src/main/resources/"+controllerGame.getPlayer().getSkinHat()));
        hatImage.setFitWidth(25); // Adjust the size as necessary
        hatImage.setFitHeight(15); // Adjust the size as necessary
        hatImage.setLayoutY(-6); // Adjust the position as necessary to sit on top of the player's head

        // Add both images to the Pane
        getChildren().addAll(playerImage, hatImage);
    }

    public void setPlayerPosition(double x, double y) {
        playerImage.setX(x);
        playerImage.setY(y);
        hatImage.setX(x);
        hatImage.setY(y - 5); // Adjust the position as necessary to sit on top of the player's head
    }
}
