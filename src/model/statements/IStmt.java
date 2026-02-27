package model.statements;
import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.types.IType;

public interface IStmt {
    PrgState execute(PrgState state) throws MyException;
    MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv)
            throws MyException;

}
//modif starea progm si return noua stare