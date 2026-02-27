package model.adt;

import model.values.IValue;

import java.util.Map;

public interface MyIHeap {
    int allocate(IValue value);
    IValue lookup(int address);
    void update(int address, IValue value);
    boolean isDefined(int address);

    Map<Integer, IValue> getContent();
    void setContent(Map<Integer, IValue> newMap);
}
