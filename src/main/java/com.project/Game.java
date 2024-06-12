package com.project;

import com.project.event.HealthListener;
import com.project.model.Grille;
import com.project.model.Jeu;
import com.project.model.Mob;
import com.project.model.Player;
import com.project.model.modelItems.Door;

import java.util.ArrayList;
import java.util.Random;

public class Game {
    private static Jeu game;
    

    public static Jeu makeGame() {
        //Création des grilles
        Grille niv1 = new Grille(20, 26,35);
        Grille niv2 = new Grille(20, 26,35);
        Grille niv3 = new Grille(20, 26,35);
        ArrayList<Grille> grilles = new ArrayList<>();
        grilles.add(niv1);
        grilles.add(niv2);
        grilles.add(niv3);

        // Création du joueur
        Player player = new Player(0,0, 100,"texture/shrek.png" );

        // Création des portes
        Random random = new Random();
        for (Grille grille : grilles) {
            Door door1 = new Door("texture/porte_bleue_1.png",true);
            Door door2 = new Door("texture/porte_rouge.png",true);
            Door door3 = new Door("texture/porte_violette_1.png",true);
            int x1 = random.nextInt(15,19);
            int y1 = random.nextInt(0,5);
            int x2 = random.nextInt(15,19);
            int y2 = random.nextInt(20,26);
            int x3 = random.nextInt(0,4);
            int y3 = random.nextInt(20,26);
            grille.getCase(x1,y1).getItems().add(door1);
            grille.getCase(x2,y2).getItems().add(door2);
            grille.getCase(x3,y3).getItems().add(door3);
        }

        Jeu game = new Jeu(grilles, player);
        return game;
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
