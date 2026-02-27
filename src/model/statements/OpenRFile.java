package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.adt.MyIFileTable;
import model.expressions.IExp;
import model.types.StringType;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import model.types.IType;

public class OpenRFile implements IStmt {
    private final IExp exp; // expresia care dă numele fișierului

    public OpenRFile(IExp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIFileTable fileTable = state.getFileTable(); //gestioneaza fisierele deschise

        IValue val = exp.eval(symTable, state.getHeap());

        if (!val.getType().equals(new StringType())) {
            throw new MyException("OpenRFile: expression not of type string");
        }

        StringValue stringVal = (StringValue) val; //convertim in StringValue

        if (fileTable.isDefined(stringVal)) {
            throw new MyException("OpenRFile: file already opened");
        }

        //  deschidem fișierul si il adaugam in fileTable
        try {
            BufferedReader br = new BufferedReader(new FileReader(stringVal.getVal()));
            fileTable.put(stringVal, br);
        } catch (IOException e) {
            throw new MyException("OpenRFile: error opening file " + stringVal.getVal());
        }

        return null; //pt ca nu modif nmc, return aceeasi stare
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        IType t = exp.typecheck(typeEnv);
        if (t.equals(new StringType())) {
            return typeEnv;
        } else {throw new MyException("OpenRFile: expression not string");}}


    @Override
    public String toString() {
        return "openRFile(" + exp.toString() + ")";
    }
}
