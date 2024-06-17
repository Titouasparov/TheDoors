package com.project.view;

import com.project.controller.ControllerGame;
import com.project.model.Item;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ViewItem extends ImageView {
    private ControllerGame controllerGame;

    /**
     * Constructor for ViewItem.
     *
     * @param item           The Item object representing the item to be displayed.
     * @param controllerGame The ControllerGame instance to access game parameters.
     */
    public ViewItem(Item item, ControllerGame controllerGame) {
        String texture = item.getTexture(); // Gets the texture path for the item
        this.controllerGame = controllerGame;

        // Sets the size of the ImageView based on the current level's grid cell size
        this.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 10);
        this.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize() - 10);

        // Loads and sets the image for the ImageView based on the texture path
        this.setImage(new Image("file:src/main/resources/" + texture));
    }
}
