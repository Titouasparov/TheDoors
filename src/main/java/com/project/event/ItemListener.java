package com.project.event;

import java.util.EventListener;

public interface ItemListener extends EventListener {
    public void itemTriggered(ItemEvent event);
}
