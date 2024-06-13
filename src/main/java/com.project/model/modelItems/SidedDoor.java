package com.project.model.modelItems;

import com.project.model.Item;

public class SidedDoor extends Item {
    public SidedDoor( Boolean isVisible) {
        super("porte-sens.png" ,isVisible);
    }
    @Override
    public void trigger() {

    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }
}
