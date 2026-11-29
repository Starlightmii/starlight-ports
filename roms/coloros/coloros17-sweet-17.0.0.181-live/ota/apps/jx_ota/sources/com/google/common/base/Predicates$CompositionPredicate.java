package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$CompositionPredicate<A, B> implements w, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final o f6005f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final w f6006p;

    public Predicates$CompositionPredicate(w wVar, o oVar, x xVar) {
        wVar.getClass();
        this.f6006p = wVar;
        oVar.getClass();
        this.f6005f = oVar;
    }

    @Override // com.google.common.base.w
    public boolean apply(A a10) {
        return this.f6006p.apply(this.f6005f.apply(a10));
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (!(obj instanceof Predicates$CompositionPredicate)) {
            return false;
        }
        Predicates$CompositionPredicate predicates$CompositionPredicate = (Predicates$CompositionPredicate) obj;
        return this.f6005f.equals(predicates$CompositionPredicate.f6005f) && this.f6006p.equals(predicates$CompositionPredicate.f6006p);
    }

    public int hashCode() {
        return this.f6006p.hashCode() ^ this.f6005f.hashCode();
    }

    public String toString() {
        return this.f6006p + "(" + this.f6005f + ")";
    }
}
