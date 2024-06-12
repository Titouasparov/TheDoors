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

    public void move(Direction direction) {
        switch (direction) {
            case UP:
                y--;
                break;
            case DOWN:
                y++;
                break;
            case LEFT:
                x--;
                break;
            case RIGHT:
                x++;
                break;
        }
    }

    public String getSkinBody() {
        return skinBody;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getHealth() {
        return health;
    }
    public void setY(int y) {
        this.y = y;
    }

    public void setSkinBody(String skinBody){
        this.skinBody = skinBody;
    }

}
