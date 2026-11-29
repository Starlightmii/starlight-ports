package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class x5 extends y5 {
    public final y5 c;

    public x5(ReferenceQueue referenceQueue, Object obj, int i9, y5 y5Var) {
        super(referenceQueue, obj, i9);
        this.c = y5Var;
    }

    @Override // com.google.common.collect.c5, com.google.common.collect.g5
    public final g5 getNext() {
        return this.c;
    }
}
