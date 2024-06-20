package com.project.audio;

import javafx.scene.media.MediaPlayer;

/**
 * La classe Media est utilisée pour gérer la lecture des sons et musiques dans l'application.
 * Elle utilise la bibliothèque JavaFX pour lire des fichiers audio.
 */
public class Media {
    // Déclaration des MediaPlayer pour chaque effet sonore et musique de fond
    private static MediaPlayer mainThemeMediaPlayer;
    private static MediaPlayer hitMediaPlayer;
    private static MediaPlayer doorMediaPlayer;
    private static MediaPlayer clickMediaPlayer;
    private static MediaPlayer lvlup;
    private static MediaPlayer game_overMediaPlayer;
    private static MediaPlayer glueMediaPlayer;
    private static MediaPlayer jackMediaPlayer;
    private static MediaPlayer shieldMediaPlayer;
    private static MediaPlayer portalMediaPlayer;
    private static MediaPlayer keyMediaPlayer;
    private static MediaPlayer victoryMediaPlayer;
    private static MediaPlayer LoseThemeMediaPlayer;
    private static MediaPlayer doorRefusedMediaPlayer;

    // Bloc statique pour initialiser les MediaPlayer
    static {
        // Initialisation du MediaPlayer pour le thème principal
        String musicFilePath = Media.class.getResource("/music/main_theme.mp3").toString();
        javafx.scene.media.Media sound = new javafx.scene.media.Media(musicFilePath);
        mainThemeMediaPlayer = new MediaPlayer(sound);
        mainThemeMediaPlayer.setVolume(0.1); // Réglage du volume
        mainThemeMediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);

        // Initialisation du MediaPlayer pour le son de coup
        musicFilePath = Media.class.getResource("/music/hit.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        hitMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de porte
        musicFilePath = Media.class.getResource("/music/door.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        doorMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de clic
        musicFilePath = Media.class.getResource("/music/click.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        clickMediaPlayer = new MediaPlayer(sound);
        clickMediaPlayer.setVolume(0.1); // Réglage du volume

        // Initialisation du MediaPlayer pour le son de montée de niveau
        musicFilePath = Media.class.getResource("/music/lvlup.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        lvlup = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de game over
        musicFilePath = Media.class.getResource("/music/game_over.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        game_overMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de glue
        musicFilePath = Media.class.getResource("/music/glue.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        glueMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de jack
        musicFilePath = Media.class.getResource("/music/jack.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        jackMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de shield
        musicFilePath = Media.class.getResource("/music/shield.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        shieldMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de portal
        musicFilePath = Media.class.getResource("/music/portal.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        portalMediaPlayer = new MediaPlayer(sound);
        portalMediaPlayer.setVolume(0.2);

        // Initialisation du MediaPlayer pour le son de key
        musicFilePath = Media.class.getResource("/music/key.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        keyMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le son de victoire
        musicFilePath = Media.class.getResource("/music/victory.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        victoryMediaPlayer = new MediaPlayer(sound);

        // Initialisation du MediaPlayer pour le thème de défaite
        musicFilePath = Media.class.getResource("/music/lose.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        LoseThemeMediaPlayer = new MediaPlayer(sound);
        LoseThemeMediaPlayer.setVolume(0.3); // Réglage du volume

        // Initialisation du MediaPlayer pour le son de porte refusée
        musicFilePath = Media.class.getResource("/music/non.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        doorRefusedMediaPlayer = new MediaPlayer(sound);

    }

    /**
     * Joue la musique de fond principale.
     */
    public static void playMainTheme() {
        mainThemeMediaPlayer.play();
    }

    /**
     * Joue le son d'un coup.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playHit() {
        hitMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        hitMediaPlayer.seek(hitMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        hitMediaPlayer.play();
    }

    /**
     * Joue le son d'une porte qui s'ouvre ou se ferme.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playDoor() {
        doorMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        doorMediaPlayer.seek(doorMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        doorMediaPlayer.play();
    }

    /**
     * Joue le son d'un clic.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playClick() {
        clickMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        clickMediaPlayer.seek(clickMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        clickMediaPlayer.play();
    }

    /**
     * Joue le son d'une montée de niveau.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playLvlUp() {
        lvlup.stop(); // Arrêter le MediaPlayer actuel
        lvlup.seek(lvlup.getStartTime()); // Remettre le MediaPlayer au début
        lvlup.play();
    }

    /**
     * Joue le son de fin de partie.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playGameOver() {
        game_overMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        game_overMediaPlayer.seek(game_overMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début

        // Ajouter un écouteur pour l'événement de fin de média
        game_overMediaPlayer.setOnEndOfMedia(new Runnable() {
            @Override
            public void run() {
                // Jouer la musique de fond après la fin du son de game over
                if (!(mainThemeMediaPlayer.getStatus() == MediaPlayer.Status.PLAYING)) {
                    playLoseTheme();
                }
            }
        });

        game_overMediaPlayer.play();
    }

    private static void playLoseTheme() {
        LoseThemeMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        LoseThemeMediaPlayer.seek(LoseThemeMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        LoseThemeMediaPlayer.play();
    }

    /**
     * Joue le son de key.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playKey() {
        keyMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        keyMediaPlayer.seek(keyMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        keyMediaPlayer.play();
    }

    /**
     * Joue le son de glue.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playGlue() {
        glueMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        glueMediaPlayer.seek(glueMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        glueMediaPlayer.play();
    }

    /**
     * Joue le son de jack.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playJack() {
        jackMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        jackMediaPlayer.seek(jackMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        jackMediaPlayer.play();
    }

    /**
     * Joue le son de shield.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playShield() {
        shieldMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        shieldMediaPlayer.seek(shieldMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        shieldMediaPlayer.play();
    }

    /**
     * Joue le son de portal.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playPortal() {
        portalMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        portalMediaPlayer.seek(portalMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        portalMediaPlayer.play();
    }

    public static void stopShield() {
        shieldMediaPlayer.stop();
    }


    /**
     * Arrête la lecture de la musique de fond principale.
     */
    public static void stopMainTheme() {
        mainThemeMediaPlayer.stop();
    }

    /**
     * Joue le son de victoire.
     * Arrête et réinitialise le MediaPlayer avant de jouer le son.
     */
    public static void playVictory() {
        victoryMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        victoryMediaPlayer.seek(victoryMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        victoryMediaPlayer.play();
    }

    public static void stopLoseTheme() {
        LoseThemeMediaPlayer.stop();
    }

    public static void playDoorRefused() {
        doorRefusedMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        doorRefusedMediaPlayer.seek(doorRefusedMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        doorRefusedMediaPlayer.play();
    }


}
