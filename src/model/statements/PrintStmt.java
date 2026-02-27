package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.MyIList;
import model.adt.MyIDictionary;
import model.expressions.IExp;
import model.values.IValue;
import model.types.IType;
import model.types.StringType;

//pune val in lista out
public class PrintStmt implements IStmt {
    private final IExp exp;

    public PrintStmt(IExp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIList<IValue> out = state.getOut();
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        IValue val = exp.eval(symTable, state.getHeap());
        out.add(val);

        System.out.println("print " + val);

        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        exp.typecheck(typeEnv);
        return typeEnv;
    }



    @Override
    public String toString() {
        return "Print(" + exp.toString() + ")";
    }
}
