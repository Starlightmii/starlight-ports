package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$special$$inlined$map$28$2", f = "MPSectionViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
public final class MPSectionViewModel$special$$inlined$map$28$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C0903k0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPSectionViewModel$special$$inlined$map$28$2$1(C0903k0 c0903k0, Continuation continuation) {
        super(continuation);
        this.this$0 = c0903k0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
