package model.statements;

import model.PrgState;
import model.values.IntValue;
import model.adt.MyIDictionary;
import model.types.IType;
import exception.MyException;

public class UnlockStmt implements IStmt {

    private final String var;

    public UnlockStmt(String var) {
        this.var = var;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        int index = ((IntValue)state.getSymTable().get(var)).getVal(); //poz lock ului din table

        synchronized (state.getLockTable()) {
            if (state.getLockTable().get(index) == state.getId()) {
                state.getLockTable().update(index, -1);
            }
        }
        return null;
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> env) {
        return env;
    }
//tabelul de tipuri
    @Override
    public String toString() {
        return "unlock(" + var + ")";
    }
}


