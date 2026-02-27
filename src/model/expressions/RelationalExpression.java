package model.expressions;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.values.*;
import model.types.IType;
import model.types.IntType;
import model.types.BoolType;


public class RelationalExpression implements IExp {
    private final IExp e1, e2;
    private final String op;

    public RelationalExpression(IExp e1, IExp e2, String op) {
        this.e1 = e1;
        this.e2 = e2;
        this.op = op;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> tbl, MyIHeap heap) throws MyException {
        IValue v1 = e1.eval(tbl, heap);
        IValue v2 = e2.eval(tbl, heap);

        if (!(v1 instanceof IntValue) || !(v2 instanceof IntValue))
            throw new MyException("Both operands must be integers");

        int n1 = ((IntValue)v1).getVal();
        int n2 = ((IntValue)v2).getVal();

        return switch (op) {
            case "<" -> new BoolValue(n1 < n2);
            case "<=" -> new BoolValue(n1 <= n2);
            case "==" -> new BoolValue(n1 == n2);
            case "!=" -> new BoolValue(n1 != n2);
            case ">" -> new BoolValue(n1 > n2);
            case ">=" -> new BoolValue(n1 >= n2);
            default -> throw new MyException("Invalid relational operator");
        };
    }
    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType t1 = e1.typecheck(typeEnv);
        IType t2 = e2.typecheck(typeEnv);

        if (t1 instanceof IntType && t2 instanceof IntType) {
            return new BoolType();
        } else {
            throw new MyException("Relational operands must be int");
        }
    }


    public String toString() {
        return e1 + " " + op + " " + e2;
    }
}
