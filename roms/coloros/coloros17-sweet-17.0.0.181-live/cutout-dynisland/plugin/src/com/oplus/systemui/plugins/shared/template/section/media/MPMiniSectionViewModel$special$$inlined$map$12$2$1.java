package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPMiniSectionViewModel$special$$inlined$map$12$2", f = "MPMiniSectionViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
public final class MPMiniSectionViewModel$special$$inlined$map$12$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C0921u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPMiniSectionViewModel$special$$inlined$map$12$2$1(C0921u c0921u, Continuation continuation) {
        super(continuation);
        this.this$0 = c0921u;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
