package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Converter$ConverterComposition<A, B, C> extends l implements Serializable {
    private static final long serialVersionUID = 0;
    final l first;
    final l second;

    public Converter$ConverterComposition(l lVar, l lVar2) {
        this.first = lVar;
        this.second = lVar2;
    }

    @Override // com.google.common.base.l
    public A correctedDoBackward(C c) {
        return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c));
    }

    @Override // com.google.common.base.l
    public C correctedDoForward(A a10) {
        return (C) this.second.correctedDoForward(this.first.correctedDoForward(a10));
    }

    @Override // com.google.common.base.l
    public A doBackward(C c) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.l
    public C doForward(A a10) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.l, com.google.common.base.o
    public boolean equals(Object obj) {
        if (!(obj instanceof Converter$ConverterComposition)) {
            return false;
        }
        Converter$ConverterComposition converter$ConverterComposition = (Converter$ConverterComposition) obj;
        return this.first.equals(converter$ConverterComposition.first) && this.second.equals(converter$ConverterComposition.second);
    }

    public int hashCode() {
        return this.second.hashCode() + (this.first.hashCode() * 31);
    }

    public String toString() {
        return this.first + ".andThen(" + this.second + ")";
    }
}
