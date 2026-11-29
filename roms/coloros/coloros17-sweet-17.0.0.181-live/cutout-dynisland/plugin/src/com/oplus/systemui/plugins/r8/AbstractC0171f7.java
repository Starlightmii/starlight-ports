package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0171f7 {
    public static final C0248i0 a = new C0248i0(12, "CLOSED");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.systemui.plugins.r8.k6] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.oplus.systemui.plugins.r8.g7, com.oplus.systemui.plugins.r8.jl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static final Object a(C0309k6 c0309k6, long j, Function2 function2) {
        while (true) {
            long j2 = c0309k6.d;
            if (j2 >= j && !c0309k6.c()) {
                return c0309k6;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC0199g7.b;
            Object obj = atomicReferenceFieldUpdater.get(c0309k6);
            C0248i0 c0248i0 = a;
            if (obj == c0248i0) {
                return c0248i0;
            }
            AbstractC0296jl abstractC0296jl = (AbstractC0296jl) ((AbstractC0199g7) obj);
            if (abstractC0296jl != null) {
                c0309k6 = abstractC0296jl;
            } else {
                AbstractC0296jl abstractC0296jl2 = (AbstractC0296jl) function2.invoke(Long.valueOf(j2 + 1), c0309k6);
                if (atomicReferenceFieldUpdater.compareAndSet(c0309k6, null, abstractC0296jl2)) {
                    if (c0309k6.c()) {
                        c0309k6.d();
                    }
                    c0309k6 = abstractC0296jl2;
                }
            }
        }
    }
}
