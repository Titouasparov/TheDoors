package com.project.model;

import java.util.ArrayList;

public class Jeu {
    private ArrayList<Grille> grilles;
    private Player player;
    private ArrayList<Mob> mobs;
    private int secondsElapsed;
    private int level;

    public Jeu(ArrayList<Grille> grilles, Player player, ArrayList<Mob> mobs) {
        this.grilles = grilles;
        this.player = player;
        this.mobs = mobs;
        this.secondsElapsed = 0;
        this.level = 1;
    }

    public void updateTimer() {
        secondsElapsed++;
    }

    public String getTime() {
        int minutes = secondsElapsed / 60;
        int seconds = secondsElapsed % 60;
        return minutes + ":" + (seconds < 10 ? "0" : "") + seconds;
    }

    public int getLevel(){
        return level;
    }

    public ArrayList<Grille> getGrilles() {
        return grilles;
    }

    public Player getPlayer() {
        return player;
    }
    public ArrayList<Mob> getMobs() {
        return mobs;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
