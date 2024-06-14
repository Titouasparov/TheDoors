package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class OpenDoorEvent extends Event {
    public static final EventType<OpenDoorEvent> DOOR_OPENED = new EventType<>("DOOR_OPENED");
    private boolean new_door;
    private boolean old_door;

    public OpenDoorEvent(Object source, boolean is_door) {
        super(DOOR_OPENED);
        this.new_door = is_door;
    }

    public boolean isOpen() {
        return new_door;
    }
}
