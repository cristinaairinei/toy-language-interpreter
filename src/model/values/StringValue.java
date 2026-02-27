package model.values;

import model.types.IType;
import model.types.StringType;

public class StringValue implements IValue {
    private final String val;

    public StringValue(String val) {
        this.val = val;
    }

    public String getVal() {
        return val;
    }

    @Override
    public IType getType() {
        return new StringType(); //tipul
    }

    @Override
    public String toString() {
        return val;
    }

    @Override
    public boolean equals(Object another) {
        if (another instanceof StringValue other)
            return val.equals(other.val);
        return false;
    }
}
