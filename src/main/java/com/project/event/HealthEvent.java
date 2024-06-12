package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class HealthEvent extends Event {
    public static final EventType<HealthEvent> HEALTH_CHANGED = new EventType<>("HEALTH_CHANGED");
    private int new_health;

    public HealthEvent(Object source, int new_health) {
        super(HEALTH_CHANGED);
        this.new_health = new_health;
    }

    public int getNew_health() {
        return new_health;
    }
}
