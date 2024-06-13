package com.project.view;

import com.project.controller.ControllerGame;
import com.project.model.Item;
import com.project.model.Player;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ViewItem extends ImageView {
    private ControllerGame controllerGame;

    public ViewItem (Item item){
        String texture = item.getTexture();
        this.controllerGame = controllerGame;
        this.setFitWidth(25);
        this.setFitHeight(25);
        this.setImage(new Image("file:src/main/resources/"+texture));
    }

}