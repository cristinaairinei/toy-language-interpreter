package model.expressions;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.types.IntType;
import model.values.IValue;
import model.values.IntValue;
import model.types.IType;

public class ArithExp implements IExp {
    private final IExp e1;
    private final IExp e2; //nu pot fi schimbate dupa crearea obiectului
    private final char op; // '+', '-', '*', '/'

    public ArithExp(char op, IExp e1, IExp e2) {
        this.op = op;
        this.e1 = e1;
        this.e2 = e2;
    } //constructor

    @Override
    public IValue eval(MyIDictionary<String, IValue> tbl, MyIHeap heap) throws MyException {
        IValue v1 = e1.eval(tbl, heap); //pt a afla valoarea lui e1, rec
        if (!(v1.getType().equals(new IntType())))
            throw new MyException("First operand is not an integer");

        IValue v2 = e2.eval(tbl, heap);
        if (!(v2.getType().equals(new IntType())))
            throw new MyException("Second operand is not an integer");

        int n1 = ((IntValue) v1).getVal();
        int n2 = ((IntValue) v2).getVal(); //transf in intval

        switch (op) {
            case '+': return new IntValue(n1 + n2);
            case '-': return new IntValue(n1 - n2);
            case '*': return new IntValue(n1 * n2);
            case '/':
                if (n2 == 0) throw new MyException("Division by zero");
                return new IntValue(n1 / n2);
            default: throw new MyException("Invalid arithmetic operator");
        }
    }
    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType t1 = e1.typecheck(typeEnv);
        IType t2 = e2.typecheck(typeEnv);

        if (t1.equals(new IntType()) && t2.equals(new IntType())) {
            return new IntType();
        } else {
            throw new MyException("Arithmetic operands must be int");
        }
    }


    @Override
    public String toString() {
        return e1.toString() + " " + op + " " + e2.toString();
    }
}
