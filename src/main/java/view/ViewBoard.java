package view;

import controller.ControllerJeu;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import model.Case;
import model.Grille;


public class ViewBoard extends AnchorPane {/*

    private ControllerJeu controllerJeu;

    public ViewBoard(ControllerJeu controllerJeu) {

        this.controllerJeu = controllerJeu;
        Grille grille = controllerJeu.getGrilles().get(controllerJeu.getLevel());

        int taille = grille.getTaille();
        int caseSize =35; // Size of each cell in pixels

        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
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
