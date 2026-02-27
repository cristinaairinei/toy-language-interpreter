package model.expressions;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.types.BoolType;
import model.values.BoolValue;
import model.values.IValue;
import model.types.IType;


public class LogicalExpression implements IExp {
    private IExp left;
    private IExp right;
    private LogicalOperation op;

    public LogicalExpression(IExp left, IExp right, LogicalOperation op) {
        this.left = left;
        this.right = right;
        this.op = op;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws MyException {
        IValue exp1 = left.eval(table, heap);   //evaluam rec val
        IValue exp2 = right.eval(table, heap);

        if (exp1.getType().equals(new BoolType()) && exp2.getType().equals(new BoolType())) {
            BoolValue aux1 = (BoolValue) exp1;  //conversie  pt ca sa returneze true sau false
            BoolValue aux2 = (BoolValue) exp2;

            if (op.equals(LogicalOperation.AND)) {
                return new BoolValue(aux1.getVal() && aux2.getVal());
            } else {
                return new BoolValue(aux1.getVal() || aux2.getVal());
            }
        } else {
            throw new MyException("At least one of the expressions is not boolean");
        }
    }
    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType t1 = left.typecheck(typeEnv);
        IType t2 = right.typecheck(typeEnv);

        if (t1.equals(new BoolType()) && t2.equals(new BoolType())) {
            return new BoolType();
        } else {
            throw new MyException("Logical operands must be boolean");
        }
    }


    @Override
    public String toString() {
        return "LogicalExpression{" +
                "left=" + left +
                ", right=" + right +
                ", op=" + op +
                '}';
    }
}
