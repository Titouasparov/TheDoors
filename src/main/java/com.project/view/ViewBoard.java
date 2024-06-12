package com.project.view;

import com.project.controller.ControllerViewBoard;
import com.project.controller.ControllerMob;
import com.project.model.Case;
import com.project.model.Grille;
import com.project.model.Mob;
import javafx.geometry.Insets;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

import java.util.ArrayList;


public class ViewBoard extends AnchorPane {

    private ControllerViewBoard controllerViewBoard;
    private ImageView player;
    private ArrayList<ViewMob> mobs = new ArrayList<>();
    private Grille grille;

    public ViewBoard(ControllerViewBoard controllerViewBoard) {

        this.controllerViewBoard = controllerViewBoard;
        this.player = new ImageView("file:src/main/resources/" + controllerViewBoard.getPlayerSkin());
        this.grille = controllerViewBoard.getGrilles().get(controllerViewBoard.getLevel()-1);


        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();
        int caseSize = grille.getCaseSize(); // Size of each cell in pixels
        this.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));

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
            }
        }

        player.setFitHeight(25); // Set the height of the player
        player.setFitWidth(25);
        getChildren().add(player);
        drawPlayer(0, 0);

        initMobs();

        this.setFocusTraversable(true);
        this.setOnKeyPressed(event ->{
            KeyCode code = event.getCode();
            controllerViewBoard.move(code);
            drawPlayer(controllerViewBoard.getPlayerX(), controllerViewBoard.getPlayerY());
        });
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        getChildren().add(line);
    }

    private void drawPlayer(double x, double y) {
        player.setX(x*grille.getCaseSize());
        player.setY(y*grille.getCaseSize());
    }



    private void initMobs(){
        for (Mob mob : controllerViewBoard.getMobs()) {
            System.out.println("mob");
            ControllerMob controllerMob = new ControllerMob(mob, controllerViewBoard.getModelJeu());
            ViewMob viewMob = new ViewMob(controllerMob);
            mobs.add(viewMob);
            getChildren().add(viewMob);
        }
    }
}
