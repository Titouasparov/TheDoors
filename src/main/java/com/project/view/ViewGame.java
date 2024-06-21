package com.project.view;

import com.project.Main;
import com.project.audio.Media;
import com.project.controller.ControllerGame;
import com.project.controller.ControllerMenu;
import com.project.controller.ControllerMob;
import com.project.controller.ControllerBoss;
import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.*;
import com.project.model.modelItems.Door;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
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
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ViewGame est une classe représentant la vue principale du jeu.
 * Elle étend AnchorPane et implémente ItemListener pour gérer les événements d'items.
 */
public class ViewGame extends AnchorPane implements ItemListener {

    private final ControllerGame controllerGame; // Contrôleur principal du jeu
    private final ViewPlayerWithHat player; // Vue du joueur avec chapeau
    private final ArrayList<ImageView> mobs = new ArrayList<>(); // Liste des vues des mobs
    private Grille grille; // Grille actuelle du jeu
    private final Map<Case, List<ViewItem>> itemsMap; // Map associant les cases aux vues d'items
    private final ImageView imageKey; // ImageView pour afficher la clé
    private ViewBoss boss; // Vue du boss (s'il existe)
    private final List<Line> wallLines; // Liste des lignes de murs dessinées
    private Color wallColor = Color.BLUE; // Couleur des murs


