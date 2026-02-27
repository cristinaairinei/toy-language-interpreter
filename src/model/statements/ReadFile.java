package model.statements;

import exception.MyException;
import model.PrgState;
import model.adt.MyIFileTable;
import model.expressions.IExp;
import model.values.*;

import java.io.BufferedReader;
import java.io.IOException;
import model.types.IType;
import model.types.IntType;
import model.types.StringType;
import model.adt.MyIDictionary;

//citeste o linie din fisier si o pune in var
public class ReadFile implements IStmt {
    private final IExp exp; //fisierul
    private final String varName; //variabila unde stocam valoarea citita

    public ReadFile(IExp e, String v) {
        exp = e;
        varName = v;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        IValue val = exp.eval(state.getSymTable(), state.getHeap());

        if (!(val instanceof StringValue))
            throw new MyException("ReadFile: expression not string type");

        StringValue fileName = (StringValue) val;
        MyIFileTable fileTable = state.getFileTable();

        if (!fileTable.isDefined(fileName))
            throw new MyException("File not opened");

        BufferedReader br = fileTable.lookup(fileName); //readerul asociat fisierului care poate citi linie cu linie

        try {
            String line = br.readLine(); //citim o linie din fisier
            int value = (line == null) ? 0 : Integer.parseInt(line); //0 dc nu mai avem linii/transf val de pe linie in int
            state.getSymTable().put(varName, new IntValue(value));
        } catch (IOException e) {
            throw new MyException("Error reading file: " + e.getMessage());
        }
        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {

        IType expType = exp.typecheck(typeEnv);
        IType varType = typeEnv.get(varName);

        if (expType.equals(new StringType()) && varType.equals(new IntType())) {
            return typeEnv;
        } else {
            throw new MyException("ReadFile: invalid types");
        }
    }


    public String toString() {
        return "readFile(" + exp + ", " + varName + ")";
    }
}
