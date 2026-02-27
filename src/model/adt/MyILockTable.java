package model.adt;

import java.util.Map;

public interface MyILockTable {
    int allocate();
    boolean contains(int index);
    int get(int index);
    void update(int index, int val);
    Map<Integer, Integer> getContent();
}
