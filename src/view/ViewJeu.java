package view;
import controller.ControllerJeu;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import javafx.scene.image.ImageView;

public class ViewJeu extends Application {
    private ControllerJeu controllerJeu;
    private AnchorPane root;
    private Label timerLabel;
    private Label levelLabel;
    private ImageView keyImage;
    private ImageView glueImage;
    private ImageView shieldImage;
    private ImageView traprevealImage;
    private ImageView jackImage;


    @Override
    public void start(Stage stage){
        initImages();
        root = new AnchorPane();
        VBox vBox = new VBox();
        HBox hBoxHaut = new HBox();
        HBox hBoxesEtats = new HBox();
        Pane plateau = new Pane();

        timerLabel = new Label("0:00");
        initTimer();

        levelLabel = new Label("Niveau " + controllerJeu.getLevel());



        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void initTimer() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            controllerJeu.updateTimer();
            timerLabel.setText(controllerJeu.getTime());
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void initImages(){
        keyImage = new ImageView("file:ressources/key.png");
        glueImage = new ImageView("file:ressources/glue.png");
        shieldImage = new ImageView("file:ressources/shield.png");
        traprevealImage = new ImageView("file:ressources/trapreveal.png");
        jackImage = new ImageView("file:ressources/jack.png");
    }
}
