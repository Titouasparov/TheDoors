package com.project.model;

import javafx.animation.Timeline;
import java.util.ArrayList;
import java.util.List;

public class TimelineManager {
    private static final List<Timeline> timeLinesMovement = new ArrayList<>();
    private static List<Timeline> tempsJeu;

    public static void addTimeline(Timeline timeline) {
        timeLinesMovement.add(timeline);
    }

    public static void stopMovementTimeLines() {
        for (Timeline timeline : timeLinesMovement) {
            timeline.stop();
        }
        timeLinesMovement.clear();
    }

    public static void removeTimeline(Timeline timeline) {
        timeLinesMovement.remove(timeline);
    }

    public static void removeTimelines() {
        timeLinesMovement.clear();
    }

    public static void addTempsJeu(Timeline tempsJeu) {
        TimelineManager.tempsJeu.add(tempsJeu);
    }

    public static void removeTempsJeu() {
        tempsJeu.clear();
    }

    public static void stopTempsJeu() {
        for (Timeline timeline : tempsJeu) {
            timeline.stop();
        }
    }

}
