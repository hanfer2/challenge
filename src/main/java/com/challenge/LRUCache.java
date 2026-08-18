
package com.challenge;

import java.util.LinkedHashMap;

public class LRUCache {

    private  LinkedHashMap<Integer, Integer> lruCache;
    private  int capacity;
    private int originalCapacity;

    public LRUCache(int capacity) {
        this.originalCapacity = capacity;
        this.capacity = (int) Math.ceil(capacity / 0.75f) + 1;
        this.lruCache = new LinkedHashMap<>(this.capacity, 0.75f, true);
    }

    public  int get( int key) {
        Integer value = this.lruCache.get(key);
        return value == null ? -1 : value;
    }

    public void put( int key, int value) {
        this.lruCache.put(key, value);
        if (this.lruCache.size() > this.originalCapacity) {
           this.lruCache.remove(this.lruCache.firstEntry().getKey());
        }
        
       // this.lruCache.entrySet().removeIf(entry -> lruCache.size() > originalCapacity);
    }
}
