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
        game_overMediaPlayer.play();
    }

    /**
     * Arrête la lecture de la musique de fond principale.
     */
    public static void stopMainTheme() {
        mainThemeMediaPlayer.stop();
    }
}
