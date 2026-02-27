package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.*;
import model.types.IType;

public class ForkStmt implements IStmt {
    private final IStmt stmt;

    public ForkStmt(IStmt stmt) {
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        return new PrgState(
                new MyStack<>(),
                state.getSymTable().deepCopy(),
                state.getOut(),
                state.getFileTable(),
                state.getHeap(),
                state.getLockTable(),
                stmt
        );
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {
        stmt.typecheck(typeEnv.deepCopy());
        return typeEnv;
    }

    @Override
    public String toString() {
        return "fork(" + stmt + ")";
    }
}
