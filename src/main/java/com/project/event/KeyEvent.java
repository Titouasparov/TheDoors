package com.project.event;

import com.project.model.Item;
import com.project.model.modelItems.Key;
import javafx.event.Event;
import javafx.event.EventType;

public class KeyEvent extends Event {
    public static final EventType<KeyEvent> KEY_PICKED_UP = new EventType<>("KEY_PICKED_UP");
    private final Boolean hasKey;

    public KeyEvent(Object source, Boolean hasKey) {
        super(KEY_PICKED_UP);
        this.hasKey = hasKey;
    }

    public Boolean getHasKey() {
        return hasKey;
    }
}
