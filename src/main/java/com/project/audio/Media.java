package com.project.audio;


import javafx.scene.media.MediaPlayer;

public class Media {
    private static MediaPlayer  mainThemeMediaPlayer;
    private static MediaPlayer  hitMediaPlayer;
    private static MediaPlayer  doorMediaPlayer;
    private static MediaPlayer  clickMediaPlayer;
    private static MediaPlayer  lvlup;
    private static MediaPlayer  game_overMediaPlayer;

    static {
        String musicFilePath = Media.class.getResource("/music/main_theme.mp3").toString();
        javafx.scene.media.Media sound = new javafx.scene.media.Media(musicFilePath);
        mainThemeMediaPlayer = new MediaPlayer(sound);
        mainThemeMediaPlayer.setVolume(0.1);

        musicFilePath = Media.class.getResource("/music/hit.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        hitMediaPlayer = new MediaPlayer(sound);

        musicFilePath = Media.class.getResource("/music/door.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        doorMediaPlayer = new MediaPlayer(sound);

        musicFilePath = Media.class.getResource("/music/click.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        clickMediaPlayer = new MediaPlayer(sound);
        clickMediaPlayer.setVolume(0.1);

        musicFilePath = Media.class.getResource("/music/lvlup.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        lvlup = new MediaPlayer(sound);

        musicFilePath = Media.class.getResource("/music/game_over.mp3").toString();
        sound = new javafx.scene.media.Media(musicFilePath);
        game_overMediaPlayer = new MediaPlayer(sound);
    }
    public static void playMainTheme() {
        mainThemeMediaPlayer.play();
    }

    public static void playHit() {
        hitMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        hitMediaPlayer.seek(hitMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        hitMediaPlayer.play();
    }

    public static void playDoor() {
        doorMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        doorMediaPlayer.seek(doorMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        doorMediaPlayer.play();
    }

    public static void playClick() {
        clickMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        clickMediaPlayer.seek(clickMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        clickMediaPlayer.play();
    }

    public static void playLvlUp() {
        lvlup.stop(); // Arrêter le MediaPlayer actuel
        lvlup.seek(lvlup.getStartTime()); // Remettre le MediaPlayer au début
        lvlup.play();
    }

    public static void playGameOver() {
        game_overMediaPlayer.stop(); // Arrêter le MediaPlayer actuel
        game_overMediaPlayer.seek(game_overMediaPlayer.getStartTime()); // Remettre le MediaPlayer au début
        game_overMediaPlayer.play();
    }

    public static void stopMainTheme() {
        mainThemeMediaPlayer.stop();
    }
}
