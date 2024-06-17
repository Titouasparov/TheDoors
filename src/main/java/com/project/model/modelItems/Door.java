package com.project.model.modelItems;

import com.project.event.OpenDoorEvent;
import com.project.event.OpenDoorListener;
import com.project.model.Item;
import com.project.model.Jeu;

import java.util.ArrayList;

public abstract class Door extends Item {
    private Boolean isOpen = false;
    private ArrayList<OpenDoorListener> listeners = new ArrayList<OpenDoorListener>();
    public Door(String texture, Boolean isVisible) {
        super(texture, isVisible);
    };
    @Override
    public void trigger(Jeu game) {
        int newLvl = game.getLevel() + 1;
        System.out.println("Door triggered");
        if (isOpen) {
            if(game.getLevel()==3 && game.getPlayer().getHealth()>0){
                game.setVictoire(true);
            }
            System.out.println("Door is open");
            if (game.getLevel()<3){
                game.setLevel(newLvl);
            }
        }
    }

    @Override
    public void setIsVisible(Boolean isVisible) {

    }

    public void setIsOpen(Boolean isOpen) {
        this.isOpen = isOpen;
        for (OpenDoorListener listener : listeners) {
            listener.doorOpened(new OpenDoorEvent(this, isOpen));
        }
    }

    public void addOpenDoorListener(OpenDoorListener listener) {
        listeners.add(listener);
    }

    public void removeOpenDoorListener(OpenDoorListener listener) {
        listeners.remove(listener);
    }
}
