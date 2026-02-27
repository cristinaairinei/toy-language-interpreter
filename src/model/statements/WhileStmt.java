package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.expressions.IExp;
import model.types.BoolType;
import model.values.BoolValue;
import model.values.IValue;
import model.types.IType;

public class WhileStmt implements IStmt {
    private final IExp exp;
    private final IStmt stmt;

    public WhileStmt(IExp exp, IStmt stmt) {
        this.exp = exp;
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {

        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();

        IValue cond = exp.eval(symTable, heap); // evaluam expresia si trb sa fie bool

        if (!cond.getType().equals(new BoolType()))
            throw new MyException("While: condition is not boolean");

        if (!((BoolValue) cond).getVal()) {
            return state;
        }

        IStmt newStmt = new CompStmt( //dc a true punem pe stiva
                stmt,
                new WhileStmt(exp, stmt)
        );

        state.getExeStack().push(newStmt);
        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        IType condType = exp.typecheck(typeEnv);
        if (condType.equals(new BoolType())) {
            stmt.typecheck(typeEnv.deepCopy());
            return typeEnv;
        } else {
            throw new MyException("While cond is not boolean");
        }
    }


    @Override
    public String toString() {
        return "while(" + exp + ") " + stmt;
    }
}
