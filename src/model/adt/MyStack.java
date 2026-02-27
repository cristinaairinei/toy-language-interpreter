package model.adt;

import java.util.Stack;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
//holds the stack of the input values, instructions
public class MyStack<T> implements MyIStack<T> {
    private final Stack<T> stack;

    public MyStack() {
        stack = new Stack<>(); // contructor
    }

    @Override
    public List<T> getReversed() {
        List<T> list = new ArrayList<>(stack);
        Collections.reverse(list);
        return list; //list of the reversed stack el
    }

    @Override
    public T pop() {
        return stack.pop();
    }

    @Override
    public void push(T value) {
        stack.push(value);
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}