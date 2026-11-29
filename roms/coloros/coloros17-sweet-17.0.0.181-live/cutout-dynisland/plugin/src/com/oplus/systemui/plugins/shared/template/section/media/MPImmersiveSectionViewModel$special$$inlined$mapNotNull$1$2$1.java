package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2", f = "MPImmersiveSectionViewModel.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
public final class MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C0912p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1(C0912p c0912p, Continuation continuation) {
        super(continuation);
        this.this$0 = c0912p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
