package com.pantanal.server.content.sdk;

import android.content.pm.ApplicationInfo;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.sdk.StaticSdk$getExportConfig$1", f = "StaticSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StaticSdk$getExportConfig$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StaticSdk$getExportConfig$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((StaticSdk$getExportConfig$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        try {
            ApplicationInfo applicationInfo = a.c.h().getPackageManager().getApplicationInfo("com.oplus.pantanal.ums", 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationContext().…TA_DATA\n                )");
            a.i = applicationInfo.metaData.getBoolean("IS_EXPORT");
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (Result.a(objA) != null) {
            Ze.c("StaticSdk", Intrinsics.stringPlus("get export error:", Boxing.boxBoolean(a.i)));
        }
        return Unit.a;
    }
}
