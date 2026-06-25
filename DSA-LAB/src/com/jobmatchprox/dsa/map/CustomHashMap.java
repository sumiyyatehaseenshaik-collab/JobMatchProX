package com.jobmatchprox.dsa.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


public class CustomHashMap<K, V> {
    private final Map<K, V> backingMap;

    public CustomHashMap() {
        this.backingMap = new HashMap<>();
    }

    public void put(K key, V value) {
        backingMap.put(key, value);
    }

    public V get(K key) {
        return backingMap.get(key);
    }

    public boolean containsKey(K key) {
        return backingMap.containsKey(key);
    }

    public V remove(K key) {
        return backingMap.remove(key);
    }

    public int size() {
        return backingMap.size();
    }

    public boolean isEmpty() {
        return backingMap.isEmpty();
    }

    public Set<K> keySet() {
        return backingMap.keySet();
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return backingMap.entrySet();
    }

    public void clear() {
        backingMap.clear();
    }

    @Override
    public String toString() {
        return backingMap.toString();
    }
}
