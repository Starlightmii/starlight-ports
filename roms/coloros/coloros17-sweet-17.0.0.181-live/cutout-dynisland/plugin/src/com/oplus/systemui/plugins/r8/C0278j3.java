package com.oplus.systemui.plugins.r8;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0278j3 extends AbstractC0302k {
    public final Thread e;
    public final U9 f;

    public C0278j3(CoroutineContext coroutineContext, Thread thread, U9 u9) {
        super(coroutineContext, true);
        this.e = thread;
        this.f = u9;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final void k(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.e;
        if (Intrinsics.areEqual(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
