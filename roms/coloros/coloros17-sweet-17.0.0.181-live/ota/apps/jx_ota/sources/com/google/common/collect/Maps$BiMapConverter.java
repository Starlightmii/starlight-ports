package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Maps$BiMapConverter<A, B> extends com.google.common.base.l implements Serializable {
    private static final long serialVersionUID = 0;
    private final v0 bimap;

    public Maps$BiMapConverter(v0 v0Var) {
        v0Var.getClass();
        this.bimap = v0Var;
    }

    @Override // com.google.common.base.l
    public A doBackward(B b4) {
        A a10 = (A) this.bimap.inverse().get(b4);
        com.google.common.base.y.i(a10 != null, "No non-null mapping present for input: %s", b4);
        return a10;
    }

    @Override // com.google.common.base.l
    public B doForward(A a10) {
        B b4 = (B) this.bimap.get(a10);
        com.google.common.base.y.i(b4 != null, "No non-null mapping present for input: %s", a10);
        return b4;
    }

    @Override // com.google.common.base.l, com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Maps$BiMapConverter) {
            return this.bimap.equals(((Maps$BiMapConverter) obj).bimap);
        }
        return false;
    }

    public int hashCode() {
        return this.bimap.hashCode();
    }

    public String toString() {
        return "Maps.asConverter(" + this.bimap + ")";
    }
}
