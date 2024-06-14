package com.project.model;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;
import java.util.Queue;


public class Grille {

    private ArrayList<ArrayList<Case>> grille;
    private int nbLignes;
    private int nbColonnes;
    private int caseSize;
    private boolean areItemsVisible;

    public enum Direction {
        N,
        S,
        E,
        W
    }

    public Grille(int l, int c,int s){
        this.nbLignes = l;
        this.nbColonnes = c;
        this.grille = new ArrayList<ArrayList<Case>>();
        this.caseSize = s;

        // Generate a new grille of size n
        for (int i = 0; i < nbLignes; i++) {
            ArrayList<Case> row = new ArrayList<Case>();
            for (int j = 0; j < nbColonnes; j++) {
                row.add(new Case());
            }
            grille.add(row);
        }
        buildGrille();
    }

    public void buildGrille() {
        generateRandomWalls();

        //Suppression des murs
        for (int i = 1; i < nbLignes-1; i++) {
            for (int j = 1; j < nbColonnes-1; j++){
                Random random = new Random();
                if (random.nextInt(10)>=8){
                        delMur(i,j,Direction.S);
                        delMur(i,j,Direction.N);
                    }
                if(random.nextInt(10)>=8){
                    delMur(i,j,Direction.E);
                    delMur(i,j,Direction.W);
                }
            }
        }
        //rendre toutes les cellules accessibles
        rendreAccessible();
        //Construction du tour
        for (int i = 0; i < nbLignes; i++) {
            grille.get(i).get(0).setWallW(true);
            grille.get(i).get(nbColonnes - 1).setWallE(true);
        }
        for (int i = 0; i < nbColonnes; i++) {
            grille.get(0).get(i).setWallN(true);
            grille.get(nbLignes - 1).get(i).setWallS(true);

        }
    }


    public int getCaseSize() {
        return caseSize;
    }

    public int getNbLignes() {
        return nbLignes;
    }

    public int getNbColonnes() {
        return nbColonnes;
    }

    public ArrayList<ArrayList<Case>> getGrille() {
        return grille;
    }

    private void addMur(int x, int y,Direction d){
        switch (d){
            case N:
                grille.get(x).get(y).setWallN(true);
                if (x>0){
                    grille.get(x-1).get(y).setWallS(true);
                }
                break;
            case S:
                grille.get(x).get(y).setWallS(true);
                if (x<nbLignes-1){
                    grille.get(x+1).get(y).setWallN(true);
                }
                break;
            case E:
                grille.get(x).get(y).setWallE(true);
                if (y<nbColonnes-1){
                    grille.get(x).get(y+1).setWallW(true);
                }
                break;
            case W:
                grille.get(x).get(y).setWallW(true);
                if (y>0){
                    grille.get(x).get(y-1).setWallE(true);
                }
                break;
        }
    }

    private void delMur(int x,int y, Direction d){
        switch (d){
            case N:
                grille.get(x).get(y).setWallN(false);
                if (x>0){
                    grille.get(x-1).get(y).setWallS(false);
                }
                break;
            case S:
                grille.get(x).get(y).setWallS(false);
                if (x<nbLignes-1){
                    grille.get(x+1).get(y).setWallN(false);
                }
                break;
            case E:
                grille.get(x).get(y).setWallE(false);
                if (y<nbColonnes-1){
                    grille.get(x).get(y+1).setWallW(false);
                }
                break;
            case W:
                grille.get(x).get(y).setWallW(false);
                if (y>0){
                    grille.get(x).get(y-1).setWallE(false);
                }
                break;
        }
    }


    private boolean isAccessible(int targetX, int targetY) {
        boolean[][] visited = new boolean[nbLignes][nbColonnes];
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                visited[i][j] = false;
            }
        }
        Queue<Case> queue = new LinkedList<>();
        queue.add(grille.get(0).get(0));
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            Case c = queue.poll();
            int currentX = getCoordinates(c)[0];
            int currentY = getCoordinates(c)[1];

            // Vérifie si on a atteint la cellule cible
            if (currentX == targetX && currentY == targetY) {
                return true;
            }

            if (currentX > 0) {
                if (!c.isWallN() && !visited[currentX-1][currentY]) {
                    queue.add(grille.get(currentX-1).get(currentY));
                    visited[currentX-1][currentY] = true;
                }
            }
            if (currentX < nbLignes - 1) {
                if (!c.isWallS() && !visited[currentX + 1][currentY]) {
                    queue.add(grille.get(currentX + 1).get(currentY));
                    visited[currentX + 1][currentY] = true;
                }
            }
            if (currentY > 0) {
                if (!c.isWallW() && !visited[currentX][currentY - 1]) {
                    queue.add(grille.get(currentX).get(currentY - 1));
                    visited[currentX][currentY - 1] = true;
                }
            }
            if (currentY < nbColonnes - 1) {
                if (!c.isWallE() && !visited[currentX][currentY + 1]) {
                    queue.add(grille.get(currentX).get(currentY + 1));
                    visited[currentX][currentY + 1] = true;
                }
            }
        }

        // Si on a épuisé la queue sans atteindre la cellule cible, elle n'est pas accessible
        return false;
    }


    private int[] getCoordinates(Case c){
        int[] coordinates = new int[2];
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                if (grille.get(i).get(j) == c) {
                    coordinates[0] = i;
                    coordinates[1] = j;
                    return coordinates;
                }
            }
        }
        return null;
    }


    private void rendreAccessible(){
        for (int i = 0; i < nbLignes; i++){
            for (int j = 0; j < nbColonnes; j++){
                while (!isAccessible(i,j)){
                    Random random = new Random();
                    if (random.nextBoolean()){
                        if (random.nextBoolean()){
                            delMur(i,j,Direction.S);
                            delMur(i,j,Direction.N);
                        }
                        else{
                            delMur(i,j,Direction.E);
                            delMur(i,j,Direction.W);
                        }
                    }
                }
            }
        }
    }

    private void generateRandomWalls() {
        Random random = new Random();

        // Parcours de chaque cellule de la grille
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                Case currentCase = grille.get(i).get(j);

                // Génération aléatoire des murs pour chaque direction
                if (random.nextBoolean()) {
                    addMur(i, j, Direction.N);
                }
                if (random.nextBoolean()) {
                    addMur(i, j, Direction.S);
                }
                if (random.nextBoolean()) {
                    addMur(i, j, Direction.E);
                }
                if (random.nextBoolean()) {
                    addMur(i, j, Direction.W);
                }
            }
        }
    }

    public Case getCase(int x, int y){
        return grille.get(x).get(y);
    }

}

