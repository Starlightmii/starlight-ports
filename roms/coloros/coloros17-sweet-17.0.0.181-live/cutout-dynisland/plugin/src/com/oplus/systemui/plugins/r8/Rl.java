package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class Rl extends B {
    public long a;
    public C5 b;

    @Override // com.oplus.systemui.plugins.r8.B
    public final boolean a(A a) {
        kotlinx.coroutines.flow.l lVar = (kotlinx.coroutines.flow.l) a;
        if (this.a >= 0) {
            return false;
        }
        long j = lVar.g;
        if (j < lVar.h) {
            lVar.h = j;
        }
        this.a = j;
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.B
    public final Continuation[] b(A a) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((kotlinx.coroutines.flow.l) a).u(j);
    }
}
