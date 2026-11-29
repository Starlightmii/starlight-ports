package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends r5 {
    public final r5 d;

    public q5(Object obj, int i9, r5 r5Var) {
        super(obj, i9);
        this.d = r5Var;
    }

    @Override // com.google.common.collect.b5, com.google.common.collect.g5
    public final g5 getNext() {
        return this.d;
    }
}
