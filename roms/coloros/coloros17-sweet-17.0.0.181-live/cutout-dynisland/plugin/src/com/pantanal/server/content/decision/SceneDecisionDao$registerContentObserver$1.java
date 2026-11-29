package com.pantanal.server.content.decision;

import android.database.ContentObserver;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.SceneDecisionDao$registerContentObserver$1", f = "SceneDecisionDao.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SceneDecisionDao$registerContentObserver$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContentObserver $observer;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneDecisionDao$registerContentObserver$1(ContentObserver contentObserver, c cVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$observer = contentObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SceneDecisionDao$registerContentObserver$1(this.$observer, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SceneDecisionDao$registerContentObserver$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        ContentObserver contentObserver = this.$observer;
        synchronized (cVar) {
            if (!cVar.b.get()) {
                try {
                    C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
                    IUserContext iUserContext = c0730z8.j().b;
                    if (iUserContext == null) {
                        unit = null;
                    } else {
                        Ze.e("SceneDecisionDao", "get IUserContext,call DecisionDao register()");
                        Uri SCENE_DECISION_URI = (Uri) c.c.getValue();
                        Intrinsics.checkNotNullExpressionValue(SCENE_DECISION_URI, "SCENE_DECISION_URI");
                        iUserContext.registerContentObserver(SCENE_DECISION_URI, true, contentObserver);
                        cVar.b.set(true);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        c0730z8.h().getContentResolver().registerContentObserver((Uri) c.c.getValue(), false, contentObserver);
                        Unit unit2 = Unit.a;
                        Ze.e("SceneDecisionDao", "get Context,call DecisionDao register()");
                        cVar.b.set(true);
                    }
                    objA = Unit.a;
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    Ze.c("SceneDecisionDao", Intrinsics.stringPlus("registerContentObserver error:", thA.getMessage()));
                    cVar.b.set(false);
                }
            }
        }
        return Unit.a;
    }
}
