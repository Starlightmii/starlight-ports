package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.viewmodel.SingleCardPageViewModel$special$$inlined$map$10$2", f = "SingleCardPageViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
public final class SingleCardPageViewModel$special$$inlined$map$10$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ E this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCardPageViewModel$special$$inlined$map$10$2$1(E e, Continuation continuation) {
        super(continuation);
        this.this$0 = e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
