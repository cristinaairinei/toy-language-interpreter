package model.statements;
import exception.MyException;
import model.PrgState;
import model.adt.MyIFileTable;
import model.expressions.IExp;
import model.values.IValue;
import model.values.StringValue;
import java.io.BufferedReader;
import java.io.IOException;
import model.types.IType;
import model.types.StringType;
import model.adt.MyIDictionary;

public class CloseRFile implements IStmt {
    private final IExp exp;

    public CloseRFile(IExp e) {
        exp = e;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        IValue val = exp.eval(state.getSymTable(), state.getHeap());

        if (!(val instanceof StringValue))
            throw new MyException("CloseRFile: expression not string type");

        StringValue fileName = (StringValue) val;
        MyIFileTable fileTable = state.getFileTable();

        if (!fileTable.isDefined(fileName))
            throw new MyException("File not opened");

        BufferedReader br = fileTable.lookup(fileName);

        try {
            br.close(); //oprim citirea
        } catch (IOException e) {
            throw new MyException("Error closing file: " + e.getMessage());
        }

        fileTable.remove(fileName);
        return null;
    }
    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {
        IType t = exp.typecheck(typeEnv);
        if (t.equals(new StringType())) {
            return typeEnv;} else {
            throw new MyException("CloseRFile: expression is not string");
        }
    }

    public String toString() {
        return "closeRFile(" + exp.toString() + ")";
    }
}
