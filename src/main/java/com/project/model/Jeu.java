package com.project.model;

import com.project.event.LevelEvent;
import com.project.event.LevelListener;
import com.project.event.VictoryEvent;
import com.project.event.VictoryListener;
import com.project.model.modelItems.*;

import java.util.ArrayList;
import java.util.Random;

/**
 * Classe Jeu représente le jeu principal avec toutes ses fonctionnalités.
 */
public class Jeu {
    private ArrayList<Grille> grilles; // Liste des grilles du jeu
    private Player player; // Joueur principal
    private ArrayList<Mob> mobs; // Liste des ennemis
    private int secondsElapsed; // Temps écoulé en secondes
    private int level; // Niveau actuel du joueur
    private Difficulty difficulty; // Difficulté du jeu
    private ArrayList<LevelListener> levelListeners; // Liste des écouteurs de changement de niveau
    private ArrayList<VictoryListener> victoryListeners; // Liste des écouteurs de victoire
    private ArrayList<Key> keys; // Clés nécessaires pour ouvrir les portes
    private ArrayList<ArrayList<Door>> doors; // Listes des portes sur chaque niveau
    private boolean victoire; // Indicateur de victoire
    private Boss boss; // Boss du jeu (si présent)
    private int nbLines;
    private int nbColumns;
    private int equi;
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

    private int equi(){
        switch (this.nbLines) {
            case 10 -> equi=3;
            case 11 -> equi=3;
            case 12 -> equi=3;
            case 13 -> equi=2;
            case 14 -> equi=2;
            case 15 -> equi=2;
            case 16 -> equi=1;
            case 17 -> equi=1;
            case 18 -> equi=0;
            case 19 -> equi=0;
            case 20 -> equi=0;
        }
        return equi;
    }
    /**
     * Constructeur initialisant le jeu avec des grilles et un joueur.
     * @param grilles Liste des grilles à utiliser dans le jeu.
     * @param player Joueur principal du jeu.
     */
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

    public int getNbLines() {
        return nbLines;
    }

    public int getNbColumns() {
        return nbColumns;
    }

