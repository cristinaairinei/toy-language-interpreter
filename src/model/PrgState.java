package model;

import exception.MyException;
import model.adt.*;
import model.statements.IStmt;
import model.values.IValue;

public class PrgState {

    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, IValue> symTable;
    private final MyIList<IValue> out;
    private final MyIFileTable fileTable;
    private final MyIHeap heap;
    private final MyILockTable lockTable;

    private final int id;
    private static int lastId = 0;

    private static synchronized int generateId() {
        return ++lastId;
    }

    public PrgState(
            MyIStack<IStmt> exeStack,
            MyIDictionary<String, IValue> symTable,
            MyIList<IValue> out,
            MyIFileTable fileTable,
            MyIHeap heap,
            MyILockTable lockTable,
            IStmt program
    ) {
        this.exeStack = exeStack;
        this.symTable = symTable;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        this.lockTable = lockTable;

        this.id = generateId();

        if (program != null) {
            this.exeStack.push(program);
        }
    }

    // ===== getters =====

    public int getId() {
        return id;
    }

    public MyIStack<IStmt> getExeStack() {
        return exeStack;
    }

    public MyIDictionary<String, IValue> getSymTable() {
        return symTable;
    }

    public MyIList<IValue> getOut() {
        return out;
    }

    public MyIFileTable getFileTable() {
        return fileTable;
    }

    public MyIHeap getHeap() {
        return heap;
    }

    public MyILockTable getLockTable() {
        return lockTable;
    }

    // ===== execution =====

    public boolean isNotCompleted() {
        return !exeStack.isEmpty();
    }

    public PrgState oneStep() throws MyException {
        if (exeStack.isEmpty())
            throw new MyException("Program state stack is empty");

        IStmt stmt = exeStack.pop();
        return stmt.execute(this);
    }

    // ===== debug / log =====

    @Override
    public String toString() {
        return
                "ID = " + id + "\n" +
                        "ExeStack:\n" + exeStack + "\n" +
                        "SymTable:\n" + symTable + "\n" +
                        "Out:\n" + out + "\n" +
                        "FileTable:\n" + fileTable + "\n" +
                        "Heap:\n" + heap + "\n" +
                        "LockTable:\n" + lockTable + "\n";
    }
}
