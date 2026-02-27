package model.adt;

import java.util.HashMap;
import java.util.Map;

public class MyDictionary<K, V> implements MyIDictionary<K, V> {
    private final Map<K, V> map; //holds the dictionary of the input values, instructions

    public MyDictionary() { // contructor
        this.map = new HashMap<>();
    }

    @Override
    public Map<K, V> getContent() {
        return map;
    }

    @Override
    public V get(K key) {
        V value = map.get(key);
        return value;
    }

    @Override
    public void put(K key, V value) {
        map.put(key, value);
    }

    @Override
    public boolean isDefined(K key) {
        boolean result = map.containsKey(key);
        return result;
    }

    @Override
    public MyIDictionary<K, V> deepCopy() {
        MyIDictionary<K, V> newDict = new MyDictionary<>();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            newDict.put(entry.getKey(), entry.getValue());
        }
        return newDict;
    }

    @Override
    public String toString() {
        return map.toString();
    }
}
