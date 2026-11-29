package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Converter$FunctionBasedConverter<A, B> extends l implements Serializable {
    private final o backwardFunction;
    private final o forwardFunction;

    public Converter$FunctionBasedConverter(o oVar, o oVar2, k kVar) {
        oVar.getClass();
        this.forwardFunction = oVar;
        oVar2.getClass();
        this.backwardFunction = oVar2;
    }

    @Override // com.google.common.base.l
    public A doBackward(B b4) {
        return (A) this.backwardFunction.apply(b4);
    }

    @Override // com.google.common.base.l
    public B doForward(A a10) {
        return (B) this.forwardFunction.apply(a10);
    }

    @Override // com.google.common.base.l, com.google.common.base.o
    public boolean equals(Object obj) {
        if (!(obj instanceof Converter$FunctionBasedConverter)) {
            return false;
        }
        Converter$FunctionBasedConverter converter$FunctionBasedConverter = (Converter$FunctionBasedConverter) obj;
        return this.forwardFunction.equals(converter$FunctionBasedConverter.forwardFunction) && this.backwardFunction.equals(converter$FunctionBasedConverter.backwardFunction);
    }

    public int hashCode() {
        return this.backwardFunction.hashCode() + (this.forwardFunction.hashCode() * 31);
    }

    public String toString() {
        return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
    }
}
