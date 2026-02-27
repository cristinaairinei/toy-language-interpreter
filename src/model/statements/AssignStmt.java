package model.statements;
import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.expressions.IExp;
import model.values.IValue;
import model.types.IType;


public class AssignStmt implements IStmt {
    private final String id;
    private final IExp exp;

    public AssignStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        if (!symTable.isDefined(id))
            throw new MyException("Variable " + id + " not declared");

        IValue val = exp.eval(symTable, state.getHeap()); //evaluam expresia

        IValue oldVal = symTable.get(id); //extragem valoarea vechea pt ca sa verif tipul
        if (!val.getType().equals(oldVal.getType()))
            throw new MyException("Type mismatch: variable " + id);

        symTable.put(id, val);

        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        IType varType = typeEnv.get(id);
        IType expType = exp.typecheck(typeEnv);

        if (varType.equals(expType)) {
            return typeEnv;
        } else {
            throw new MyException(" different types");
        }
    }


    @Override
    public String toString() {
        return id + " = " + exp.toString();
    }
}
