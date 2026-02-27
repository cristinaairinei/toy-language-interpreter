package model.values;

import model.types.IType;
import model.types.IntType;

public class IntValue implements IValue{
    private int val;
    public IntValue(int v){val=v;} //constr
    public int getVal() {return val;} //getter
    public String toString()
    {
        return String.valueOf(val);
    }
    public IType getType() { return new IntType();}
}