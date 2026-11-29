package com.pantanal.server.content.exception;

import android.net.Uri;
import com.oplus.systemui.plugins.r8.C0024a;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1", f = "AbnormalCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Long>, Object> {
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1(Uri uri, Continuation continuation) {
        super(2, continuation);
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1(this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Long> continuation) {
        return ((AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String queryParameter;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        b.c.getClass();
        C0024a c0024a = (C0024a) b.e.getValue();
        Uri uri = this.$uri;
        c0024a.getClass();
        long j = 0;
        if (uri != null && (queryParameter = uri.getQueryParameter("timestamp")) != null) {
            j = Long.parseLong(queryParameter);
        }
        Ze.a("AbnormalDao", Intrinsics.stringPlus("getKilledAppTimestamp result = ", Long.valueOf(j)));
        return Boxing.boxLong(j);
    }
}
