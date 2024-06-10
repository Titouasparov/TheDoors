package model;

import java.util.ArrayList;
import java.util.Random;

public class Grille {

    private ArrayList<ArrayList<Case>> grille;
    private int taille;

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

    public void buildGrille(){
Random rand = new Random();
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                Case c = grille.get(i).get(j);
                if (i == 0) {
                    c.setWallN(true);
                }
                if (i == taille - 1) {
                    c.setWallS(true);
                }
                if (j == 0) {
                    c.setWallW(true);
                }
                if (j == taille - 1) {
                    c.setWallE(true);
                }
                if (rand.nextInt(2) == 0) {
                    c.setWallN(true);
                }
                if (rand.nextInt(2) == 0) {
                    c.setWallS(true);
                }
                if (rand.nextInt(2) == 0) {
                    c.setWallW(true);
                }
                if (rand.nextInt(2) == 0) {
                    c.setWallE(true);
                }
            }
        }

    }

    public int getTaille() {
        return taille;
    }

    public ArrayList<ArrayList<Case>> getGrille() {
        return grille;
    }
}
