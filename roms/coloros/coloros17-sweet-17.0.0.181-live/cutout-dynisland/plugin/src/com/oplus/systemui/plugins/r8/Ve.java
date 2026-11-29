package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public class Ve {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(Ve.class, Object.class, "_cur");

    @Volatile
    private volatile Object _cur = new Xe(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            Xe xe = (Xe) atomicReferenceFieldUpdater.get(this);
            int iA = xe.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                atomicReferenceFieldUpdater.compareAndSet(this, xe, xe.c());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final int b() {
        Xe xe = (Xe) a.get(this);
        xe.getClass();
        long j = Xe.f.get(xe);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object c() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            Xe xe = (Xe) atomicReferenceFieldUpdater.get(this);
            Object objD = xe.d();
            if (objD != Xe.g) {
                return objD;
            }
            atomicReferenceFieldUpdater.compareAndSet(this, xe, xe.c());
        }
    }
}
