package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class LevelEvent extends Event {
    public static final EventType<LevelEvent> LEVEL_CHANGED = new EventType<>("LEVEL_CHANGED");
    private int new_level;
    private int old_level;

    public LevelEvent(Object source, int old_level, int new_level) {
        super(LEVEL_CHANGED);
        this.new_level = new_level;
        this.old_level = old_level;
    }

    public int getNew_level() {
        return new_level;
    }
    public int getOld_level() {
        return old_level;
    }
}
