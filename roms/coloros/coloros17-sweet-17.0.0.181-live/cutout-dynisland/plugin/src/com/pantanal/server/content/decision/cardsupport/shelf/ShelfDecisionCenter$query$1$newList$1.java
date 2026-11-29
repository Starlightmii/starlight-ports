package com.pantanal.server.content.decision.cardsupport.shelf;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ul;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.cardsupport.shelf.ShelfDecisionCenter$query$1$newList$1", f = "ShelfDecisionCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ShelfDecisionCenter$query$1$newList$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super List<ServiceInfo>>, Object> {
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShelfDecisionCenter$query$1$newList$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super List<ServiceInfo>> continuation) {
        return ((ShelfDecisionCenter$query$1$newList$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        b.c.getClass();
        ((Ul) b.f.getValue()).getClass();
        return Ul.b();
    }
}
