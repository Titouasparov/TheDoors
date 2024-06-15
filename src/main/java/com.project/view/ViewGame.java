package com.project.view;

import com.project.controller.ControllerGame;
import com.project.controller.ControllerMob;
import com.project.controller.ControllerBoss;
import com.project.controller.ControllerBoss;
import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.Case;
import com.project.model.Grille;
import com.project.model.Item;
import com.project.model.Mob;
import com.project.model.modelItems.Door;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ViewGame extends AnchorPane implements ItemListener{

    private ControllerGame controllerGame;
    private ViewPlayerWithHat player;
    private ArrayList<ViewMob> mobs = new ArrayList<>();
    private Grille grille;
    private Map<Case, List<ViewItem>> itemsMap;
    private ImageView imageKey;
    private boolean isDraggingKey = false;
    private ViewBoss boss;


    public ViewGame(ControllerGame controllerGame) {
        itemsMap = new HashMap<>();
        this.controllerGame = controllerGame;
        this.player = new ViewPlayerWithHat(controllerGame);
        controllerGame.getPlayer().setInvicibilityListener(player);
        controllerGame.getPlayer().setPositionListener(player);

        //ControllerBoss controllerBoss = new ControllerBoss( controllerGame.getModelJeu());
        //this.boss = new ViewBoss(controllerBoss);
        System.out.println("level : " + controllerGame.getLevel());
        this.grille = controllerGame.getGrilles().get(controllerGame.getLevel()-1);

        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();
        int caseSize = grille.getCaseSize(); // Taille de chaque cellule en pixels

        // Fond noir
        this.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
        //On set up le niveau
        // Dessine la grille
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                Case c = grille.getGrille().get(i).get(j);
                c.addIemsListener(this);
                c.setX(j);
                c.setY(i);
                double x = j * caseSize;
                double y = i * caseSize;

                if (c.isWallN()) {
                    drawWall(x, y, x + caseSize, y); // Mur nord
                }
                if (c.isWallS()) {
                    drawWall(x, y + caseSize, x + caseSize, y + caseSize); // Mur sud
                }
                if (c.isWallW()) {
                    drawWall(x, y, x, y + caseSize); // Mur ouest
                }
                if (c.isWallE()) {
                    drawWall(x + caseSize, y, x + caseSize, y + caseSize); // Mur est
                }
                addItem(c);
            }
        }
        //Place la clé
        // On set up l'image de la clé à ramasser dans le menu a droite
        imageKey = new ImageView();
        imageKey.setImage(new Image("file:src/main/resources/"+controllerGame.getCurrentKey().getTexture()));
        imageKey.setFitWidth(35);
        imageKey.setFitHeight(35);
        imageKey.setX(controllerGame.getXKey());
        imageKey.setY(controllerGame.getYKey());
        getChildren().add(imageKey);
        //Invisible tant que pas ramassée
        imageKey.setVisible(false);
        imageKey.toFront();

        // Dessine le joueur
        getChildren().add(player);
        // Initialise les mobs
        initMobs();
        //initBoss();

        this.setFocusTraversable(true);
        this.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            controllerGame.move(code);
        });

        //ajout du listener de la récupération de la clé
        //Ajout ecouteurs recupération clé
        controllerGame.getPlayer().addKeyListener(keyEvent -> {
            if (keyEvent.getHasKey()) {
                imageKey.setVisible(keyEvent.getHasKey());
            }
        });

        for (Door door : controllerGame.getDoors()) {
            door.addOpenDoorListener(event -> {
                Case c = grille.getCase(door.getY(), door.getX());
                itemsMap.get(c).get(0).setImage(new Image("file:src/main/resources/texture/porte_ouverte.png"));
                imageKey.setVisible(false);
            });
        }

        controllerGame.getPlayer().addLunettesListener(lunettesEvent -> {
            for (Map.Entry<Case, List<ViewItem>> entry : itemsMap.entrySet()) {
                Case key = entry.getKey();
                List<ViewItem> itemViews = entry.getValue();

                for (ViewItem itemView : itemViews) {
                    // Faites quelque chose avec chaque ViewItem
                    itemView.setVisible(!(lunettesEvent.isLunettes()));
                }
            }
        });

        //Ajout du drag and drop
        addDragAndDropToImageKey();
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        getChildren().add(line);
    }

    private void addItem(Case c) {
        List<ViewItem> itemViews = new ArrayList<>();
        for (Item item : c.getItems()) {
            item.setX(c.getX());
            item.setY(c.getY());
            ViewItem imageView = new ViewItem(item);
            imageView.setX(item.getX() * grille.getCaseSize());
            imageView.setY(item.getY() * grille.getCaseSize());
            getChildren().add(imageView);
            itemViews.add(imageView);
        }
        itemsMap.put(c, itemViews);
    }


    private void removeItem(Case c) {
        List<ViewItem> itemViews = itemsMap.get(c);
        if (itemViews != null) {
            for (ViewItem viewItem : itemViews) {
                getChildren().remove(viewItem);
            }
            itemsMap.remove(c);
        }
    }

    public void stopMobs(){
        for (ViewMob mob : mobs) {
            mob.getControllerMob().stopMovement();
        }
    }

    private void initMobs() {
        for (Mob mob : controllerGame.getMobs()) {
            ControllerMob controllerMob = new ControllerMob(mob, controllerGame.getModelJeu());
            ViewMob viewMob = new ViewMob(controllerMob);
            mob.setPositionListener(viewMob);
            mobs.add(viewMob);
            getChildren().add(viewMob);
            viewMob.toFront();
        }
    }
    public void stopBoss(){

        boss.getControllerBoss().stopMovement();

    }

    private void initBoss() {
        for (Mob mob : controllerGame.getMobs()) {
            ControllerBoss controllerBoss = new ControllerBoss( controllerGame.getModelJeu());
            ViewBoss viewboss = new ViewBoss(controllerBoss);
            controllerGame.getModelJeu().getBoss().setPositionListener(viewboss);

            getChildren().add(viewboss);
        }
    }

    @Override
    public void itemTriggered(ItemEvent e) {
        Case c = e.getCaseSource();
        removeItem(c);
    }

    private void addDragAndDropToImageKey() {
        imageKey.setOnMousePressed(event -> {
            isDraggingKey = true;
            event.consume();
        });

        imageKey.setOnMouseDragged(event -> {
            if (isDraggingKey) {
                imageKey.setX(event.getX() - imageKey.getFitWidth() / 2);
                imageKey.setY(event.getY() - imageKey.getFitHeight() / 2);
            }
            event.consume();
        });

        imageKey.setOnMouseReleased(event -> {
            if (isDraggingKey) {
                isDraggingKey = false;
                int x = controllerGame.mapXtoCaseX(event.getX());
                int y = controllerGame.mapYtoCaseY(event.getY());
                controllerGame.openDoor(x,y);
                imageKey.setX(controllerGame.getXKey());
                imageKey.setY(controllerGame.getYKey());
            }
            event.consume();
        });
    }
}
