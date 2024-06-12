package com.project.model;

public class Player extends Entity {
    private String skinHat;

    public void setSkinHat(String skinHat) {
        this.skinHat = skinHat;
    }

    public Player(int x, int y, int health, String skinBody) {
        super(x,y, health, skinBody);
    }

    public String getSkinHat() {
        return skinHat;
    }

}
