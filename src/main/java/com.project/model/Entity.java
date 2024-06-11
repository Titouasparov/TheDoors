package com.project.model;

public abstract class Entity {
    int x;
    int y;
    int health;
    String skinBody;

    public Entity(int x,int y, int health, String skinBody) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.skinBody = skinBody;
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    public abstract void move (Direction direction);

    public String getSkinBody() {
        return skinBody;
    }
}
