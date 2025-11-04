package com.pluralsight.collection;

import java.util.List;

public class FixedList<T> {

    private List<T> items;
    int maxSize;

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
    }

    public void add(T item) {

    }

    public List<T> getItems() {
        return items;
    }
}
