package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    public B[] b;
    public int c;
    public int d;
    public Rm e;

    public final B b() {
        B bC;
        Rm rm;
        synchronized (this) {
            try {
                B[] bArrD = this.b;
                if (bArrD == null) {
                    bArrD = d();
                    this.b = bArrD;
                } else if (this.c >= bArrD.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(bArrD, bArrD.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                    this.b = (B[]) objArrCopyOf;
                    bArrD = (B[]) objArrCopyOf;
                }
                int i = this.d;
                do {
                    bC = bArrD[i];
                    if (bC == null) {
                        bC = c();
                        bArrD[i] = bC;
                    }
                    i++;
                    if (i >= bArrD.length) {
                        i = 0;
                    }
                    Intrinsics.checkNotNull(bC, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!bC.a(this));
                this.d = i;
                this.c++;
                rm = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (rm != null) {
            rm.w(1);
        }
        return bC;
    }

    public abstract B c();

    public abstract B[] d();

    public final void e(B b) {
        Rm rm;
        int i;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i2 = this.c - 1;
                this.c = i2;
                rm = this.e;
                if (i2 == 0) {
                    this.d = 0;
                }
                Intrinsics.checkNotNull(b, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrB = b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                continuation.resumeWith(Unit.a);
            }
        }
        if (rm != null) {
            rm.w(-1);
        }
    }

    public final Rm f() {
        Rm rm;
        synchronized (this) {
            rm = this.e;
            if (rm == null) {
                int i = this.c;
                rm = new Rm();
                rm.o(Integer.valueOf(i));
                this.e = rm;
            }
        }
        return rm;
    }
}
