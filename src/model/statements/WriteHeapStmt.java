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
//modifică direct valoarea din heap la adresa spre care pointează variabila
public class WriteHeapStmt implements IStmt {
    private final String varName;
    private final IExp exp;

    public WriteHeapStmt(String varName, IExp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();

        if (!symTable.isDefined(varName))
            throw new MyException("Variable " + varName + " not defined");
        IValue varValue = symTable.get(varName);

        if (!(varValue instanceof RefValue refValue))
            throw new MyException(" variable not RefValue");

        int address = refValue.getAddress(); //extragem adresa
        if (!heap.isDefined(address))
            throw new MyException(" invalid heap address");

        IValue evalValue = exp.eval(symTable, heap); //evaluam expresia
        if (!evalValue.getType().equals(refValue.getLocationType()))
            throw new MyException("type mismatch");
        heap.update(address, evalValue);

        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        IType varType = typeEnv.get(varName);
        IType expType = exp.typecheck(typeEnv);

        if (varType instanceof RefType refType &&
                refType.getInner().equals(expType)) {
            return typeEnv;
        } else {
            throw new MyException("WriteHeap: type mismatch");
        }
    }


    @Override
    public String toString() {
        return "wH(" + varName + ", " + exp + ")";
    }
}
