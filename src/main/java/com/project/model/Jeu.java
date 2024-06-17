package com.project.model;

import com.project.event.LevelEvent;
import com.project.event.LevelListener;
import com.project.event.VictoryEvent;
import com.project.event.VictoryListener;
import com.project.model.modelItems.*;

import java.util.ArrayList;
import java.util.Random;

public class Jeu {
    private ArrayList<Grille> grilles;
    private Player player;
    private ArrayList<Mob> mobs;
    private int secondsElapsed;
    private int level;
    private Difficulty difficulty;
    private ArrayList<LevelListener> levelListeners;
    private ArrayList<VictoryListener> victoryListeners;
    private ArrayList<Key> keys;
    private ArrayList<ArrayList<Door>> doors;
    private boolean victoire;
    private Boss boss;

    public void setMobs(ArrayList<Mob> mobs) {
        this.mobs = mobs;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public Key getKey() {
        return keys.get(this.level-1);
    }

    public ArrayList<Door> getDoors(int level) {
        return doors.get(level);
    }

    public void addVictoryListener(VictoryListener listener) {
        victoryListeners.add(listener);
    }

    public void removeVictoryListeners() {
        victoryListeners.clear();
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
        this.keys = new ArrayList<>();
        this.levelListeners = new ArrayList<>();
        this.doors = new ArrayList<>();
    }

    public Boss getBoss() {
        return boss;
    }

    public Jeu() {
        this.mobs = new ArrayList<>();
        this.secondsElapsed = 0;
        this.level = 1;
        this.difficulty = Difficulty.EASY;
        this.levelListeners = new ArrayList<>();
        this.keys = new ArrayList<>();
        this.doors = new ArrayList<>();
        this.victoire = false;
        this.victoryListeners = new ArrayList<>();
    }

    public void updateTimer() {
        secondsElapsed++;
    }

    public void setVictoire(boolean victoire){
        this.victoire = victoire;
        for (VictoryListener listener : victoryListeners) {
            listener.victory(new VictoryEvent(this, victoire));
        }
    }

    public boolean getVictoire(){
        return this.victoire;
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
            this.level = level;
            for (LevelListener listener : levelListeners) {
                listener.levelChanged(new LevelEvent(this, this.level, level));
            }
        }

    }
    public ArrayList<Grille> getGrilles() {
        return grilles;
    }
    public int getSecondsElapsed() {
        return secondsElapsed;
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


    public void init(){
        if(this.player == null){
            this.createPlayer();
        }
        this.createGrille();
        this.createPortes();
        this.createPortails();
        this.createKey();
        if (this.getDifficulty() != Difficulty.HARD){
            this.createLife();
        }
        else{
            this.player.setVie(1);
        }
        this.createGlue();
        this.createJack();
        this.createlunnette();
        this.createShield();
    }

    public void reset(){
        this.removeLevelListener();
        this.removeVictoryListeners();


        this.player.removeInvicibilityListeners();
        this.player.removeHealthListeners();
        this.player.removeKeyListeners();
        this.player.removePositionListeners();
        this.player.removeLunettesListeners();
        this.player.removeGlueListeners();
        this.player.removeJackListeners();

        this.level = 1;
        this.secondsElapsed = 0;
        this.player.resetPosition();
        this.player.setVie(3);
        this.victoire = false;
        this.mobs.clear();
        this.keys.clear();
        this.doors.clear();
        this.boss = null;
    }

    private void removeLevelListener() {
        this.levelListeners.clear();
    }

    public boolean isPositionFree(Grille grille, int x, int y) {
        return grille.getCase(x, y).getItems().isEmpty();
    }

    public void createGrille( ) {
        //Création des grilles
        Grille niv1 = new Grille(20, 26, 35);
        Grille niv2 = new Grille(20, 26, 35);
        Grille niv3 = new Grille(20, 26, 35);
        ArrayList<Grille> grilles = new ArrayList<>();
        grilles.add(niv1);
        grilles.add(niv2);
        grilles.add(niv3);
        this.setGrilles(grilles);
    }

    public void createPlayer() {
        // Création du joueur

        Player player = new Player(0, 0, 3, "texture/shrek.png");
        this.setPlayer(player);
    }

    public void createPortes() {
        Random random = new Random();
        ArrayList<Grille> grilles = this.getGrilles();

        for (Grille grille : grilles) {
            DoorBlue door1 = new DoorBlue(true);
            DoorPurple door2 = new DoorPurple(true);
            DoorRed door3 = new DoorRed(true);

            int x1, y1, x2, y2, x3, y3;

            do {
                x1 = random.nextInt(15, 19);; // Range 15 to 18
                y1 = random.nextInt(0, 5); // Range 0 to 5
            } while (!isPositionFree(grille, x1, y1));

            do {
                x2 = random.nextInt(15, 18);; // Range 15 to 18
                y2 = random.nextInt(20, 25);; // Range 20 to 26
            } while (!isPositionFree(grille, x2, y2));

            do {
                x3 = random.nextInt(0, 4); // Range 0 to 4
                y3 = random.nextInt(20, 25); // Range 20 to 26
            } while (!isPositionFree(grille, x3, y3));

            grille.getCase(x1, y1).getItems().add(door1);
            grille.getCase(x2, y2).getItems().add(door2);
            grille.getCase(x3, y3).getItems().add(door3);

            ArrayList<Door> doors = new ArrayList<>();
            doors.add(door1);
            doors.add(door2);
            doors.add(door3);

            this.doors.add(doors);
        }
    }


    public void createPortails() {
        Random random = new Random();
        ArrayList<Grille> grilles = this.getGrilles();
        boolean nord = random.nextBoolean();

        for (Grille grille : grilles) {
            Portal portal1 = new Portal(true);
            Portal portal2 = new Portal(true);
            portal1.setPortal2(portal2);
            portal2.setPortal2(portal1);

            int x1, y1, x2, y2;

            if (nord) {
                do {
                    x1 = random.nextInt(15, 19); // Range 15 to 19
                    y1 = random.nextInt(25); // Range 0 to 24
                } while (!isPositionFree(grille, x1, y1));

                do {
                    x2 = random.nextInt(5); // Range 0 to 4
                    y2 = random.nextInt(25); // Range 0 to 24
                } while (!isPositionFree(grille, x2, y2));
            } else {
                do {
                    x1 = random.nextInt(19); // Range 0 to 19
                    y1 = random.nextInt(6); // Range 0 to 5
                } while (!isPositionFree(grille, x1, y1));

                do {
                    x2 = random.nextInt(19); // Range 0 to 19
                    y2 = random.nextInt(21, 25); // Range 21 to 26
                } while (!isPositionFree(grille, x2, y2));
            }

            grille.getCase(x1, y1).getItems().add(portal1);
            grille.getCase(x2, y2).getItems().add(portal2);
            portal1.setX(y1);
            portal1.setY(x1);
            portal2.setX(y2);
            portal2.setY(x2);
        }
    }


    public  void generateMobs() {
        int nbMobs = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbMobs = 5 + this.getLevel() * 3;
            case MEDIUM -> nbMobs = 8 + this.getLevel() * 3;
            case HARD -> nbMobs = 12 + this.getLevel() * 4;
        }
        ;
        // Création des mobs
        ArrayList<Mob> mobs = new ArrayList<>();
        for (int i = 0; i < nbMobs; i++) {
            Mob mob = new Mob(0, 0, 100, "texture/mob1.png", 500, 1);
            mob.setRandomPosition(4, 19, 4, 19);
            for (int j = 0; i < mobs.size(); i++) {
                Mob mob2 = mobs.get(j);
                while (mob.distance(mob2) < 15 && mob.distance(this.getPlayer()) < 6) {
                    mob.setRandomPosition(1, 19, 1, 19);
                    j = 0;
                }
                j++;
            }
            mobs.add(mob);
        }
        generateBoss();
        if (this.boss != null){
            mobs.add(this.boss);

        }
        this.setMobs(mobs);
    }


