package com.project.model;

import com.project.event.LevelEvent;
import com.project.event.LevelListener;

import java.util.ArrayList;

public class Jeu {
    private ArrayList<Grille> grilles;
    private Player player;
    private ArrayList<Mob> mobs;
    private int secondsElapsed;
    private int level;
    private Difficulty difficulty;
    private ArrayList<LevelListener> levelListeners;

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
        this.levelListeners = new ArrayList<>();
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
    public void setLevel(int level){
        if (level >=0 && level <= 3){
            for (LevelListener listener : levelListeners) {
                listener.levelChanged(new LevelEvent(this, this.level, level));
            }
            this.level = level;
        }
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

    public void addLevelListener(LevelListener listener) {
        levelListeners.add(listener);
    }
}
