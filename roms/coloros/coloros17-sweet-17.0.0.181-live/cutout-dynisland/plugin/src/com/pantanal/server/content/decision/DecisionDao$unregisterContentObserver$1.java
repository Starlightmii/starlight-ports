package com.pantanal.server.content.decision;

import android.database.ContentObserver;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.DecisionDao$unregisterContentObserver$1", f = "DecisionDao.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DecisionDao$unregisterContentObserver$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContentObserver $observer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecisionDao$unregisterContentObserver$1(ContentObserver contentObserver, Continuation continuation) {
        super(2, continuation);
        this.$observer = contentObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DecisionDao$unregisterContentObserver$1(this.$observer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((DecisionDao$unregisterContentObserver$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        try {
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            IUserContext iUserContext = c0730z8.j().b;
            if (iUserContext == null) {
                unit = null;
            } else {
                ContentObserver contentObserver = this.$observer;
                Ze.f("DecisionDao", "get IUserContext,call DecisionDao unRegister()");
                iUserContext.unregisterContentObserver(contentObserver);
                unit = Unit.a;
            }
            if (unit == null) {
                c0730z8.h().getContentResolver().unregisterContentObserver(this.$observer);
                Unit unit2 = Unit.a;
                Ze.f("DecisionDao", "get Context,call DecisionDao unRegister()");
            }
        } catch (Exception e) {
            Ze.d("DecisionDao", "unregisterContentObserver error", e);
        }
        return Unit.a;
    }
}
