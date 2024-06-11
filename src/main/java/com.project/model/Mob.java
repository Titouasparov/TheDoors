package com.project.model;

public class Mob extends Entity {
    private float speed;
    private int damage;

    public Mob(int x, int y, int health, String skinBody) {
        super(x,y, health, skinBody);
    }

    @Override
    public void move(Direction direction) {
        // TODO Auto-generated method stub
    }
}
