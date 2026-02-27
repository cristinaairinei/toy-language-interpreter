package model.expressions;
import exception.MyException;
import model.adt.MyIDictionary;
import model.values.IValue;
import model.adt.MyIHeap;
import model.types.IType;

public interface IExp {
   // public IValue eval(MyIDictionary<String, IValue> table) throws MyException;
   IValue eval(MyIDictionary<String, IValue> symTable, MyIHeap heap) throws MyException;
   IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException;


}
//primeste tabelul de simboluri cheie:var - valoare si intoarce o val
//doar calculeaza valori