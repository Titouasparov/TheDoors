package com.project.view;

import com.project.controller.ControllerGame;
import com.project.model.Item;
import com.project.model.Player;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ViewItem extends ImageView {
    private ControllerGame controllerGame;

    public ViewItem (Item item, ControllerGame controllerGame){
        String texture = item.getTexture();
        this.controllerGame = controllerGame;
        this.setFitWidth(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-10);
        this.setFitHeight(controllerGame.getGrilles().get(controllerGame.getLevel() - 1).getCaseSize()-10);
        this.setImage(new Image("file:src/main/resources/"+texture));
    }

}