package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.types.IType;
import model.values.IValue;

//adauga var in symtable cu default value 0
public class VarDeclStmt implements IStmt {
    private final String name;
    private final IType type;

    public VarDeclStmt(String name, IType type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        if (symTable.isDefined(name))
            throw new MyException("Variable " + name + " already declared");

        symTable.put(name, type.defaultValue());
        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        typeEnv.put(name, type);
        return typeEnv;
    }


    @Override
    public String toString() {
        return type.toString() + " " + name;
    }
}
