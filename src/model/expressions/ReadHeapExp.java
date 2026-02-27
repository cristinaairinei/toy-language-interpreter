package model.expressions;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.values.IValue;
import model.values.RefValue;
import model.types.IType;
import model.types.RefType;

//citește din heap la adresa găsită prin evaluarea expresiei(rh(expr))
//new(v,20);
//rH(v) => 20
public class ReadHeapExp implements IExp {
    private final IExp exp;

    public ReadHeapExp(IExp exp) {
        this.exp = exp;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symTable, MyIHeap heap) throws MyException {
        IValue value = exp.eval(symTable, heap);//evaluam expresia
        //mereu heap->pentru valori alocate cu new

        if (!(value instanceof RefValue ref))
            throw new MyException("expression does not evaluate to RefValue");

        int address = ref.getAddress(); //extragem adresa

        if (!heap.isDefined(address))
            throw new MyException(" invalid heap address");

        return heap.lookup(address);
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType t = exp.typecheck(typeEnv);//eval

        if (t instanceof RefType refType) {
            return refType.getInner();
        } else {
            throw new MyException("rH argument is not a RefType");
        }
    }


    @Override
    public String toString() {
        return "rH(" + exp + ")";
    }
}
