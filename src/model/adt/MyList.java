package model.adt;

import java.util.ArrayList;
import java.util.List;
//list of the output values(print-urile)
public class MyList<T>  implements MyIList<T> {
    private final List<T> list;

    public MyList() {
        this.list = new ArrayList<>(); // contructor
    }

    @Override
    public void add(T value) {
        list.add(value);
    }

    @Override
    public List<T> getList() {
        return list;
    }

    @Override
    public String toString() {
        return list.toString();
    }
}