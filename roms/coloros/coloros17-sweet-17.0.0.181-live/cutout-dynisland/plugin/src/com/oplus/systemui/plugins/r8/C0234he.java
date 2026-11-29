package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0234he extends Cm {
    public final Continuation e;

    public C0234he(CoroutineContext coroutineContext, Function2 function2) {
        super(coroutineContext, false);
        this.e = IntrinsicsKt.createCoroutineUnintercepted(function2, this, this);
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final void K() {
        try {
            fr.L(Unit.a, IntrinsicsKt.intercepted(this.e));
        } catch (Throwable th) {
            resumeWith(kotlin.b.a(th));
            throw th;
        }
    }
}
