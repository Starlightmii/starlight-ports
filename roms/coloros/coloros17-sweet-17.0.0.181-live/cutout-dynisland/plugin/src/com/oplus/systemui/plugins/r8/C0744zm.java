package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0744zm implements Continuation, CoroutineStackFrame {
    public final Continuation b;
    public final CoroutineContext c;

    public C0744zm(Continuation continuation, CoroutineContext coroutineContext) {
        this.b = continuation;
        this.c = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.b;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.c;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.b.resumeWith(obj);
    }
}
