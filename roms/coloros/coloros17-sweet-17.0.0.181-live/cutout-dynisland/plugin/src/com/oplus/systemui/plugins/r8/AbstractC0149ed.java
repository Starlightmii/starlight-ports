package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0149ed extends kotlinx.coroutines.internal.a implements V8, Cc, Function1 {
    public C0261id e;

    @Override // com.oplus.systemui.plugins.r8.Cc
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.Cc
    public final Yg c() {
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.V8
    public final void dispose() {
        Object objZ;
        Object objF;
        kotlinx.coroutines.internal.a aVar;
        Bj bj;
        C0261id c0261idI = i();
        do {
            objZ = c0261idI.z();
            if (!(objZ instanceof AbstractC0149ed)) {
                if (!(objZ instanceof Cc) || ((Cc) objZ).c() == null) {
                    return;
                }
                do {
                    objF = f();
                    if (objF instanceof Bj) {
                        kotlinx.coroutines.internal.a aVar2 = ((Bj) objF).a;
                        return;
                    }
                    if (objF == this) {
                        return;
                    }
                    Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    aVar = (kotlinx.coroutines.internal.a) objF;
                    aVar.getClass();
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.a.d;
                    bj = (Bj) atomicReferenceFieldUpdater.get(aVar);
                    if (bj == null) {
                        bj = new Bj(aVar);
                        atomicReferenceFieldUpdater.lazySet(aVar, bj);
                    }
                } while (!kotlinx.coroutines.internal.a.b.compareAndSet(this, objF, bj));
                aVar.d();
                return;
            }
            if (objZ != this) {
                return;
            }
        } while (!C0261id.b.compareAndSet(c0261idI, objZ, fr.o));
    }

    public InterfaceC0066bd getParent() {
        return i();
    }

    public final C0261id i() {
        C0261id c0261id = this.e;
        if (c0261id != null) {
            return c0261id;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public abstract void j(Throwable th);

    @Override // kotlinx.coroutines.internal.a
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0423o8.t(this) + "[job@" + AbstractC0423o8.t(i()) + ']';
    }
}
