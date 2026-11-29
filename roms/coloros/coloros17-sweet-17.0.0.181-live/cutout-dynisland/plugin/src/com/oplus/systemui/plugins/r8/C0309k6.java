package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0309k6 extends AbstractC0296jl {
    public final kotlinx.coroutines.channels.a f;
    public final AtomicReferenceArray g;

    public C0309k6(long j, C0309k6 c0309k6, kotlinx.coroutines.channels.a aVar, int i) {
        super(j, c0309k6, i);
        this.f = aVar;
        this.g = new AtomicReferenceArray(AbstractC0474q3.b * 2);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0296jl
    public final int f() {
        return AbstractC0474q3.b;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0296jl
    public final void g(int i, CoroutineContext coroutineContext) {
        kotlinx.coroutines.channels.a aVar;
        int i2 = AbstractC0474q3.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.g.get(i * 2);
        while (true) {
            Object objK = k(i);
            boolean z2 = objK instanceof Eq;
            aVar = this.f;
            if (z2 || (objK instanceof Fq)) {
                if (j(i, objK, z ? AbstractC0474q3.j : AbstractC0474q3.k)) {
                    m(i, null);
                    l(i, !z);
                    if (z) {
                        Intrinsics.checkNotNull(aVar);
                        aVar.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objK == AbstractC0474q3.j || objK == AbstractC0474q3.k) {
                    break;
                }
                if (objK != AbstractC0474q3.g && objK != AbstractC0474q3.f) {
                    if (objK == AbstractC0474q3.i || objK == AbstractC0474q3.d || objK == AbstractC0474q3.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i, null);
        if (z) {
            Intrinsics.checkNotNull(aVar);
            aVar.getClass();
        }
    }

    public final boolean j(int i, Object obj, Object obj2) {
        return this.g.compareAndSet((i * 2) + 1, obj, obj2);
    }

    public final Object k(int i) {
        return this.g.get((i * 2) + 1);
    }

    public final void l(int i, boolean z) {
        if (z) {
            kotlinx.coroutines.channels.a aVar = this.f;
            Intrinsics.checkNotNull(aVar);
            aVar.I((this.d * ((long) AbstractC0474q3.b)) + ((long) i));
        }
        h();
    }

    public final void m(int i, Object obj) {
        this.g.lazySet(i * 2, obj);
    }

    public final void n(int i, C0248i0 c0248i0) {
        this.g.set((i * 2) + 1, c0248i0);
    }
}
