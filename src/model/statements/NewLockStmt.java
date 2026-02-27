package model.statements;

import model.PrgState;
import model.adt.MyILockTable;
import model.types.IType;
import model.values.IntValue;
import model.adt.MyIDictionary;
import exception.MyException;
//defineste un nou lock si ii salveaza pozitia in var
public class NewLockStmt implements IStmt {

    private final String var;

    public NewLockStmt(String var) {
        this.var = var;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyILockTable lockTable = state.getLockTable(); //face un lock nou si salveaza val in var
        int index = lockTable.allocate();
        state.getSymTable().put(var, new IntValue(index));
        return null;
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> env) {
        return env;
    }

    @Override
    public String toString() {
        return "newLock(" + var + ")";
    }
}
