package com.project.model;

import java.util.ArrayList;

public class Case {
    private ArrayList<Item> items;
    private boolean WallN;
    private boolean WallS;
    private boolean WallE;
    private boolean WallW;


    public Case(){
        this.items = new ArrayList<Item>();
        this.WallN = false;
        this.WallS = false;
        this.WallE = false;
        this.WallW = false;
    }

    public void addItem(Item item){
        this.items.add(item);
    }
    public void removeItem(Item item){
        this.items.remove(item);
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public void setWallN(boolean wallN) {
        WallN = wallN;
    }

    public void setWallS(boolean wallS) {
        WallS = wallS;
    }

    public void setWallE(boolean wallE) {
        WallE = wallE;
    }

    public void setWallW(boolean wallW) {
        WallW = wallW;
    }

    public boolean isWallN() {
        return WallN;
    }

    public boolean isWallS() {
        return WallS;
    }

    public boolean isWallE() {
        return WallE;
    }

    public boolean isWallW() {
        return WallW;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "Case{" +
                ", WallN=" + WallN +
                ", WallS=" + WallS +
                ", WallE=" + WallE +
                ", WallW=" + WallW +
                '}';
    }
}
