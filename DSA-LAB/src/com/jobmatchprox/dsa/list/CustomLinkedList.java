package com.jobmatchprox.dsa.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class CustomLinkedList<T> implements Iterable<T> {
    private final List<T> backingList;

    public CustomLinkedList() {
        this.backingList = new ArrayList<>();
    }

    public void add(T element) {
        backingList.add(element);
    }

    public T get(int index) {
        if (index < 0 || index >= backingList.size()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + backingList.size());
        }
        return backingList.get(index);
    }

    public int size() {
        return backingList.size();
    }

    public boolean isEmpty() {
        return backingList.isEmpty();
    }

    public void clear() {
        backingList.clear();
    }

    @Override
    public Iterator<T> iterator() {
        return backingList.iterator();
    }

    @Override
    public String toString() {
        return backingList.toString();
    }
}
