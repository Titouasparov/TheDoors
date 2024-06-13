package com.project.model.modelItems;

import com.project.model.Item;

public abstract class Key extends Item {
    public Key(String texture, Boolean isVisible) {
        super(texture, isVisible);
    }
    @Override
    public void trigger() {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
