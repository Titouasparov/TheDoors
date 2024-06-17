package com.project.model;

import com.project.event.PositionEvent;
import com.project.event.PositionListener;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Boss extends Mob {


    public Boss(int x, int y, int health, String skinBody, float speed, int damage) {
        super(x, y, health, skinBody, speed, damage);
    }


    public int distance(Entity boss){
        return Math.abs(boss.getX()-getX())+Math.abs(boss.getY()-getY());
    }
}

