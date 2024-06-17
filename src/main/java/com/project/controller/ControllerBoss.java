package com.project.controller;

import com.project.model.*;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.*;

/**
 * La classe ControllerBoss est responsable de contrôler le mouvement du Boss dans le jeu.
 * Elle utilise une Timeline pour gérer les mouvements du Boss et calcule les chemins vers le joueur.
 */
public class ControllerBoss {
    private final Boss boss;
    private final Timeline timeline;
    private final Jeu modelJeu;
    private List<Entity.Direction> currentPath; // Chemin actuel vers le joueur
    private int currentPathIndex; // Index de la prochaine direction dans currentPath
    private int stepsToNextCell; // Nombre de frames restantes pour atteindre la prochaine case

    /**
     * Constructeur de la classe ControllerBoss.
     * Initialise le Boss, le modèle du jeu et la Timeline pour contrôler le Boss.
     *
     * @param modelJeu Le modèle du jeu.
     */
    public ControllerBoss(Jeu modelJeu) {
        this.boss = modelJeu.getBoss();
        this.modelJeu = modelJeu;

        // Création de la Timeline avec un KeyFrame
        timeline = new Timeline(new KeyFrame(Duration.ZERO, _ -> moveBoss()),
                new KeyFrame(Duration.millis(boss.getSpeed()))); // Ajuster la vitesse si nécessaire
        timeline.setCycleCount(Animation.INDEFINITE); // Pour une répétition indéfinie
        TimelineManager.addTimeline(timeline);

        // Initialisation des chemins
        currentPath = new ArrayList<>();
        currentPathIndex = 0;
        stepsToNextCell = 0;
    }

    /**
     * Méthode pour démarrer le mouvement du Boss.
     */
    public void startMovement() {
        timeline.playFromStart();
    }

    /**
     * Méthode pour arrêter le mouvement du Boss.
     */
    public void stopMovement() {
        timeline.stop();
    }

    /**
     * Méthode privée pour gérer le mouvement du Boss à chaque frame de la Timeline.
     */
    private void moveBoss() {
        if (currentPath.isEmpty() || currentPathIndex >= currentPath.size()) {
            // Calculer tous les chemins possibles vers le joueur
            List<List<Entity.Direction>> allPaths = findAllPathsToPlayer();
            if (!allPaths.isEmpty()) {
                // Choix du premier chemin trouvé pour se déplacer case par case
                currentPath = allPaths.get(0);
                currentPathIndex = 0;
                stepsToNextCell = 0;
            } else {
                // Aucun chemin trouvé, le Boss reste immobile ou effectue une autre action
                return;
            }
        }

        if (stepsToNextCell <= 0 && currentPathIndex < currentPath.size()) {
            // Si stepsToNextCell est <= 0, il faut avancer d'une case dans la direction suivante
            Entity.Direction currentDirection = currentPath.get(currentPathIndex);
            if (isValidMove(boss.getX(), boss.getY(), currentDirection)) {
                // Mettre à jour la position du Boss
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
                // Si le mouvement n'est pas valide (par exemple, le Boss est bloqué), réinitialiser le chemin
                currentPath.clear();
                currentPathIndex = 0;
                stepsToNextCell = 0;
            }
        } else if (stepsToNextCell > 0) {
            // Décrémenter stepsToNextCell jusqu'à atteindre zéro
            stepsToNextCell--;
        }
    }

    /**
     * Méthode privée pour trouver tous les chemins possibles vers le joueur.
     *
     * @return Une liste de listes de directions représentant les chemins possibles vers le joueur.
     */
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
                    path.add(0, getDirection(currentNode.parent, currentNode));
                    currentNode = currentNode.parent;
                }
                allPaths.add(path);
            }
        }

        return allPaths;
    }

    /**
     * Méthode privée pour calculer l'heuristique (distance de Manhattan) entre une position et le joueur.
     *
     * @param x La coordonnée x de la position.
     * @param y La coordonnée y de la position.
     * @return La distance heuristique jusqu'au joueur.
     */
    private int calculateHeuristic(int x, int y) {
        return Math.abs(x - modelJeu.getPlayer().getX()) + Math.abs(y - modelJeu.getPlayer().getY());
    }

    /**
     * Méthode privée pour obtenir les nouvelles coordonnées après un mouvement dans une direction donnée.
     *
     * @param x La coordonnée x actuelle.
     * @param y La coordonnée y actuelle.
     * @param direction La direction du mouvement.
     * @return Un tableau de deux entiers représentant les nouvelles coordonnées.
     */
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

    /**
     * Méthode privée pour obtenir la direction entre deux nœuds.
     *
     * @param from Le nœud de départ.
     * @param to Le nœud d'arrivée.
     * @return La direction entre les deux nœuds.
     */
    private Entity.Direction getDirection(Node from, Node to) {
        if (to.x > from.x) return Entity.Direction.RIGHT;
        if (to.x < from.x) return Entity.Direction.LEFT;
        if (to.y > from.y) return Entity.Direction.DOWN;
        if (to.y < from.y) return Entity.Direction.UP;
        return null;
    }

    /**
     * Méthode privée pour vérifier si un mouvement dans une direction donnée est valide.
     *
     * @param x La coordonnée x actuelle.
     * @param y La coordonnée y actuelle.
     * @param direction La direction du mouvement.
     * @return true si le mouvement est valide, sinon false.
     */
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

    /**
     * Méthode privée pour vérifier si une position correspond à celle du joueur.
     *
     * @param x La coordonnée x de la position.
     * @param y La coordonnée y de la position.
     * @return true si la position correspond à celle du joueur, sinon false.
     */
    private boolean isPlayer(int x, int y) {
        return modelJeu.getPlayer().getX() == x && modelJeu.getPlayer().getY() == y;
    }

    /**
     * Classe interne représentant un nœud dans le calcul de chemin.
     */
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

    /**
     * Méthode pour obtenir le Boss.
     *
     * @return Le Boss du modèle du jeu.
     */
    public Boss getBoss() {
        return modelJeu.getBoss();
    }

    /**
     * Méthode pour obtenir la grille actuelle.
     *
     * @return La grille du niveau actuel du modèle du jeu.
     */
    public Grille getGrille() {
        return modelJeu.getGrilles().get(modelJeu.getLevel() - 1);
    }
}
