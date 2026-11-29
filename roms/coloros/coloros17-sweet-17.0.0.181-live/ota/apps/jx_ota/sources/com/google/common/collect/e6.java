package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class e6 extends WeakReference implements d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g5 f6325a;

    public e6(ReferenceQueue referenceQueue, Object obj, g5 g5Var) {
        super(obj, referenceQueue);
        this.f6325a = g5Var;
    }

    @Override // com.google.common.collect.d6
    public final d6 a(ReferenceQueue referenceQueue, c6 c6Var) {
        return new e6(referenceQueue, get(), c6Var);
    }

    @Override // com.google.common.collect.d6
    public final g5 b() {
        return this.f6325a;
    }
}
