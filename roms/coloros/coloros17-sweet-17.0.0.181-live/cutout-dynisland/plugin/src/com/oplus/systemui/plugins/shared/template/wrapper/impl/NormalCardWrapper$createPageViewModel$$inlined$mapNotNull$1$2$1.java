package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.wrapper.impl.NormalCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2", f = "NormalCardWrapper.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
public final class NormalCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1(o oVar, Continuation continuation) {
        super(continuation);
        this.this$0 = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
