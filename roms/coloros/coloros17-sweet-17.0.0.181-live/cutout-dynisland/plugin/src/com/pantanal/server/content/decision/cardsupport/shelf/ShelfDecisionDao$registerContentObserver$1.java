package com.pantanal.server.content.decision.cardsupport.shelf;

import android.database.ContentObserver;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ul;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.cardsupport.shelf.ShelfDecisionDao$registerContentObserver$1", f = "ShelfDecisionDao.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ShelfDecisionDao$registerContentObserver$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContentObserver $observer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShelfDecisionDao$registerContentObserver$1(ContentObserver contentObserver, Continuation continuation) {
        super(2, continuation);
        this.$observer = contentObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShelfDecisionDao$registerContentObserver$1(this.$observer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((ShelfDecisionDao$registerContentObserver$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        try {
            com.pantanal.server.content.sdk.a.c.h().getContentResolver().registerContentObserver(Ul.a, false, this.$observer);
        } catch (Exception e) {
            Ze.d("ShelfDecisionDao", "registerContentObserver error", e);
        }
        return Unit.a;
    }
}
