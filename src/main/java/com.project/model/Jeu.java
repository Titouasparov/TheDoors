package com.project.model;

import java.util.ArrayList;

public class Jeu {
    private ArrayList<Grille> grilles;
    private Player player;
    private ArrayList<Mob> mobs;
    private int secondsElapsed;
    private int level;
    private Difficulty difficulty;

    public void setMobs(ArrayList<Mob> mobs) {
        this.mobs = mobs;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public enum Difficulty {
        EASY, MEDIUM, HARD
    }

    public Jeu(ArrayList<Grille> grilles, Player player) {
        this.grilles = grilles;
        this.player = player;
        this.mobs = new ArrayList<>();
        this.secondsElapsed = 0;
        this.level = 1;
        this.difficulty = Difficulty.EASY;
    }
    public Jeu() {
        this.mobs = new ArrayList<>();
        this.secondsElapsed = 0;
        this.level = 1;
        this.difficulty = Difficulty.EASY;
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

    public void setGrilles(ArrayList<Grille> grilles) {
        this.grilles = grilles;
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
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }
}
