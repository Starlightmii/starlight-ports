package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class X8 implements Qa {
    public final Qa b;
    public final Function1 c;
    public final Function2 d;

    public X8(Qa qa, Function1 function1, Function2 function2) {
        this.b = qa;
        this.c = function1;
        this.d = function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.systemui.plugins.r8.i0] */
    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = fr.p;
        Object objL = this.b.l(new kotlinx.coroutines.flow.b(this, objectRef, ra), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
    }
}
