package com.project.model;

import com.project.event.ItemEvent;
import com.project.event.ItemListener;
import com.project.model.modelItems.Portal;

import java.util.ArrayList;

public class Case {
    private ArrayList<Item> items;
    private boolean WallN;
    private boolean WallS;
    private boolean WallE;
    private boolean WallW;
    private int x;
    private int y;
    private ArrayList<ItemListener> itemListeners;


    public Case(){
        this.items = new ArrayList<Item>();
        this.WallN = false;
        this.WallS = false;
        this.WallE = false;
        this.WallW = false;
        int x = 0;
        int y = 0;
        this.itemListeners = new ArrayList<>();
    }

    public void addItem(Item item){
        this.items.add(item);
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, this.items,items));
        }
    }

    public void removeItems(ArrayList<Item> items){
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, this.items, items));
        }
        this.items.removeAll(items);
    }

    public void removeItem(Item item) {
        ArrayList<Item> oldItems = items;
        this.items.remove(item);
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, oldItems,items));
        }
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
        for (ItemListener listener : itemListeners) {
            listener.itemTriggered(new ItemEvent(this, this.items,items));
        }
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

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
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

    public void addIemsListener(ItemListener listener){
        this.itemListeners.add(listener);
    }
    public void removeItemsListener(ItemListener listener){
        this.itemListeners.remove(listener);
    }

    public void removeItemListeners(){
        this.itemListeners.clear();
    }


}
