package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.wrapper.impl.NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2", f = "NormalCapsuleWrapper.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
public final class NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1(j jVar, Continuation continuation) {
        super(continuation);
        this.this$0 = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
