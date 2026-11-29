package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes2.dex */
public final class W9 extends X9 {
    public final Runnable d;

    public W9(long j, Runnable runnable) {
        super(j);
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.run();
    }

    @Override // com.oplus.systemui.plugins.r8.X9
    public final String toString() {
        return super.toString() + this.d;
    }
}
