package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class HealthEvent extends Event {
    public static final EventType<HealthEvent> HEALTH_CHANGED = new EventType<>("HEALTH_CHANGED");
    private int new_health;
    private int old_health;

    public HealthEvent(Object source, int old_health, int new_health) {
        super(HEALTH_CHANGED);
        this.new_health = new_health;
        this.old_health = old_health;
    }

    public int getNew_health() {
        return new_health;
    }
    public int getOld_health() {
        return old_health;
    }
}
