package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class LunettesEvent extends Event {
    public static final EventType<LunettesEvent> LUNETTES_CHANGED = new EventType<>("LUNETTES_CHANGED");
    private boolean new_lunettes;
    private boolean old_lunettes;

    public LunettesEvent(Object source, boolean is_lunettes) {
        super(LUNETTES_CHANGED);
        this.new_lunettes = is_lunettes;
    }

    public boolean isLunettes() {
        return new_lunettes;
    }

}
