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

    public ViewMob(ControllerMob controllerMob){
        this.mob = controllerMob.getMob();
        this.setImage(new Image("file:src/main/resources/"+mob.getSkinBody()));
        this.setFitWidth(controllerMob.getGrille().getCaseSize()-10);
        this.setFitHeight(controllerMob.getGrille().getCaseSize()-10);
        this.setX(mob.getX()*controllerMob.getGrille().getCaseSize());
        this.setY(mob.getY()*controllerMob.getGrille().getCaseSize());
        this.controllerMob = controllerMob;
        controllerMob.startMovement();
    }

    public ControllerMob getControllerMob(){
        return controllerMob;
    }


    @Override
    public void positionChanged(PositionEvent event) {
        Grille grille = controllerMob.getGrille();
        int caseSize = grille.getCaseSize();
        this.setX(event.getNew_x()*caseSize);
        this.setY(event.getNew_y()*caseSize);
    }

}
