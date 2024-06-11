package com.project.view;

import com.project.controller.ControllerJeu;
import com.project.model.Case;
import com.project.model.Grille;
import javafx.geometry.Insets;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;


public class ViewBoard extends AnchorPane {
/*
    private ControllerJeu controllerJeu;

    public ViewBoard(ControllerJeu controllerJeu) {

        this.controllerJeu = controllerJeu;
        Grille grille = controllerJeu.getGrilles().get(controllerJeu.getLevel());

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
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        getChildren().add(line);
    }

    private void drawCoordinates(double x, double y, int row, int col) {
        Text text = new Text("(" + row + ", " + col + ")");
        text.setX(x);
        text.setY(y);
        text.setFill(Color.BLACK);
        getChildren().add(text);
    }
*/
}