    /**
     * Constructeur par défaut initialisant les paramètres du jeu sans joueur ni grilles.
     */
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
        this.nbLines = 20;
        this.nbColumns = 27;

    }

    public void updateTimer() {
        secondsElapsed++;
    }

    /**
     * Définit l'état de victoire du jeu et notifie tous les auditeurs enregistrés.
     *
     * @param victoire true si le jeu est victorieux, false sinon
     */
    public void setVictoire(boolean victoire) {

        this.victoire = victoire;
        for (VictoryListener listener : victoryListeners) {
            listener.victory(new VictoryEvent(this, victoire));
        }
    }


    public boolean getVictoire(){
        return this.victoire;
    }
    /**
     * Retourne le temps écoulé sous forme de chaîne de caractères au format "minutes:secondes".
     *
     * @return temps écoulé au format "mm:ss"
     */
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
    /**
     * Définit le niveau du jeu et notifie tous les auditeurs enregistrés du changement de niveau.
     *
     * @param level nouveau niveau à définir
     */
    public void setLevel(int level) {
        if (level >= 0 && level <= 3) {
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

    /**
     * Initialise le jeu en créant tous les éléments nécessaires comme le joueur, les grilles, les portes, etc.
     * Initialise également les éléments spécifiques en fonction de la difficulté et force le niveau à 3.
     */
    public void init(int nbLines, int nbColumns){
        this.nbLines = nbLines;
        this.nbColumns = nbColumns;
        if(this.player == null){
            this.createPlayer();
        }
        this.createGrille(this.nbLines, this.nbColumns);
        this.generateItems();
    }

    private void generateItems() {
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

    /**
     * Réinitialise tous les éléments du jeu à leur état initial.
     * Cela inclut la suppression des auditeurs de niveau et de victoire,
     * la réinitialisation de la position du joueur et des valeurs associées,
     * ainsi que la remise à zéro des listes d'objets comme les mobs, les clés et les portes.
     */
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

    public void setNbLines(int nbLines) {
        this.nbLines = nbLines;
    }

    public void setNbColumns(int nbColumns) {
        this.nbColumns = nbColumns;
    }

    /**
     * Vérifie si la position spécifiée dans la grille est libre, c'est-à-dire qu'aucun item n'est présent à cette position.
     *
     * @param grille La grille dans laquelle vérifier la position.
     * @param x      La coordonnée x de la position à vérifier.
     * @param y      La coordonnée y de la position à vérifier.
     * @return true si la position est libre (aucun item présent), false sinon.
     */
    public boolean isPositionFree(Grille grille, int x, int y) {
        return grille.getCase(x, y).getItems().isEmpty();
    }

    /**
     * Crée les grilles pour chaque niveau et les initialise.
     * Les grilles sont ensuite ajoutées à la liste des grilles de jeu.
     */
    public void createGrille(int nbLines, int nbColumns) {
        int caseSize = 30;
        switch (nbLines){
            case 10 -> caseSize = 40;
            case 11 -> caseSize = 40;
            case 12 -> caseSize = 40;
            case 13 -> caseSize = 40;
            case 14 -> caseSize = 40;
            case 15 -> caseSize = 35;
            case 16 -> caseSize = 35;
            case 17 -> caseSize = 30;
            case 18 -> caseSize = 30;
            case 19 -> caseSize = 30;
            case 20 -> caseSize = 30;
        }
        //Création des grilles
        Grille niv1 = new Grille(nbLines, nbColumns, caseSize);
        Grille niv2 = new Grille(nbLines, nbColumns, caseSize);
        Grille niv3 = new Grille(nbLines, nbColumns, caseSize);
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

    /**
     * Crée et place aléatoirement des portes de différentes couleurs sur chaque grille du jeu.
     * Les positions des portes sont déterminées aléatoirement et vérifiées pour s'assurer qu'elles sont libres.
     */
    public void createPortes() {
        Random random = new Random();
        ArrayList<Grille> grilles = this.getGrilles();

        for (Grille grille : grilles) {
            DoorBlue door1 = new DoorBlue(true);
            DoorPurple door2 = new DoorPurple(true);
            DoorRed door3 = new DoorRed(true);

            int x1, y1, x2, y2, x3, y3;

            do {
                x1 = random.nextInt(grille.getNbLignes()-4, grille.getNbLignes());; // Range 15 to 18
                y1 = random.nextInt(0, 5); // Range 0 to 5
            } while (!isPositionFree(grille, x1, y1));

            do {
                x2 = random.nextInt(grille.getNbLignes()-4, grille.getNbLignes());; // Range 15 to 18
                y2 = random.nextInt(grille.getNbColonnes()-4, grille.getNbColonnes());; // Range 20 to 26
            } while (!isPositionFree(grille, x2, y2));

            do {
                x3 = random.nextInt(0, 4); // Range 0 to 4
                y3 = random.nextInt(grille.getNbColonnes()-4, grille.getNbColonnes()); // Range 20 to 26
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

    /**
     * Crée et place aléatoirement des portails sur chaque grille du jeu.
     * Les portails sont liés deux à deux pour permettre le téléportation entre eux.
     * La position des portails est déterminée aléatoirement et vérifiée pour s'assurer qu'elle est libre.
     */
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
                    x1 = random.nextInt(grille.getNbLignes()-5, grille.getNbLignes()); // Range 15 to 19
                    y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 24
                } while (!isPositionFree(grille, x1, y1));

                do {
                    x2 = random.nextInt(5); // Range 0 to 4
                    y2 = random.nextInt(grille.getNbColonnes()); // Range 0 to 24
                } while (!isPositionFree(grille, x2, y2));
            } else {
                do {
                    x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                    y1 = random.nextInt(6); // Range 0 to 5
                } while (!isPositionFree(grille, x1, y1));

                do {
                    x2 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                    y2 = random.nextInt(grille.getNbColonnes()-4, grille.getNbColonnes()); // Range 21 to 26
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



    /**
     * Génère des ennemis (mobs) en fonction du niveau de difficulté du jeu.
     * Les ennemis sont placés aléatoirement sur la grille, en évitant la proximité avec le joueur et entre eux.
     */
    public  void generateMobs() {
        int nbMobs = 0;
        Grille grille = this.getGrilles().get(this.getLevel() - 1);
        Jeu.Difficulty difficulty = this.getDifficulty();

        switch (difficulty) {
            case EASY -> nbMobs = 5 + this.getLevel() * 3 - equi();
            case MEDIUM -> nbMobs = 8 + this.getLevel() * 3 - 2* equi();
            case HARD -> nbMobs = 12 + this.getLevel() * 4 - 3*equi();
        }
        ;
        // Création des mobs
        ArrayList<Mob> mobs = new ArrayList<>();
        for (int i = 0; i < nbMobs; i++) {
            Mob mob = new Mob(0, 0, 100, "texture/mob1.png", 500, 1);
            mob.setRandomPosition(4, grille.getNbColonnes(), 4, grille.getNbLignes());
            for (int j = 0; i < mobs.size(); i++) {
                Mob mob2 = mobs.get(j);
                while (mob.distance(mob2) < 15 && mob.distance(this.getPlayer()) < 6) {
                    mob.setRandomPosition(1, grille.getNbColonnes(), 1,grille.getNbLignes() );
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

    /**
     * Génère un boss si le niveau du jeu est égal à 3, en fonction de la difficulté du jeu.
     * Le boss est positionné à une position fixe sur la grille.
     */
    public void generateBoss() {
        if (this.getLevel() == 3){
            Grille grille = this.getGrilles().get(this.getLevel() - 1);
            Boss boss= new Boss(grille.getNbLignes()/2, grille.getNbColonnes()/2, 100, "texture/boss.png", 200, 1);
            Jeu.Difficulty difficulty = this.getDifficulty();
            switch (difficulty) {
                case EASY -> boss.setSpeed(300);
                case MEDIUM -> boss.setSpeed(250);
                case HARD -> boss.setSpeed(130);
            }
            this.boss = boss;
        }
    }

    /**
     * Génère une clé de couleur aléatoire sur chaque grille du jeu.
     * Les clés peuvent être de couleur bleue, rouge ou violette.
     */
    public void createKey() {
        Random random = new Random();
        int randomNumber = random.nextInt(3); // Génère un nombre entre 0 et 2 (inclus)
        ArrayList<Grille> grilles = this.getGrilles();

        for (Grille grille : grilles) {
            int x1, y1;
            do {
                x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 26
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

    /**
     * Génère un objet de type Life sur chaque grille du jeu à une position aléatoire libre.
     * Life est un élément représentant des vies supplémentaires.
     */
    public void createLife() {
        Random random = new Random();
        ArrayList<Grille> grilles = this.getGrilles();

        for (Grille grille : grilles) {
            Life vie = new Life(true);
            int x1, y1;

            do {
                x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 26
            } while (!isPositionFree(grille, x1, y1));

            grille.getCase(x1, y1).getItems().add(vie);
            vie.setX(y1);
            vie.setY(x1);
        }
    }

    /**
     * Génère un nombre spécifique d'objets Glue sur chaque grille du jeu en fonction de la difficulté.
     * Glue est un élément représentant une substance collante dans le jeu.
     */
    public void createGlue() {
        int nbGlues = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbGlues = 6-equi();
            case MEDIUM -> nbGlues = 9-2*equi();
            case HARD -> nbGlues = 12-2*equi();
        }

        ArrayList<Glue> glues = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nbGlues; i++) {
            for (Grille grille : grilles) {
                Glue glue = new Glue(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                    y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(glue);
                glues.add(glue);
                glue.setX(y1);
                glue.setY(x1);
            }
        }
    }


    /**
     * Génère un nombre spécifique de "lunettes" sur chaque grille du jeu
     * en fonction du niveau de difficulté actuel.
     */
    public void createlunnette() {
        int nblunnettes = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nblunnettes = 4-equi();
            case MEDIUM -> nblunnettes = 6-2*equi();
            case HARD -> nblunnettes = 8-2*equi();
        }

        ArrayList<lunette> lunnettes = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nblunnettes; i++) {
            for (Grille grille : grilles) {
                lunette lunnette = new lunette(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                    y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(lunnette);
                lunnettes.add(lunnette);
                lunnette.setX(y1);
                lunnette.setY(x1);
            }
        }
    }

    /**
     * Génère un nombre spécifique de boucliers sur chaque grille du jeu
     * en fonction du niveau de difficulté actuel.
     */
    public void createShield() {
        int nbshields = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbshields = 8-equi();
            case MEDIUM -> nbshields = 6-equi();
            case HARD -> nbshields = 4-equi();
        }

        ArrayList<Shield> shields = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nbshields; i++) {
            for (Grille grille : grilles) {
                Shield shield = new Shield(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                    y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(shield);
                shields.add(shield);
                shield.setX(y1);
                shield.setY(x1);
            }
        }
    }

    /**
     * Génère un nombre spécifique de "Jack" sur chaque grille du jeu
     * en fonction du niveau de difficulté actuel.
     */
    public void createJack() {
        int nbrJacks = 0;
        Jeu.Difficulty difficulty = this.getDifficulty();
        switch (difficulty) {
            case EASY -> nbrJacks = 6-equi();
            case MEDIUM -> nbrJacks = 9-2*equi();
            case HARD -> nbrJacks = 12-2*equi();
        }

        ArrayList<Jack> jacks = new ArrayList<>();
        ArrayList<Grille> grilles = this.getGrilles();
        Random random = new Random();

        for (int i = 0; i < nbrJacks; i++) {
            for (Grille grille : grilles) {
                Jack jack = new Jack(true);
                int x1, y1;

                do {
                    x1 = random.nextInt(grille.getNbLignes()); // Range 0 to 19
                    y1 = random.nextInt(grille.getNbColonnes()); // Range 0 to 26
                } while (!isPositionFree(grille, x1, y1));

                grille.getCase(x1, y1).getItems().add(jack);
                jacks.add(jack);
                jack.setX(y1);
                jack.setY(x1);
            }
        }
    }

}
