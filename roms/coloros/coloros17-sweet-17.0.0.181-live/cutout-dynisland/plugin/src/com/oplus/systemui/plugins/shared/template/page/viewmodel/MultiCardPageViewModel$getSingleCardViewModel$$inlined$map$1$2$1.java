package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.viewmodel.MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2", f = "MultiCardPageViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
public final class MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ w this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1(w wVar, Continuation continuation) {
        super(continuation);
        this.this$0 = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
