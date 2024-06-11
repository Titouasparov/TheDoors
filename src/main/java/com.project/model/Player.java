package com.project.model;

public class Player extends Entity {
    private String skinHat;

    public Player(int x,int y, int health, String skinBody) {
        super(x,y, health, skinBody);
    }

    @Override
    public void move(Direction direction) {

    }
}