    public void generateBoss() {
        if (this.getLevel() == 3){
            Boss boss= new Boss(25, 19, 100, "texture/boss.png", 200, 1);
            Jeu.Difficulty difficulty = this.getDifficulty();
            switch (difficulty) {
                case EASY -> boss.setSpeed(300);
                case MEDIUM -> boss.setSpeed(250);
                case HARD -> boss.setSpeed(200);
            }
            this.boss = boss;
        }
    }


    public void createKey() {
        Random random = new Random();
        int randomNumber = random.nextInt(3); // Génère un nombre entre 0 et 2 (inclus)
        ArrayList<Grille> grilles = this.getGrilles();

        for (Grille grille : grilles) {
            int x1, y1;
            do {
                x1 = random.nextInt(19); // Range 0 to 19
                y1 = random.nextInt(25); // Range 0 to 26
            } while (!isPositionFree(grille, x1, y1));

            switch (randomNumber) {
                case 0 -> {
                    KeyBlue keyBlue = new KeyBlue(true);
                    grille.getCase(x1, y1).getItems().add(keyBlue);
                    keys.add(keyBlue);
                }
                case 1 -> {
                    KeyRed keyRed = new KeyRed(true);
                    grille.getCase(x1, y1).getItems().add(keyRed);
                    keys.add(keyRed);
                }
                case 2 -> {
                    KeyPurple keyPurple = new KeyPurple(true);
                    grille.getCase(x1, y1).getItems().add(keyPurple);
                    keys.add(keyPurple);
                }
            }
        }
    }


