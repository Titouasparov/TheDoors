package com.project.view;

import com.project.controller.ControllerGame;
import com.project.controller.ControllerMob;
import com.project.model.Case;
import com.project.model.Grille;
import com.project.model.Mob;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

import java.util.ArrayList;


public class ViewGame extends AnchorPane {

    private ControllerGame controllerGame;
    private ViewPlayerWithHat player;
    private ArrayList<ViewMob> mobs = new ArrayList<>();
    private Grille grille;

    public ViewGame(ControllerGame controllerGame) {

        this.controllerGame = controllerGame;
        this.player = new ViewPlayerWithHat(controllerGame);
        controllerGame.getPlayer().setInvicibilityListener(player);
        controllerGame.getPlayer().setPositionListener(player);
        this.grille = controllerGame.getGrilles().get(controllerGame.getLevel()-1);


        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();
        int caseSize = grille.getCaseSize(); // Size of each cell in pixels

        //Met le fond en noir
        this.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));

        //Dessine la grille
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                Case c = grille.getGrille().get(i).get(j);
                double x = j * caseSize;
                double y = i * caseSize;

                if (c.isWallN()) {
                    drawWall(x, y, x + caseSize, y); // North wall
                }
                if (c.isWallS()) {
                    drawWall(x, y + caseSize, x + caseSize, y + caseSize); // South wall
                }
                if (c.isWallW()) {
                    drawWall(x, y, x, y + caseSize); // West wall
                }
                if (c.isWallE()) {
                    drawWall(x + caseSize, y, x + caseSize, y + caseSize); // East wall
                }
                for (int k = 0; k < c.getItems().size(); k++) {
                    ImageView item = new ImageView(new Image("file:src/main/resources/" + c.getItems().get(k).getTexture()));
                    item.setX(j* caseSize);
                    item.setY(i* caseSize);
                    item.setFitWidth(caseSize);
                    item.setFitHeight(caseSize);
                    getChildren().add(item);
                }
            }
        }

        //Dessine le joueur
        getChildren().add(player);
        //Lance les mobs
        initMobs();

        this.setFocusTraversable(true);
        this.setOnKeyPressed(event ->{
            KeyCode code = event.getCode();
            controllerGame.move(code);
        });
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        getChildren().add(line);
    }

    private void drawItem(double x, double y) {
        ImageView item = new ImageView(new Image("file:src/main/resources/item.png"));
        item.setFitWidth(grille.getCaseSize());
        item.setFitHeight(grille.getCaseSize());
        item.setX(x * grille.getCaseSize());
        item.setY(y * grille.getCaseSize());
        getChildren().add(item);
    }

    private void drawPlayer(double x, double y) {
        player.setPlayerPosition(x * grille.getCaseSize(), y * grille.getCaseSize());
    }


    private void initMobs(){
        for (Mob mob : controllerGame.getMobs()) {
            ControllerMob controllerMob = new ControllerMob(mob, controllerGame.getModelJeu());
            ViewMob viewMob = new ViewMob(controllerMob);
            mob.setPositionListener(viewMob);
            mobs.add(viewMob);
            getChildren().add(viewMob);
        }
    }
}
