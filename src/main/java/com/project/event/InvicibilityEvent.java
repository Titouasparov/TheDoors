package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class InvicibilityEvent extends Event {
    public static final EventType<InvicibilityEvent> INVICIBILITY_CHANGED = new EventType<>("INVICIBILITY_CHANGED");
    private boolean new_invicibility;
    private boolean old_invicibility;

    public InvicibilityEvent(Object source, boolean old_invicibility, boolean new_invicibility) {
        super(INVICIBILITY_CHANGED);
        this.new_invicibility = new_invicibility;
        this.old_invicibility = old_invicibility;
    }

    public boolean getNew_invicibility() {
        return new_invicibility;
    }
    public boolean getOld_invicibility() {
        return old_invicibility;
    }
}
