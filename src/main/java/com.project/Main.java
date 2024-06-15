package com.project;

import com.project.controller.ControllerMenu;
import com.project.model.Jeu;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        System.out.println(getClass().getResource("/music/main_theme.mp3").toString());
        String musicFilePath = getClass().getResource("/music/main_theme.mp3").toString();
        Media sound = new Media(musicFilePath);
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ViewMenu.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);

        ControllerMenu controllerMenu = fxmlLoader.getController();
        Jeu modelJeu = new Jeu();
        controllerMenu.setModel(modelJeu);

        stage.setTitle("TheDoors");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}