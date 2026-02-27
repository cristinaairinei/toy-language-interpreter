package model.values;

import model.types.IType;
import model.types.RefType;
//o adresă în heap
//tipul valorii de la acea adresă
public class RefValue implements IValue {
    private final int address;
    private final IType locationType;

    public RefValue(int address, IType locationType) {
        this.address = address;
        this.locationType = locationType;
    }//constr- o noua val de tip ref

    public int getAddress() {
        return address;
    }

    public IType getLocationType() {
        return locationType;
    }

    @Override
    public IType getType() {
        return new RefType(locationType);
    } //de tipul ref(...)

    @Override
    public String toString() {
        return "(" + address + ", " + locationType.toString() + ")";
    }

    @Override
    public boolean equals(Object another) {
        if (another instanceof RefValue other)
            return address == other.address && locationType.equals(other.locationType);
        return false;
    }
}
