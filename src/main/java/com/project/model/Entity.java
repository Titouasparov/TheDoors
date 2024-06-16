package com.project.model;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;

import java.util.ArrayList;

public abstract class Entity {
    int x;
    int y;
    int health;
    String skinBody;
    private ArrayList<PositionListener> positionListeners;

    public Entity(int x,int y, int health, String skinBody) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.skinBody = skinBody;
        this.positionListeners = new ArrayList<>();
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
                setY(y - 1);  // Move up
                break;
            case DOWN:
                setY(y + 1);  // Move down
                break;
            case LEFT:
                setX(x - 1);  // Move left
                break;
            case RIGHT:
                setX(x + 1);  // Move right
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
        for (PositionListener listener : positionListeners) {
            listener.positionChanged(new PositionEvent(this, x, y));
        }
    }

    public int getHealth() {
        return health;
    }
    public void setY(int y) {
        this.y = y;
        for (PositionListener listener : positionListeners) {
            listener.positionChanged(new PositionEvent(this, x, y));
        }
    }

    public void setSkinBody(String skinBody){
        this.skinBody = skinBody;
    }

    public void setPositionListener(PositionListener listener) {
        this.positionListeners.add(listener);
    }

    public void removePositionListeners(){
        this.positionListeners.clear();
    }
}
