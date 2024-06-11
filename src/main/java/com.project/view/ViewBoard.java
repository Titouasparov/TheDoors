package com.project.view;

import com.project.controller.ControllerJeu;
import com.project.controller.ControllerViewBoard;
import com.project.model.Case;
import com.project.model.Grille;
import javafx.geometry.Insets;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;


public class ViewBoard extends AnchorPane {

    private ControllerViewBoard controllerViewBoard;
    private ImageView player;

    public ViewBoard(ControllerViewBoard controllerViewBoard) {

        this.controllerViewBoard = controllerViewBoard;
        this.player = new ImageView("file:src/main/resources/" + controllerViewBoard.getPlayerSkin());
        Grille grille = controllerViewBoard.getGrilles().get(controllerViewBoard.getLevel());

        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();
        int caseSize =35; // Size of each cell in pixels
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
        drawPlayer(0, 0);

        this.setOnKeyPressed(event ->{
            KeyCode code = event.getCode();
            controllerViewBoard.move(code);
        });
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        getChildren().add(line);
    }

    private void drawPlayer(double x, double y) {
        player.setX(x+5);
        player.setY(y+5);
        getChildren().add(player);
    }

    private void drawCoordinates(double x, double y, int row, int col) {
        Text text = new Text("(" + row + ", " + col + ")");
        text.setX(x);
        text.setY(y);
        text.setFill(Color.BLACK);
        getChildren().add(text);
    }
}
