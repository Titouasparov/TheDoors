package com.project.model;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Boss extends Entity {
    private float speed;
    private int damage;

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public Boss(int x, int y, int health, String skinBody, float speed, int damage) {
        super(x, y, health, skinBody);
        this.speed = speed;
        this.damage = damage;
    }


    public float getSpeed() {
        return speed;
    }

    public int distance(Entity boss){
        return Math.abs(boss.getX()-getX())+Math.abs(boss.getY()-getY());
    }
}

