package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class GlueEvent extends Event{
    public static final EventType<GlueEvent> GLUE_CHANGED = new EventType<>("GLUE_CHANGED");
    private boolean new_glue;
    private boolean old_glue;

    public GlueEvent(Object source, boolean is_glue) {
        super(GLUE_CHANGED);
        this.new_glue = is_glue;
    }

    public boolean isGlue() {
        return new_glue;
    }
}
