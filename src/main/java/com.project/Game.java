package com.project;

import com.project.model.Grille;
import com.project.model.Jeu;
import com.project.model.Mob;
import com.project.model.Player;

import java.util.ArrayList;

public class Game {
    private Jeu game;
    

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
    
    private void addDoors(){
        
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
