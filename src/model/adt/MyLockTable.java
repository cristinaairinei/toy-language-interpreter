package model.adt;
import java.util.HashMap;
import java.util.Map;


public class MyLockTable implements MyILockTable {

    private final Map<Integer, Integer> table = new HashMap<>(); //locatia lock ului + valoarea(-1/idprgstate)
    private int free = 0; //urm locatie libera

    @Override
    public synchronized int allocate() { //sync ca nu poate fie xec simultan de mai multe threaduri
        free++;
        table.put(free, -1);   // -1 = lock liber
        return free;
    }

    @Override
    public synchronized boolean contains(int index) {
        return table.containsKey(index);
    }

    @Override
    public synchronized int get(int index) {
        return table.get(index);
    }

    @Override
    public synchronized void update(int index, int value) {
        table.put(index, value);
    }

    @Override
    public synchronized Map<Integer, Integer> getContent() {
        return table;
    }

    @Override
    public String toString() {
        return table.toString();
    }
}
