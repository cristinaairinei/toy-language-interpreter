package model.statements;
import exception.MyException;
import model.PrgState;
import model.adt.MyIStack;
import model.types.IType;
import model.adt.MyIDictionary;
//exec 2 intructiuni una dupa alta
public class CompStmt implements IStmt {
    private final IStmt first;
    private final IStmt second;

    public CompStmt(IStmt first, IStmt second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIStack<IStmt> stk = state.getExeStack();
        stk.push(second);
        stk.push(first);
        return null;
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException {return second.typecheck(first.typecheck(typeEnv));}


    @Override
    public String toString() {
        return "(" + first.toString() + "; " + second.toString() + ")";
    }
}
