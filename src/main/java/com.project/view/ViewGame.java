package com.project.view;

import com.project.controller.ControllerGame;
import com.project.controller.ControllerMob;
import com.project.controller.ControllerBoss;
import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.*;
import com.project.model.modelItems.Door;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ViewGame extends AnchorPane implements ItemListener {

    private ControllerGame controllerGame;
    private ViewPlayerWithHat player;
    private ArrayList<ViewMob> mobs = new ArrayList<>();
    private Grille grille;
    private Map<Case, List<ViewItem>> itemsMap;
    private ImageView imageKey;
    private boolean isDraggingKey = false;
    private ViewBoss boss;
    private List<Line> wallLines;

    public ViewGame(ControllerGame controllerGame) {
        itemsMap = new HashMap<>();
        wallLines = new ArrayList<>();
        this.controllerGame = controllerGame;
        this.player = new ViewPlayerWithHat(controllerGame);
        controllerGame.getPlayer().setInvicibilityListener(player);
        controllerGame.getPlayer().setPositionListener(player);

        imageKey = new ImageView();
        imageKey.setFitWidth(35);
        imageKey.setFitHeight(35);
        imageKey.setX(controllerGame.getXKey());
        imageKey.setY(controllerGame.getYKey());

        System.out.println("level : " + controllerGame.getLevel());
        updateBoard();
        getChildren().add(imageKey);
        getChildren().add(player);

        this.setFocusTraversable(true);
        this.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            controllerGame.move(code);
        });

        controllerGame.getPlayer().addKeyListener(keyEvent -> {
            if (keyEvent.getHasKey()) {
                imageKey.setVisible(keyEvent.getHasKey());
            }
        });

        controllerGame.getPlayer().addLunettesListener(lunettesEvent -> {
            for (Map.Entry<Case, List<ViewItem>> entry : itemsMap.entrySet()) {
                Case key = entry.getKey();
                List<ViewItem> itemViews = entry.getValue();

                for (ViewItem itemView : itemViews) {
                    itemView.setVisible(!(lunettesEvent.isLunettes()));
                }
            }
        });

        controllerGame.getModelJeu().addLevelListener(levelEvent -> {
            int level = levelEvent.getNew_level();
            if (level == 1 || level == 2 || level == 3) {
                TimelineManager.stopAllTimelines();
                TimelineManager.removeTimelines();
                showTransitionScreen();
                controllerGame.getModelJeu().generateMobs();
                controllerGame.getPlayer().resetPosition();
            }
        });

        addDragAndDropToImageKey();
    }

    private void showTransitionScreen() {
        AnchorPane transitionPane = new AnchorPane();
        transitionPane.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
        transitionPane.setOpacity(0.8);
        transitionPane.setPrefSize(this.getWidth(), this.getHeight());

        Label transitionLabel = new Label("Loading...");
        transitionLabel.setTextFill(Color.WHITE);
        transitionLabel.setStyle("-fx-font-size: 24px;");
        transitionLabel.setLayoutX(this.getWidth() / 2 - 50);
        transitionLabel.setLayoutY(this.getHeight() / 2 - 12);

        transitionPane.getChildren().add(transitionLabel);
        this.getChildren().add(transitionPane);

        // Add timeline to remove transition screen after delay
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> {
            this.getChildren().remove(transitionPane);
            updateBoard();
        }));
        timeline.play();
    }


    private void updateBoard() {
        clearWallLines();
        removeMobs();
        removeItems();
        this.grille = controllerGame.getGrilles().get(controllerGame.getLevel() - 1);
        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();
        int caseSize = grille.getCaseSize();

        this.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                Case c = grille.getGrille().get(i).get(j);
                c.addIemsListener(this);
                c.setX(j);
                c.setY(i);
                double x = j * caseSize;
                double y = i * caseSize;

                if (c.isWallN()) {
                    drawWall(x, y, x + caseSize, y);
                }
                if (c.isWallS()) {
                    drawWall(x, y + caseSize, x + caseSize, y + caseSize);
                }
                if (c.isWallW()) {
                    drawWall(x, y, x, y + caseSize);
                }
                if (c.isWallE()) {
                    drawWall(x + caseSize, y, x + caseSize, y + caseSize);
                }
                addItem(c);
            }
        }
        imageKey.setImage(new Image("file:src/main/resources/" + controllerGame.getCurrentKey().getTexture()));
        imageKey.setVisible(false);
        imageKey.toFront();
        initMobs();

        for (Door door : controllerGame.getDoors()) {
            door.addOpenDoorListener(event -> {
                Case c = grille.getCase(door.getY(), door.getX());
                itemsMap.get(c).get(0).setImage(new Image("file:src/main/resources/texture/porte_ouverte.png"));
                imageKey.setVisible(false);
            });
        }
        player.toFront();
    }

    private void removeItems() {
        for (Map.Entry<Case, List<ViewItem>> entry : itemsMap.entrySet()) {
            Case key = entry.getKey();
            List<ViewItem> itemViews = entry.getValue();

            for (ViewItem itemView : itemViews) {
                getChildren().remove(itemView);
            }
        }
        itemsMap.clear();
    }

    private void clearWallLines() {
        for (Line line : wallLines) {
            getChildren().remove(line);
        }
        wallLines.clear();
    }

    private void drawWall(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLUE);
        line.setStrokeWidth(2);
        wallLines.add(line);
        getChildren().add(line);
    }

    private void addItem(Case c) {
        List<ViewItem> itemViews = new ArrayList<>();
        for (Item item : c.getItems()) {
            item.setX(c.getX());
            item.setY(c.getY());
            ViewItem imageView = new ViewItem(item, controllerGame);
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

    public void stopMobs() {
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

    public void stopBoss() {
        boss.getControllerBoss().stopMovement();
    }

    private void removeMobs() {
        for (ViewMob mob : mobs) {
            getChildren().remove(mob);
        }
        mobs.clear();
    }

    private void initBoss() {
        for (Mob mob : controllerGame.getMobs()) {
            ControllerBoss controllerBoss = new ControllerBoss(controllerGame.getModelJeu());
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
                controllerGame.openDoor(x, y);
                imageKey.setX(controllerGame.getXKey());
                imageKey.setY(controllerGame.getYKey());
            }
            event.consume();
        });
    }
}
