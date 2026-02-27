package model.types;

import model.values.IValue;
import model.values.RefValue;
// o adresă în heap către o valoare de alt tip.
public class RefType implements IType {
    private final IType inner; //tipul din interior al referinței.

    public RefType(IType inner) {
        this.inner = inner;
    }

    public IType getInner() {
        return inner;
    }//RefType(IntType).getInner() -> IntType

    @Override
    public boolean equals(Object another) {
        if (another instanceof RefType other)
            return inner.equals(other.inner);
        return false;
    }

    @Override
    public IValue defaultValue() {
        return new RefValue(0, inner); //null ptr
    }

    @Override
    public String toString() {
        return "Ref(" + inner.toString() + ")";
    }
}
