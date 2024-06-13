package com.project.event;

import com.project.model.Case;
import com.project.model.Item;
import javafx.event.Event;
import javafx.event.EventType;

import java.util.ArrayList;

public class ItemEvent extends Event{
    public static final EventType<ItemEvent> ITEM_TRIGGERED = new EventType<>("ITEM_TRIGGERED");
    private ArrayList<Item> newItemsList;
    private ArrayList<Item> oldItemsList;
    private Case caseSource;

    public ItemEvent(Object source, ArrayList<Item> OldItemsList,ArrayList<Item> items) {
        super(ITEM_TRIGGERED);
        this.newItemsList =items;
        this.oldItemsList = OldItemsList;
        this.caseSource = (Case) source;
    }

    public ArrayList<Item> getNewItems() {
        return newItemsList;
    }

    public ArrayList<Item> getOldItems() {
        return oldItemsList;
    }

    public Case getCaseSource() {
        return caseSource;
    }
}
