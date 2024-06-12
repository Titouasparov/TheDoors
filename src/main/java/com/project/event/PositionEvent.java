package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class PositionEvent extends Event {
    public static final EventType<PositionEvent> POSITION_CHANGED = new EventType<>("POSITION_CHANGED");
    private int new_x;
    private int new_y;

    public PositionEvent(Object source, int new_x, int new_y) {
        super(POSITION_CHANGED);
        this.new_x = new_x;
        this.new_y = new_y;
    }

    public int getNew_x() {
        return new_x;
    }
    public int getNew_y() {
        return new_y;
    }
}
