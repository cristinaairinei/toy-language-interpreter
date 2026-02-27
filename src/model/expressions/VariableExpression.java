package model.expressions;
import exception.MyException;
import model.adt.MyIDictionary;
import model.values.IValue;
import model.adt.MyIHeap;
import model.types.IType;


public class VariableExpression implements IExp {
    private String id; //retine numele variabilei
    public VariableExpression(String id) {
        this.id = id;
    }

    public IValue eval(MyIDictionary<String, IValue> tbl, MyIHeap heap) throws MyException
    {return tbl.get(id); //cauta in tabela de simboluri valoarea ei
    }
    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        return typeEnv.get(id);
    }

    @Override
    public String toString() {
        return "VariableExpression{" +
                "id='" + id + '\'' +
                '}';
    }
}