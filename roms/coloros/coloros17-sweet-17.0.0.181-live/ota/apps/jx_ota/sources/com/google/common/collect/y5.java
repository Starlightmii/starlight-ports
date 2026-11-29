package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public class y5 extends c5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f6549b;

    public y5(ReferenceQueue referenceQueue, Object obj, int i9) {
        super(referenceQueue, obj, i9);
        this.f6549b = null;
    }

    @Override // com.google.common.collect.g5
    public final Object getValue() {
        return this.f6549b;
    }
}
