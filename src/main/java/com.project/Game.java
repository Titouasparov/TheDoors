package com.project;

import com.project.event.HealthListener;
import com.project.model.*;
import com.project.model.modelItems.*;

import java.util.ArrayList;
import java.util.Random;

public class Game {
    private static Jeu game;
    

    public static Jeu makeGame() {
        Jeu game = new Jeu();
        createGrille(game);
        createPlayer(game);
        createPortes(game);
        createPortails(game);
        createKey(game);
        /*// Création des clés
        for (Grille grille : grilles) {
            Key key = null;
            switch (random.nextInt(3)) {
                case 0 -> key = new KeyBlue(true);
                case 1 -> key = new KeyPurple(true);
                case 2 -> key = new KeyRed(true);
            }
            int x = random.nextInt();
            int y = random.nextInt(26);
            grille.getCase(x, y).getItems().add(key);
        }*/

        return game;
    }

    public static void createGrille(Jeu game) {
        //Création des grilles
        Grille niv1 = new Grille(20, 26, 35);
        Grille niv2 = new Grille(20, 26, 35);
        Grille niv3 = new Grille(20, 26, 35);
        ArrayList<Grille> grilles = new ArrayList<>();
        grilles.add(niv1);
        grilles.add(niv2);
        grilles.add(niv3);
        game.setGrilles(grilles);
    }
    public static void createPlayer(Jeu game) {
        // Création du joueur

        Player player = new Player(0, 0, 3, "texture/shrek.png");
        game.setPlayer(player);
    }
    public static void createPortes(Jeu game) {
        // Création des portes
        Random random = new Random();
        ArrayList<Grille> grilles = game.getGrilles();
        for (Grille grille : grilles) {
            DoorBlue door1 = new DoorBlue(true);
            DoorPurple door2 = new DoorPurple(true);
            DoorRed door3 = new DoorRed(true);
            int x1 = random.nextInt(15, 19);
            int y1 = random.nextInt(0, 5);
            int x2 = random.nextInt(15, 19);
            int y2 = random.nextInt(20, 26);
            int x3 = random.nextInt(0, 4);
            int y3 = random.nextInt(20, 26);
            grille.getCase(x1, y1).getItems().add(door1);
            grille.getCase(x2, y2).getItems().add(door2);
            grille.getCase(x3, y3).getItems().add(door3);
        }
    }
    public static void createPortails(Jeu game) {
        // Création des portails
        Random random1 = new Random();
        ArrayList<Grille> grilles = game.getGrilles();
        boolean nord = random1.nextBoolean();
        for (Grille grille : grilles) {
            Portal portal1 = new Portal( true);
            Portal portal2 = new Portal(true);
            portal1.setPortal2(portal2);
            portal2.setPortal2(portal1);
            if (nord) {
                int x1 = random1.nextInt(15, 20);
                int y1 = random1.nextInt(0, 24);
                int x2 = random1.nextInt(0, 5);
                int y2 = random1.nextInt(0, 24);
                grille.getCase(x1, y1).getItems().add(portal1);
                grille.getCase(x2, y2).getItems().add(portal2);
                portal1.setX(y1);
                portal1.setY(x1);
                portal2.setX(y2);
                portal2.setY(x2);
            } else {
                int x1 = random1.nextInt(0, 19);
                int y1 = random1.nextInt(0, 5);
                int x2 = random1.nextInt(0, 19);
                int y2 = random1.nextInt(21, 26);
                grille.getCase(x1, y1).getItems().add(portal1);
                grille.getCase(x2, y2).getItems().add(portal2);
                portal1.setX(y1);
                portal1.setY(x1);
                portal2.setX(y2);
                portal2.setY(x2);
            }

        }
    }

    public static void generateMobs(Jeu game){
        int nbMobs = 0;
        Jeu.Difficulty difficulty = game.getDifficulty();
        switch (difficulty) {
            case EASY -> nbMobs = 8;
            case MEDIUM -> nbMobs = 12;
            case HARD -> nbMobs = 16;
        };
        // Création des mobs
        ArrayList<Mob> mobs = new ArrayList<>();
        for (int i = 0; i < nbMobs; i++) {
            Mob mob = new Mob(0,0, 100, "texture/mob1.png",500,1);
            mob.setRandomPosition(1,19,1,19);
            for (int j = 0; i < mobs.size(); i++) {
                Mob mob2 = mobs.get(j);
                while (mob.distance(mob2) < 15 && mob.distance(game.getPlayer()) < 5) {
                    mob.setRandomPosition(1,19,1,19);
                    j=0;
                }
                j++;
            }
            mobs.add(mob);
        }
        game.setMobs(mobs);
    }
    public static void createKey(Jeu game) {
        // Création de lma clé
        Random random = new Random();
        int randomNumber = random.nextInt(3); // Génère un nombre entre 0 et 2 (inclus)

        ArrayList<Grille> grilles = game.getGrilles();
        for (Grille grille : grilles) {
            switch (randomNumber) {
                case 0->{
                    KeyBlue keyBlue = new KeyBlue(true);
                    int x1 = random.nextInt(0, 19);
                    int y1 = random.nextInt(0, 26);
                    grille.getCase(x1, y1).getItems().add(keyBlue);
                }
                case 1->{
                    KeyRed keyRed = new KeyRed(true);
                    int x1 = random.nextInt(0, 19);
                    int y1 = random.nextInt(0, 26);
                    grille.getCase(x1, y1).getItems().add(keyRed);
                }
                case 2->{
                    KeyPurple keyPurple = new KeyPurple(true);
                    int x1 = random.nextInt(0, 19);
                    int y1 = random.nextInt(0, 26);
                    grille.getCase(x1, y1).getItems().add(keyPurple);
                }
            }
        }
    }



    private void addShields(int n){
        for (int i = 0; i < n; i++) {
            //TODO
        }
    }
    
    private void addJacks(int n){
        
    }

    
    private void addKeys(){
        
    }
    private void addLife(int n){
        
    }
    private void addPortals(){
        
    }
    private void addSidedDoors(int n){
        
    }
}
