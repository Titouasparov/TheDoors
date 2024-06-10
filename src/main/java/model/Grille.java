package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;
import java.util.Queue;


public class Grille {

    private ArrayList<ArrayList<Case>> grille;
    private int taille;
    enum Direction {
        N,
        S,
        E,
        W
    }

    public Grille(int n){
        this.taille = n;
        this.grille = new ArrayList<ArrayList<Case>>();

        // Generate a new grille of size n
        for (int i = 0; i < n; i++) {
            ArrayList<Case> row = new ArrayList<Case>();
            for (int j = 0; j < n; j++) {
                row.add(new Case());
            }
            grille.add(row);
        }
    }

    public void buildGrille() {
        //Construction du tour
        for (int i = 0; i < taille; i++) {
            grille.get(0).get(i).setWallN(true);
            grille.get(taille - 1).get(i).setWallS(true);
            grille.get(i).get(0).setWallW(true);
            grille.get(i).get(taille - 1).setWallE(true);
        }
        //L'intérieur
        addCouloirH(8, 0, 1);
        addCouloirH(9, 0, 10);
        addCouloirV(7,9,1);
        addCouloirV(7,9,9);

        addLigneV(3, 3, 18);
        addAngleNW(2,12);
        addLigneH(4, 2, 13);
        addLigneV(2, 3, 12);
        addCouloirH(2,5,12);
        addCouloirH(2,5,15);
        addCouloirV(3, 2, 17);

        addLigneV(4, 2, 2);
        addAngleNW(2,3);
        addLigneH(4, 2, 4);
        addLigneV(2, 3, 3);
        addCouloirH(2,5,3);
        addCouloirH(2,5,6);
        addCouloirV(3, 2, 8);

        addAngleNW(8,2);
        addCouloirH(6,8,3);
        addCouloirV(5,9,2);
        addCouloirH(6,11,3);
        addCouloirV(8,9,5);
        addLigneV(6, 10, 1);
        addLigneV(7, 2, 1);
        addCouloirH(18,16,1);
        addCouloirV(1,14,2);
        addCouloirH(14,14,1);
        addCouloirV(7,6,12);
        addLigneV(8,2,11);
        addAngleNW(7,14);
        addAngleNW(8,15);
        addLigneH(2,8,16);
        addLigneH(4,7,15);
        addCouloirV(9,7,18);
        addCouloirH(5,10,13);
        addCouloirV(7,8,14);
        addCouloirV(2,8,16);
        addCouloirV(9,11,16);
        addCouloirH(3,13,15);
        addLigneV(4,2,19);
        addAngleSW(18,11);
        addCouloirH(5,18,12);
        addCouloirH(5,17,2);
        addLigneH(2,18,8);
        addLigneV(1,18,7);
        addLigneH(2,19,8);
        addLigneV(1,7,8);
        addLigneH(6,7,2);
        addLigneH(1,13,11);
        addLigneV(2,11,11);
        addLigneH(5,19,2);
        addCouloirV(4,16,1);
        addCouloirV(7,12,7);
        addCouloirH(6,10,3);
        addCouloirH(5,3,12);
        addCouloirH(5,3,3);
        addCouloirV(4,2,14);
        addCouloirV(3,2,5);
        addCouloirV(9,2,10);
        addCouloirV(8,2,9);

        //Suppression des murs
        for (int i = 1; i < taille-1; i++) {
            for (int j = 1; j < taille-1; j++){
                Random random = new Random();
                if (random.nextBoolean()){
                    if (random.nextBoolean()){
                        delMur(j,i,Direction.S);
                    }
                    else{
                        delMur(j,i,Direction.E);
                    }
                }
            }
        }
        //rendre toutes les cellules accessibles
        rendreAccessible();
        for (int i = 0; i < taille; i++){
            for (int j = 0; j < taille; j++){
                System.out.println(String.format("%d,%d : ,%b \n",i,j,isAccessible(i,j)));
            }
        }
    }

    public int getTaille() {
        return taille;
    }

    public ArrayList<ArrayList<Case>> getGrille() {
        return grille;
    }

    private void addCouloirH(int n, int x, int y){
        for (int i=0; i<n; i++){
            addMur(x, y+i, Direction.S);
            addMur(x, y+i, Direction.N);
        }
    }
    private void addCouloirV(int n, int x, int y){
        for (int i=0; i<n; i++){
            addMur(x+i, y, Direction.E);
            addMur(x+i, y, Direction.W);
        }
    }

    private void addLigneH(int n, int x, int y){
        for (int i=0; i<n; i++){
            addMur(x, y+i, Direction.N);
        }
    }

    private void addLigneV(int n, int x, int y){
        for (int i=0; i<n; i++){
            addMur(x+i, y, Direction.W);
        }
    }

    private void addAngleNW(int x, int y){
        addMur(x, y, Direction.W);
        addMur(x, y, Direction.N);
    }

    private void addAngleSW(int x, int y){
        addMur(x, y, Direction.W);
        addMur(x, y, Direction.S);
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
                if (x<taille-1){
                    grille.get(x+1).get(y).setWallN(true);
                }
                break;
            case E:
                grille.get(x).get(y).setWallE(true);
                if (y<taille-1){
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
                if (x<taille-1){
                    grille.get(x+1).get(y).setWallN(false);
                }
                break;
            case E:
                grille.get(x).get(y).setWallE(false);
                if (y<taille-1){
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
        boolean[][] visited = new boolean[taille][taille];
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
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
            if (currentX < taille - 1) {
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
            if (currentY < taille - 1) {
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
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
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
        for (int i = 0; i < taille; i++){
            for (int j = 0; j < taille; j++){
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

}
