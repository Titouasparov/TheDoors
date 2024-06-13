package com.project.view;

import com.project.controller.ControllerGame;
import com.project.controller.ControllerMob;
import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.Case;
import com.project.model.Grille;
import com.project.model.Item;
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


public class ViewGame extends AnchorPane implements ItemListener{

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
                c.setX(i);
                c.setY(j);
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
                    Item item = c.getItems().get(k);
                    drawItem(item,j, i);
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

    private void drawItem(Item item, double x, double y) {
        ImageView itemImage = new ImageView(new Image("file:src/main/resources/" + item.getTexture()));   ;
        itemImage.setFitWidth(grille.getCaseSize());
        itemImage.setFitHeight(grille.getCaseSize());
        itemImage.setX(x * grille.getCaseSize());
        itemImage.setY(y * grille.getCaseSize());
        getChildren().add(itemImage);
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

    @Override
    public void itemTriggered(ItemEvent e) {
        System.out.println("Item triggered");
        Case c = (Case) e.getSource();
        drawItems(c);
    }

    private void drawItems(Case c) {
        int caseSize = grille.getCaseSize(); // Size of each cell in pixels
        int xIndex = c.getX();
        int yIndex = c.getY();
        double x = yIndex * caseSize;
        double y = xIndex * caseSize;

        // Clear previous items at the specified case coordinates
        getChildren().removeIf(node -> {
            if (node instanceof ImageView) {
                ImageView imageView = (ImageView) node;
                double nodeX = imageView.getX();
                double nodeY = imageView.getY();
                // Check if the node's position matches the case coordinates
                return nodeX == x && nodeY == y;
            }
            return false;
        });

        // Draw new items in the case
        for (Item item : c.getItems()) {
            ImageView itemImage = new ImageView(new Image("file:src/main/resources/" + item.getTexture()));
            itemImage.setFitWidth(caseSize);
            itemImage.setFitHeight(caseSize);
            itemImage.setX(yIndex * caseSize);
            itemImage.setY(xIndex * caseSize);
            getChildren().add(itemImage);
        }
    }


}
