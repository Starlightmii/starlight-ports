package com.oplus.systemui.plugins.r8;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class U9 extends kotlinx.coroutines.c {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public C0473q2 e;

    public final void D(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j <= 0 && this.d) {
            I();
        }
    }

    public final void E(Q8 q8) {
        C0473q2 c0473q2 = this.e;
        if (c0473q2 == null) {
            c0473q2 = new C0473q2();
            this.e = c0473q2;
        }
        c0473q2.addLast(q8);
    }

    public final void F(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long G();

    public final boolean H() throws IllegalAccessException, InvocationTargetException {
        C0473q2 c0473q2 = this.e;
        if (c0473q2 == null) {
            return false;
        }
        Q8 q8 = (Q8) (c0473q2.isEmpty() ? null : c0473q2.removeFirst());
        if (q8 == null) {
            return false;
        }
        q8.run();
        return true;
    }

    public abstract void I();
}
