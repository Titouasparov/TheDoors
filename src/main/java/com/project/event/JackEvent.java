package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class JackEvent extends Event {
    public static final EventType<JackEvent> JACK_CHANGED = new EventType<>("JACK_CHANGED");
    private boolean new_jack;
    private boolean old_jack;

    public JackEvent(Object source, boolean is_jack) {
        super(JACK_CHANGED);
        this.new_jack = is_jack;
    }

    public boolean isJack() {
        return new_jack;
    }
}
