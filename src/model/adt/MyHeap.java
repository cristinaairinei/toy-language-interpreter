package model.adt;

import model.values.IValue;

import java.util.HashMap;
import java.util.Map;
//stocheaza perechi adresa->ivalue
public class MyHeap implements MyIHeap {
    private final Map<Integer, IValue> heap;
    private int freeLocation = 1; //prima adresa disp

    public MyHeap() {
        this.heap = new HashMap<>();
    }

    @Override
    public synchronized int allocate(IValue value) {  //pune val la adresa data
        heap.put(freeLocation, value);
        return freeLocation++;
    }

    @Override
    public synchronized IValue lookup(int address) {
        return heap.get(address);
    }

    @Override
    public synchronized void update(int address, IValue value) {
        heap.put(address, value);
    }

    @Override
    public boolean isDefined(int address) {
        return heap.containsKey(address);
    }

    @Override
    public Map<Integer, IValue> getContent() {
        return heap;
    }

    @Override
    public void setContent(Map<Integer, IValue> newMap) { //inloc cu un nou heap
        heap.clear();
        heap.putAll(newMap);
    }

    @Override
    public String toString() {
        return heap.toString();
    }
}
//sincr->sa nu avem adrese duplicate sa stricam memoria