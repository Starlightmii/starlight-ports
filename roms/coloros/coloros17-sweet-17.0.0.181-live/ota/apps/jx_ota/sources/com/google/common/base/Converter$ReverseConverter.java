package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Converter$ReverseConverter<A, B> extends l implements Serializable {
    private static final long serialVersionUID = 0;
    final l original;

    public Converter$ReverseConverter(l lVar) {
        this.original = lVar;
    }

    @Override // com.google.common.base.l
    public B correctedDoBackward(A a10) {
        return (B) this.original.correctedDoForward(a10);
    }

    @Override // com.google.common.base.l
    public A correctedDoForward(B b4) {
        return (A) this.original.correctedDoBackward(b4);
    }

    @Override // com.google.common.base.l
    public B doBackward(A a10) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.l
    public A doForward(B b4) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.l, com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Converter$ReverseConverter) {
            return this.original.equals(((Converter$ReverseConverter) obj).original);
        }
        return false;
    }

    public int hashCode() {
        return ~this.original.hashCode();
    }

    @Override // com.google.common.base.l
    public l reverse() {
        return this.original;
    }

    public String toString() {
        return this.original + ".reverse()";
    }
}
