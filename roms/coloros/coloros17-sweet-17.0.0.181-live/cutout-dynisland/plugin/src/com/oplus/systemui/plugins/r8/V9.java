package com.oplus.systemui.plugins.r8;

import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class V9 extends X9 {
    public final C5 d;
    public final /* synthetic */ kotlinx.coroutines.e e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V9(kotlinx.coroutines.e eVar, long j, C5 c5) {
        super(j);
        this.e = eVar;
        this.d = c5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.w(this.e, Unit.a);
    }

    @Override // com.oplus.systemui.plugins.r8.X9
    public final String toString() {
        return super.toString() + this.d;
    }
}
