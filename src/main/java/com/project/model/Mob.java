package com.project.model;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Mob extends Entity {
    private float speed;
    private int damage;

    public Mob(int x, int y, int health, String skinBody,float speed, int damage) {
        super(x, y, health, skinBody);
        this.speed = speed;
        this.damage = damage;
    }


    public float getSpeed() {
        return speed;
    }

    public void setRandomPosition(int minx, int maxx, int miny, int maxy) {
        int x = (int) (Math.random() * (maxx - minx) + minx);
        int y = (int) (Math.random() * (maxy - miny) + miny);
        super.setX(x);
        super.setY(y);
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }
    public int distance(Entity mob){
        return Math.abs(mob.getX()-getX())+Math.abs(mob.getY()-getY());
    }
}
