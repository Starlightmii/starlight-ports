package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class k5 extends l5 {
    public final l5 c;

    public k5(Object obj, int i9, l5 l5Var) {
        super(obj, i9);
        this.c = l5Var;
    }

    @Override // com.google.common.collect.b5, com.google.common.collect.g5
    public final g5 getNext() {
        return this.c;
    }

    @Override // com.google.common.collect.l5, com.google.common.collect.g5
    public final Object getValue() {
        return MapMaker$Dummy.VALUE;
    }
}