    public void createLife() {
        Random random = new Random();
        ArrayList<Grille> grilles = this.getGrilles();

        for (Grille grille : grilles) {
            Life vie = new Life(true);
            int x1, y1;

            do {
                x1 = random.nextInt(19); // Range 0 to 19
                y1 = random.nextInt(25); // Range 0 to 26
            } while (!isPositionFree(grille, x1, y1));

            grille.getCase(x1, y1).getItems().add(vie);
            vie.setX(y1);
            vie.setY(x1);
        }
    }


    public void createGlue() {
        int nbGlues = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbGlues = 6;
            case MEDIUM -> nbGlues = 9;
            case HARD -> nbGlues = 12;
        }

        ArrayList<Glue> glues = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nbGlues; i++) {
            for (Grille grille : grilles) {
                Glue glue = new Glue(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(19); // Range 0 to 19
                    y1 = random.nextInt(25); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(glue);
                glues.add(glue);
                glue.setX(y1);
                glue.setY(x1);
            }
        }
    }



    public void createlunnette() {
        int nblunnettes = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nblunnettes = 6;
            case MEDIUM -> nblunnettes = 4;
            case HARD -> nblunnettes = 2;
        }

        ArrayList<lunette> lunnettes = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nblunnettes; i++) {
            for (Grille grille : grilles) {
                lunette lunnette = new lunette(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(19); // Range 0 to 19
                    y1 = random.nextInt(25); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(lunnette);
                lunnettes.add(lunnette);
                lunnette.setX(y1);
                lunnette.setY(x1);
            }
        }
    }


    public void createShield() {
        int nbshields = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbshields = 6;
            case MEDIUM -> nbshields = 4;
            case HARD -> nbshields = 2;
        }

        ArrayList<Shield> shields = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nbshields; i++) {
            for (Grille grille : grilles) {
                Shield shield = new Shield(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(19); // Range 0 to 19
                    y1 = random.nextInt(25); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(shield);
                shields.add(shield);
                shield.setX(y1);
                shield.setY(x1);
            }
        }
    }


    public void createJack() {
        int nbrJacks = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbrJacks = 6;
            case MEDIUM -> nbrJacks = 9;
            case HARD -> nbrJacks = 12;
        }

        ArrayList<Jack> jacks = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nbrJacks; i++) {
            for (Grille grille : grilles) {
                Jack jack = new Jack(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(19); // Range 0 to 19
                    y1 = random.nextInt(25); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(jack);
                jacks.add(jack);
                jack.setX(y1);
                jack.setY(x1);
            }
        }
    }

}
