package com.project.event;

import com.project.model.Item;
import javafx.event.Event;
import javafx.event.EventType;

import java.util.ArrayList;

public class ItemEvent extends Event{
    public static final EventType<ItemEvent> ITEM_TRIGGERED = new EventType<>("ITEM_TRIGGERED");
    private ArrayList<Item> newItemsList;

    public ItemEvent(Object source, ArrayList<Item> items) {
        super(ITEM_TRIGGERED);
        this.newItemsList =items;
    }

    public ArrayList<Item> getNewItems() {
        return newItemsList;
    }
}
