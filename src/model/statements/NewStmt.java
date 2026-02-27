package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.types.RefType;
import model.values.IValue;
import model.values.RefValue;
import model.expressions.IExp;
import model.types.IType;
//aloc in heap
public class NewStmt implements IStmt {
    private final String varName;
    private final IExp exp;

    public NewStmt(String varName, IExp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();

        if (!symTable.isDefined(varName)) //verif daca exista in tbl
            throw new MyException("Variable " + varName + " not defined");

        IValue varValue = symTable.get(varName); //extragem valoarea

        if (!(varValue.getType() instanceof RefType refType))
            throw new MyException(varName + " is not of RefType");

        IValue evalValue = exp.eval(symTable, heap); //evaluam expresia

        if (!evalValue.getType().equals(refType.getInner()))
            throw new MyException("Type mismatch in new: expected " + refType.getInner());

        int address = heap.allocate(evalValue);

        symTable.put(varName, new RefValue(address, refType.getInner()));
//var devine ref la o adresa
        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        IType varType = typeEnv.get(varName);
        IType expType = exp.typecheck(typeEnv);

        if (varType.equals(new RefType(expType))) {
            return typeEnv;
        } else {
            throw new MyException("New: type mismatch");
        }
    }


    @Override
    public String toString() {
        return "new(" + varName + ", " + exp + ")";
    }
}
