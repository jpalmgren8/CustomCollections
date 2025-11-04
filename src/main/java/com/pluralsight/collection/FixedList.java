package com.pluralsight.collection;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {

    private List<T> items;
    int maxSize;

    public FixedList(int maxSize) {
        this.items = new ArrayList<T>();
        this.maxSize = maxSize;
    }

    public void add(T item) {
        if (items.size() < maxSize) {
            items.add(item);
        } else {
            System.out.println("Amount of items has exceeded list size, try again!\n");
        }


    }

    public List<T> getItems() {
        return items;
    }
}
