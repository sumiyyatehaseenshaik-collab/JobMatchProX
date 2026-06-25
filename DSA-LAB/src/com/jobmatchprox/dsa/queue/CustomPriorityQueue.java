package com.jobmatchprox.dsa.queue;

import java.util.Comparator;
import java.util.PriorityQueue;


public class CustomPriorityQueue<T> {
    private final PriorityQueue<T> backingQueue;

    public CustomPriorityQueue() {
        this.backingQueue = new PriorityQueue<>();
    }

    public CustomPriorityQueue(Comparator<? super T> comparator) {
        this.backingQueue = new PriorityQueue<>(comparator);
    }

    public void insert(T element) {
        backingQueue.offer(element);
    }

    public T poll() {
        return backingQueue.poll();
    }

    public T peek() {
        return backingQueue.peek();
    }

    public int size() {
        return backingQueue.size();
    }

    public boolean isEmpty() {
        return backingQueue.isEmpty();
    }

    public void clear() {
        backingQueue.clear();
    }
}
