package com.project.event;

import javafx.event.Event;
import javafx.event.EventType;

public class InvicibilityEvent extends Event {
    public static final EventType<InvicibilityEvent> INVICIBILITY_CHANGED = new EventType<>("INVICIBILITY_CHANGED");
    private boolean new_invicibility;
    private boolean old_invicibility;

    public InvicibilityEvent(Object source, boolean is_invicible) {
        super(INVICIBILITY_CHANGED);
        this.new_invicibility = is_invicible;
    }

    public boolean isInvincible() {
        return new_invicibility;
    }
}
