package com.project.view;

import com.project.controller.ControllerGame;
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


public class ViewGame extends AnchorPane {

    private ControllerGame controllerGame;
    private ViewPlayerWithHat player;
    private ArrayList<ViewMob> mobs = new ArrayList<>();
    private Grille grille;

    public ViewGame(ControllerGame controllerGame) {

        this.controllerGame = controllerGame;
        this.player = new ViewPlayerWithHat(controllerGame);
        this.grille = controllerGame.getGrilles().get(controllerGame.getLevel()-1);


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

        getChildren().add(player);

        initMobs();

        this.setFocusTraversable(true);
        this.setOnKeyPressed(event ->{
            KeyCode code = event.getCode();
            controllerGame.move(code);
            drawPlayer(controllerGame.getPlayerX(), controllerGame.getPlayerY());
        });
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        getChildren().add(line);
    }

    private void drawPlayer(double x, double y) {
        player.setPlayerPosition(x * grille.getCaseSize(), y * grille.getCaseSize());
    }


    private void initMobs(){
        for (Mob mob : controllerGame.getMobs()) {
            System.out.println("mob");
            ControllerMob controllerMob = new ControllerMob(mob, controllerGame.getModelJeu());
            ViewMob viewMob = new ViewMob(controllerMob);
            mobs.add(viewMob);
            getChildren().add(viewMob);
        }
    }
}
