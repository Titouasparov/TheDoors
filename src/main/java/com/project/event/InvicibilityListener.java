package com.project.event;

import java.util.EventListener;

public interface InvicibilityListener extends EventListener {
    public void invicibilityChanged(InvicibilityEvent event);
}
