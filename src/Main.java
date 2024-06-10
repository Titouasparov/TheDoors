import controller.ControllerJeu;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Grille;
import view.ViewBoard;

import java.util.ArrayList;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Initialize the Grille
        Grille grille = new Grille(20);
        grille.buildGrille();

        // Create a list of Grilles
        ArrayList<Grille> grilles = new ArrayList<>();
        grilles.add(grille);
        grilles.add(grille);
        grilles.add(grille);

        // Create a Player
        model.Player player = new model.Player(grille.getGrille().get(0).get(0), 100, "");

        // Create a Jeu object
        model.Jeu jeu = new model.Jeu(grilles, player, new ArrayList<>());

        // Initialize the ControllerJeu
        ControllerJeu controllerJeu = new ControllerJeu(jeu);

        // Create the ViewBoard
        ViewBoard viewBoard = new ViewBoard(controllerJeu);

        // Set up the Scene and Stage
        Scene scene = new Scene(viewBoard, 600, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Maze Game");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
