package com.pantanal.server.content.decision;

import android.content.ContentResolver;
import com.oplus.systemui.plugins.r8.AbstractC0361m2;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.SceneDecisionCenter$saveGroupCardRegistrationStatus$1", f = "SceneDecisionCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SceneDecisionCenter$saveGroupCardRegistrationStatus$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $status;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneDecisionCenter$saveGroupCardRegistrationStatus$1(int i, Continuation continuation) {
        super(2, continuation);
        this.$status = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SceneDecisionCenter$saveGroupCardRegistrationStatus$1(this.$status, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SceneDecisionCenter$saveGroupCardRegistrationStatus$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        ContentResolver contentResolver = com.pantanal.server.content.sdk.a.c.h().getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "StaticSdk.getApplicationContext().contentResolver");
        AbstractC0361m2.a(contentResolver, this.$status);
        Ze.e("SceneDecisionCenter", "saveGroupCardRegistrationStatus, status=" + this.$status + ", timestamp=" + System.currentTimeMillis());
        return Unit.a;
    }
}
