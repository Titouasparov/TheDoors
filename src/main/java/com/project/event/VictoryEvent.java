package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class VictoryEvent extends Event {
    public static final EventType<PositionEvent> VICTORY_CHANGED = new EventType<>("VICTORY_CHANGED");
    private boolean victory;

    public VictoryEvent(Object source, boolean victory) {
        super(VICTORY_CHANGED);
        this.victory = victory;
    }

    public boolean getVictory() {
        return victory;
    }
}
