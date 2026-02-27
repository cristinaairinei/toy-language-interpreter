package model.statements;

import model.PrgState;
import model.values.IntValue;
import model.adt.MyIDictionary;
import model.types.IType;
import exception.MyException;
//opreste exec unui thhread pana cand un anumit lock devine liber=>doar un singur th in zona libera
public class LockStmt implements IStmt {

    private final String var;

    public LockStmt(String var) {
        this.var = var;
    } //contine indexul

    @Override
    public PrgState execute(PrgState state) throws MyException {
        int index = ((IntValue)state.getSymTable().get(var)).getVal(); //ia var si o converteste in int pentru a afla val sa

        synchronized (state.getLockTable()) { //blocheaza accesul la table
            if (state.getLockTable().get(index) == -1) {
                state.getLockTable().update(index, state.getId());
            } else {
                state.getExeStack().push(this); // retry later
            }
        }
        return null;
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> env) {
        return env;
    }

    @Override
    public String toString() {
        return "lock(" + var + ")";
    }
}
