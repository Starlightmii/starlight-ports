package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Functions$FunctionComposition<A, B, C> implements o, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f6001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f6002g;

    public Functions$FunctionComposition(o oVar, o oVar2) {
        oVar.getClass();
        this.f6002g = oVar;
        oVar2.getClass();
        this.f6001f = oVar2;
    }

    @Override // com.google.common.base.o
    public C apply(A a10) {
        return (C) this.f6002g.apply(this.f6001f.apply(a10));
    }

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        if (!(obj instanceof Functions$FunctionComposition)) {
            return false;
        }
        Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
        return this.f6001f.equals(functions$FunctionComposition.f6001f) && this.f6002g.equals(functions$FunctionComposition.f6002g);
    }

    public int hashCode() {
        return this.f6002g.hashCode() ^ this.f6001f.hashCode();
    }

    public String toString() {
        return this.f6002g + "(" + this.f6001f + ")";
    }
}
