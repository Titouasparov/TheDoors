package com.project.controller;

import com.project.model.*;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.*;

public class ControllerBoss {
    private final Boss boss;
    private final Timeline timeline;
    private final Jeu modelJeu;
    private List<Entity.Direction> currentPath; // Chemin actuel vers le joueur
    private int currentPathIndex; // Index de la prochaine direction dans currentPath
    private int stepsToNextCell; // Nombre de frames restantes pour atteindre la prochaine case

    public ControllerBoss(Jeu modelJeu) {
        this.boss = modelJeu.getBoss();
        this.modelJeu = modelJeu;

        // Création de la Timeline avec un KeyFrame
        timeline = new Timeline(new KeyFrame(Duration.ZERO, _ -> moveBoss()),
                new KeyFrame(Duration.millis(boss.getSpeed() ))); // Ajuster la vitesse si nécessaire
        timeline.setCycleCount(Animation.INDEFINITE); // Pour une répétition indéfinie
        TimelineManager.addTimeline(timeline);

        // Initialisation des chemins
        currentPath = new ArrayList<>();
        currentPathIndex = 0;
        stepsToNextCell = 0;
    }

    // Méthode pour démarrer le mouvement du boss
    public void startMovement() {
        timeline.playFromStart();
    }

    // Méthode pour arrêter le mouvement du boss
    public void stopMovement() {
        timeline.stop();
    }

    private void moveBoss() {
        if (currentPath.isEmpty() || currentPathIndex >= currentPath.size()) {
            // Calculer tous les chemins possibles vers le joueur
            List<List<Entity.Direction>> allPaths = findAllPathsToPlayer();
            if (!allPaths.isEmpty()) {
                // Choix du premier chemin trouvé pour se déplacer case par case
                currentPath = allPaths.getFirst();
                currentPathIndex = 0;
                stepsToNextCell = 0;
            } else {
                // Aucun chemin trouvé, le boss reste immobile ou effectue une autre action
                return;
            }
        }

        if (stepsToNextCell <= 0 && currentPathIndex < currentPath.size()) {
            // Si stepsToNextCell est <= 0, il faut avancer d'une case dans la direction suivante
            Entity.Direction currentDirection = currentPath.get(currentPathIndex);
            if (isValidMove(boss.getX(), boss.getY(), currentDirection)) {
                // Mettre à jour la position du boss
                boss.move(currentDirection);
                int newx = boss.getX();
                int newy = boss.getY();
                if (isPlayer(newx, newy)) {
                    modelJeu.getPlayer().retirerVie();
                }

                // Passer à la prochaine direction dans le chemin
                currentPathIndex++;
                stepsToNextCell = 1; // Une seule case par frame
            } else {
                // Si le mouvement n'est pas valide (par exemple, le boss est bloqué), réinitialiser le chemin
                currentPath.clear();
                currentPathIndex = 0;
                stepsToNextCell = 0;
            }
        } else if (stepsToNextCell > 0) {
            // Décrémenter stepsToNextCell jusqu'à atteindre zéro
            stepsToNextCell--;
        }
    }

    private List<List<Entity.Direction>> findAllPathsToPlayer() {
        List<List<Entity.Direction>> allPaths = new ArrayList<>();
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingInt(n -> n.f));
        Map<String, Node> allNodes = new HashMap<>();

        Node startNode = new Node(boss.getX(), boss.getY(), null, 0, calculateHeuristic(boss.getX(), boss.getY()));
        openList.add(startNode);
        allNodes.put(startNode.getKey(), startNode);

        Node targetNode = null;

        while (!openList.isEmpty()) {
            Node currentNode = openList.poll();
            if (currentNode.x == modelJeu.getPlayer().getX() && currentNode.y == modelJeu.getPlayer().getY()) {
                targetNode = currentNode;
                break;
            }

            for (Entity.Direction direction : Entity.Direction.values()) {
                int[] newCoordinates = getNewCoordinates(currentNode.x, currentNode.y, direction);
                int newX = newCoordinates[0];
                int newY = newCoordinates[1];
                if (isValidMove(currentNode.x, currentNode.y, direction)) {
                    int newG = currentNode.g + 1;
                    String key = Node.generateKey(newX, newY);
                    Node neighborNode = allNodes.get(key);
                    if (neighborNode == null) {
                        neighborNode = new Node(newX, newY, currentNode, newG, calculateHeuristic(newX, newY));
                        allNodes.put(key, neighborNode);
                        openList.add(neighborNode);
                    } else if (newG < neighborNode.g) {
                        neighborNode.g = newG;
                        neighborNode.parent = currentNode;
                        neighborNode.f = newG + neighborNode.h;
                        openList.remove(neighborNode);
                        openList.add(neighborNode);
                    }
                }
            }
        }

        if (targetNode != null) {
            Node currentNode = targetNode;
            while (currentNode.parent != null) {
                List<Entity.Direction> path = new ArrayList<>();
                while (currentNode.parent != null) {
                    path.addFirst(getDirection(currentNode.parent, currentNode));
                    currentNode = currentNode.parent;
                }
                allPaths.add(path);
            }
        }

        return allPaths;
    }

    private int calculateHeuristic(int x, int y) {
        return Math.abs(x - modelJeu.getPlayer().getX()) + Math.abs(y - modelJeu.getPlayer().getY());
    }

    private int[] getNewCoordinates(int x, int y, Entity.Direction direction) {
        int[] newCoordinates = { x, y };
        switch (direction) {
            case UP:
                newCoordinates[1]--;
                break;
            case DOWN:
                newCoordinates[1]++;
                break;
            case LEFT:
                newCoordinates[0]--;
                break;
            case RIGHT:
                newCoordinates[0]++;
                break;
        }
        return newCoordinates;
    }

    private Entity.Direction getDirection(Node from, Node to) {
        if (to.x > from.x) return Entity.Direction.RIGHT;
        if (to.x < from.x) return Entity.Direction.LEFT;
        if (to.y > from.y) return Entity.Direction.DOWN;
        if (to.y < from.y) return Entity.Direction.UP;
        return null;
    }

    private boolean isValidMove(int x, int y, Entity.Direction direction) {
        if (x < 0 || x >= getGrille().getNbColonnes() || y < 0 || y >= getGrille().getNbLignes()) {
            return false;
        }
        Case currentCase = getGrille().getCase(y, x);

        switch (direction) {
            case UP:
                return !currentCase.isWallN();
            case DOWN:
                return !currentCase.isWallS();
            case LEFT:
                return !currentCase.isWallW();
            case RIGHT:
                return !currentCase.isWallE();
            default:
                return false;
        }
    }

    private boolean isPlayer(int x, int y) {
        return modelJeu.getPlayer().getX() == x && modelJeu.getPlayer().getY() == y;
    }

    private static class Node {
        int x, y;
        Node parent;
        int g, h, f;

        Node(int x, int y, Node parent, int g, int h) {
            this.x = x;
            this.y = y;
            this.parent = parent;
            this.g = g;
            this.h = h;
            this.f = g + h;
        }

        String getKey() {
            return x + "," + y;
        }

        static String generateKey(int x, int y) {
            return x + "," + y;
        }
    }

    public Boss getBoss() {
        return modelJeu.getBoss();
    }

    public Grille getGrille() {
        return modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
    }
}

