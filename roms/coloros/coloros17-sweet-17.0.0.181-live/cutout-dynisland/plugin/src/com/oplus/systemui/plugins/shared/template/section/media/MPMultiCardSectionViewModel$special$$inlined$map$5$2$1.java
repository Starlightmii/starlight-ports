package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPMultiCardSectionViewModel$special$$inlined$map$5$2", f = "MPMultiCardSectionViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
public final class MPMultiCardSectionViewModel$special$$inlined$map$5$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ K this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPMultiCardSectionViewModel$special$$inlined$map$5$2$1(K k, Continuation continuation) {
        super(continuation);
        this.this$0 = k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
