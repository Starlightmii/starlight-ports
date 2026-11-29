package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Converter$IdentityConverter<T> extends l implements Serializable {
    static final l INSTANCE = new Converter$IdentityConverter();
    private static final long serialVersionUID = 0;

    private Converter$IdentityConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.base.l
    public <S> l doAndThen(l lVar) {
        y.l(lVar, "otherConverter");
        return lVar;
    }

    @Override // com.google.common.base.l
    public T doBackward(T t4) {
        return t4;
    }

    @Override // com.google.common.base.l
    public T doForward(T t4) {
        return t4;
    }

    @Override // com.google.common.base.l
    public Converter$IdentityConverter<T> reverse() {
        return this;
    }

    public String toString() {
        return "Converter.identity()";
    }
}
