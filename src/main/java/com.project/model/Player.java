package com.project.model;

import com.project.event.HealthEvent;
import com.project.event.HealthListener;

public class Player extends Entity {
    private String skinHat;
    private HealthListener healthListener;

    public void setSkinHat(String skinHat) {
        this.skinHat = skinHat;
    }

    public Player(int x, int y, int health, String skinBody) {
        super(x,y, health, skinBody);
    }

    public String getSkinHat() {
        return skinHat;
    }

    public void setHealth(int health) {
        this.health = health;
        if (healthListener != null) {
            healthListener.healthChanged(new HealthEvent(this, health));
        }
    }

    public void addHealthListener(HealthListener healthListener) {
        this.healthListener = healthListener;
    }
}
