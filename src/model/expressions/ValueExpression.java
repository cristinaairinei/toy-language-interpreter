package model.expressions;
import model.adt.MyIDictionary;
import model.values.IValue;
import model.adt.MyIHeap;
import model.types.IType;


//doar returneaza o val
public class ValueExpression implements IExp {
    private final IValue val;

    public ValueExpression(IValue val) {
        this.val = val;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symTable, MyIHeap heap) {
        return val;
    }
    @Override

    public IType typecheck(MyIDictionary<String, IType> typeEnv) {
        return val.getType();
    }


    @Override
    public String toString() {
        return val.toString();
    }
}
