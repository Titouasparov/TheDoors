package com.project.view;

import com.project.controller.ControllerBoss;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;
import com.project.model.Grille;
import com.project.model.Boss;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ViewBoss extends ImageView implements PositionListener {
    private Boss boss;
    private ControllerBoss controllerBoss;

    public ViewBoss(ControllerBoss controllerBoss){
        this.controllerBoss = controllerBoss;
        this.boss = controllerBoss.getBoss();
        this.setImage(new Image("file:src/main/resources/"+boss.getSkinBody()));
        this.setFitWidth(25);
        this.setFitHeight(25);
        this.setX(boss.getX()* this.controllerBoss.getGrille().getCaseSize());
        this.setY(boss.getY()* this.controllerBoss.getGrille().getCaseSize());
        this.controllerBoss = this.controllerBoss;
        this.controllerBoss.startMovement();
    }

    public ControllerBoss getControllerBoss(){
        return controllerBoss;
    }


    @Override
    public void positionChanged(PositionEvent event) {
        Grille grille = controllerBoss.getGrille();
        int caseSize = grille.getCaseSize();
        this.setX(event.getNew_x()*caseSize);
        this.setY(event.getNew_y()*caseSize);
    }


}
