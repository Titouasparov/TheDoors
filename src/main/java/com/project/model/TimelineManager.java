package com.project.model;

import javafx.animation.Timeline;
import java.util.ArrayList;
import java.util.List;

public class TimelineManager {
    private static final List<Timeline> timelines = new ArrayList<>();

    public static void addTimeline(Timeline timeline) {
        timelines.add(timeline);
    }

    public static void stopAllTimelines() {
        for (Timeline timeline : timelines) {
            timeline.stop();
        }
        timelines.clear();
    }

    public static void removeTimeline(Timeline timeline) {
        timelines.remove(timeline);
    }

    public static void removeTimelines() {
        timelines.clear();
    }

}
