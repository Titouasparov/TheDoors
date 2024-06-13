package com.project.model.modelItems;

import com.project.model.Item;

public class Shield extends Item {
    public Shield( Boolean isVisible) {
        super("texture/invincible.png", isVisible);
    }
    @Override
    public void trigger() {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
