package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0602uk extends AbstractC0302k implements CoroutineStackFrame {
    public final Continuation e;

    public C0602uk(Continuation continuation, CoroutineContext coroutineContext) {
        super(coroutineContext, true);
        this.e = continuation;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final boolean E() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.e;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public void k(Object obj) {
        fr.L(AbstractC0324kl.H(obj), IntrinsicsKt.intercepted(this.e));
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public void l(Object obj) {
        this.e.resumeWith(AbstractC0324kl.H(obj));
    }
}