    /**
     * Constructeur de la classe ViewGame.
     * Initialise la vue du jeu avec le ControllerGame fourni.
     *
     * @param controllerGame Le contrôleur principal du jeu.
     */
    public ViewGame(ControllerGame controllerGame) {
        // Définir une taille fixe pour l'AnchorPane
        this.setPrefSize(800, 600); // Ajustez ces valeurs en fonction de votre application
        this.setMaxSize(800, 600);
        this.setMinSize(800, 600);

        itemsMap = new HashMap<>();
        wallLines = new ArrayList<>();
        this.controllerGame = controllerGame;
        this.player = new ViewPlayerWithHat(controllerGame); // Initialise la vue du joueur avec chapeau
        controllerGame.getPlayer().setInvicibilityListener(player); // Ajoute le listener d'invincibilité au joueur
        controllerGame.getPlayer().setPositionListener(player); // Ajoute le listener de position au joueur
        controllerGame.getPlayer().addLunettesListener(player); // Ajoute le listener de lunettes au joueur

        imageKey = new ImageView();
        imageKey.setFitWidth(35); // Définit la largeur de l'image de la clé
        imageKey.setFitHeight(35); // Définit la hauteur de l'image de la clé
        imageKey.setX(controllerGame.getXKey()); // Définit la position initiale en X de l'image de la clé
        imageKey.setY(controllerGame.getYKey()); // Définit la position initiale en Y de l'image de la clé

        System.out.println("Niveau : " + controllerGame.getLevel());
        updateBoard(); // Met à jour le plateau de jeu initial
        getChildren().add(imageKey); // Ajoute l'image de la clé à la vue principale
        getChildren().add(player); // Ajoute la vue du joueur à la vue principale

        this.setFocusTraversable(true); // Permet à la vue d'obtenir le focus pour les événements clavier
        this.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            controllerGame.move(code); // Gère les déplacements du joueur selon la touche pressée
        });


        // Ajoute un écouteur pour la clé
        controllerGame.getPlayer().addKeyListener(keyEvent -> {
            if (keyEvent.getHasKey()) {
                Media.playKey();
                imageKey.setVisible(keyEvent.getHasKey());
            }
        });

        // Ajoute un écouteur pour les lunettes du joueur
        controllerGame.getPlayer().addLunettesListener(lunettesEvent -> {
            for (Map.Entry<Case, List<ViewItem>> entry : itemsMap.entrySet()) {
                List<ViewItem> itemViews = entry.getValue();
                for (ViewItem itemView : itemViews) {
                    itemView.setVisible(!(lunettesEvent.isLunettes()));
                }
            }
        });

        // Ajoute un écouteur pour le changement de niveau du jeu
        controllerGame.getModelJeu().addLevelListener(levelEvent -> {
            int level = levelEvent.getNew_level();
            if (level == 1 || level == 2 || level == 3) {
                TimelineManager.stopMovementTimeLines(); // Arrête toutes les timelines en cours
                TimelineManager.removeTimelines(); // Supprime toutes les timelines
                showTransitionScreen(); // Affiche l'écran de transition
                Media.playLvlUp(); // Joue le son de montée de niveau
                controllerGame.getModelJeu().generateMobs(); // Génère les mobs pour le nouveau niveau
                controllerGame.getPlayer().resetPosition(); // Réinitialise la position du joueur
            }
        });


        addDragAndDropToImageKey(); // Ajoute la fonctionnalité de drag-and-drop à l'image de la clé
    }

    /**
     * Affiche l'écran de transition entre les niveaux.
     * Cet écran est un fond noir semi-transparent avec un message "Loading...".
     */
    private void showTransitionScreen() {
        AnchorPane transitionPane = new AnchorPane();
        transitionPane.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
        transitionPane.setOpacity(0.8);
        transitionPane.setPrefSize(this.getWidth(), this.getHeight());

        Label transitionLabel = new Label("Chargement...");
        transitionLabel.setTextFill(Color.WHITE);
        transitionLabel.setStyle("-fx-font-size: 24px;");
        transitionLabel.setLayoutX(this.getWidth() / 2 - 50);
        transitionLabel.setLayoutY(this.getHeight() / 2 - 12);

        transitionPane.getChildren().add(transitionLabel);
        this.getChildren().add(transitionPane);

        // Ajoute une timeline pour supprimer l'écran de transition après un délai
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> {
            this.getChildren().remove(transitionPane);
            updateBoard(); // Met à jour le plateau de jeu après la transition
        }));
        timeline.play();
    }

    /**
     * Met à jour le plateau de jeu avec les nouvelles données du modèle.
     * Réinitialise les lignes de mur, les mobs, et les items sur le plateau.
     */
    private void updateBoard() {
        clearWallLines(); // Efface toutes les lignes de mur
        removeMobs(); // Supprime toutes les vues des mobs
        removeItems(); // Supprime toutes les vues des items
        this.grille = controllerGame.getGrilles().get(controllerGame.getLevel() - 1); // Récupère la grille actuelle
        int nbLignes = grille.getNbLignes();
        int nbColonnes = grille.getNbColonnes();
        int caseSize = grille.getCaseSize();

        this.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));

        // Parcours toutes les cases de la grille
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                Case c = grille.getGrille().get(i).get(j); // Récupère la case courante
                c.addIemsListener(this); // Ajoute cet objet comme écouteur des événements d'items
                c.setX(j); // Définit la position X de la case
                c.setY(i); // Définit la position Y de la case
                double x = j * caseSize;
                double y = i * caseSize;

                // Dessine les murs selon les propriétés de la case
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
                addItem(c); // Ajoute les items présents sur la case à la vue
            }
        }

        imageKey.setImage(new Image("file:src/main/resources/" + controllerGame.getCurrentKey().getTexture())); // Met à jour l'image de la clé
        imageKey.setVisible(false); // Cache l'image de la clé par défaut
        imageKey.toFront(); // Place l'image de la clé au premier plan

        initMobs(); // Initialise les vues des mobs sur le plateau

        // Ajoute un écouteur aux portes pour mettre à jour leur image lorsque la porte est ouverte
        for (Door door : controllerGame.getDoors()) {
            door.addOpenDoorListener(event -> {
                Case c = grille.getCase(door.getY(), door.getX());
                itemsMap.get(c).get(0).setImage(new Image("file:src/main/resources/texture/porte_ouverte.png"));
                imageKey.setVisible(false); // Cache l'image de la clé lorsque la porte est ouverte
            });
        }

        player.toFront(); // Place la vue du joueur au premier plan
    }

    /**
     * Supprime toutes les vues des items de la vue principale.
     */
    private void removeItems() {
        for (Map.Entry<Case, List<ViewItem>> entry : itemsMap.entrySet()) {
            List<ViewItem> itemViews = entry.getValue();
            for (ViewItem itemView : itemViews) {
                getChildren().remove(itemView);
            }
        }
        itemsMap.clear(); // Vide la map des items
    }

    /**
     * Efface toutes les lignes de mur de la vue principale.
     */
    private void clearWallLines() {
        for (Line line : wallLines) {
            getChildren().remove(line);
        }
        wallLines.clear(); // Vide la liste des lignes de mur
    }

    /**
     * Dessine une ligne de mur sur la vue principale.
     *
     * @param startX Coordonnée X de début de la ligne
     * @param startY Coordonnée Y de début de la ligne
     * @param endX   Coordonnée X de fin de la ligne
     * @param endY   Coordonnée Y de fin de la ligne
     */
    private void drawWall(double startX, double startY, double endX, double endY) {
        switch (controllerGame.getLevel()){
            case 1 -> wallColor = Color.BLUE;
            case 2 -> wallColor = Color.INDIGO;
            case 3 -> wallColor = Color.DARKRED;
        }
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(wallColor);
        line.setStrokeWidth(2);


        wallLines.add(line);
        getChildren().add(line);
    }

    /**
     * Ajoute les vues des items présents sur une case à la vue principale.
     *
     * @param c La case contenant les items à ajouter
     */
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

    /**
     * Supprime les vues des items présents sur une case de la vue principale.
     *
     * @param c La case contenant les items à supprimer
     */
    private void removeItem(Case c) {
        List<ViewItem> itemViews = itemsMap.get(c);
        if (itemViews != null) {
            for (ViewItem viewItem : itemViews) {
                getChildren().remove(viewItem);
            }
            itemsMap.remove(c);
        }
    }

    /**
     * Initialise les vues des mobs sur la vue principale.
     * Crée et ajoute les vues des mobs ou du boss à la vue principale en fonction du type de mob.
     */
    private void initMobs() {
        for (Mob mob : controllerGame.getMobs()) {
            if (mob instanceof Boss) { // Si le mob est un boss
                ControllerBoss controller = new ControllerBoss(controllerGame.getModelJeu());
                ViewBoss viewMob = new ViewBoss(controller);
                mob.setPositionListener(viewMob);
                mobs.add(viewMob);
                getChildren().add(viewMob);
                viewMob.toFront();
                boss = viewMob; // Définit le boss comme vue de boss actuel
            } else { // Si le mob est un mob normal
                ControllerMob controller = new ControllerMob(mob, controllerGame.getModelJeu());
                ViewMob viewMob = new ViewMob(controller);
                mob.setPositionListener(viewMob);
                mobs.add(viewMob);
                getChildren().add(viewMob);
                viewMob.toFront();
            }
        }
    }

    /**
     * Arrête le mouvement du boss.
     * Cette méthode est utilisée pour arrêter le mouvement du boss lors de certaines actions du jeu.
     */
    public void stopBoss() {
        boss.getControllerBoss().stopMovement();
    }

    /**
     * Supprime toutes les vues des mobs de la vue principale.
     */
    private void removeMobs() {
        for (ImageView mob : mobs) {
            getChildren().remove(mob);
        }
        mobs.clear(); // Vide la liste des vues des mobs
    }

    /**
     * Méthode de l'interface ItemListener.
     * Gère les événements lorsqu'un item est déclenché (utilisé).
     *
     * @param e L'événement d'item déclenché
     */
    @Override
    public void itemTriggered(ItemEvent e) {
        Case c = e.getCaseSource();
        removeItem(c); // Supprime les vues des items de la case où l'item a été utilisé
    }

    /**
     * Ajoute la fonctionnalité de drag-and-drop à l'image de la clé.
     * Permet à l'utilisateur de déplacer l'image de la clé sur l'écran et d'ouvrir la porte correspondante.
     */
    private void addDragAndDropToImageKey() {
        imageKey.setOnMouseDragged(event -> {
            imageKey.setX(event.getX() - imageKey.getFitWidth() / 2);
            imageKey.setY(event.getY() - imageKey.getFitHeight() / 2);
            event.consume();
        });

        imageKey.setOnMouseReleased(event -> {
            int x = controllerGame.mapXtoCaseX(event.getX());
            int y = controllerGame.mapYtoCaseY(event.getY());
            controllerGame.openDoor(x, y); // Ouvre la porte à la position de la souris
            imageKey.setX(controllerGame.getXKey()); // Replace l'image de la clé à sa position initiale
            imageKey.setY(controllerGame.getYKey()); // Replace l'image de la clé à sa position initiale
            event.consume();
        });
    }
}
