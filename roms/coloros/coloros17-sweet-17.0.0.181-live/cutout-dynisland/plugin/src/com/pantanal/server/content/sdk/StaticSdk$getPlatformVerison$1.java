package com.pantanal.server.content.sdk;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.hlog.HLogFilesCollector;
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

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.pantanal.server.content.sdk.StaticSdk$getPlatformVerison$1", f = "StaticSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StaticSdk$getPlatformVerison$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StaticSdk$getPlatformVerison$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((StaticSdk$getPlatformVerison$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        try {
            C0730z8 c0730z8 = a.c;
            IUserContext iUserContext = c0730z8.j().b;
            if (iUserContext != null) {
                Uri UPK_ENGINE_VERSION_URI = a.d;
                Intrinsics.checkNotNullExpressionValue(UPK_ENGINE_VERSION_URI, "UPK_ENGINE_VERSION_URI");
                contentProviderClientAcquireUnstableContentProviderClient = iUserContext.acquireUnstableContentProviderClient(UPK_ENGINE_VERSION_URI);
            } else {
                contentProviderClientAcquireUnstableContentProviderClient = c0730z8.h().getContentResolver().acquireUnstableContentProviderClient(a.d);
            }
            objA = null;
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(a.d, null, null, null);
                    if (cursorQuery == null) {
                        unit = null;
                    } else {
                        try {
                            cursorQuery.moveToFirst();
                            int i = cursorQuery.getInt(cursorQuery.getColumnIndex(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE));
                            a.g = i;
                            Ze.a("StaticSdk", Intrinsics.stringPlus("get platform version:", Boxing.boxInt(i)));
                            Unit unit2 = Unit.a;
                            cursorQuery.close();
                            unit = Unit.a;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0423o8.g(cursorQuery, th);
                                throw th2;
                            }
                        }
                    }
                    AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                    objA = unit;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th3);
                        throw th4;
                    }
                }
            }
        } catch (Throwable th5) {
            objA = b.a(th5);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.c("StaticSdk", Intrinsics.stringPlus("getPlatformVersion error,", thA.getMessage()));
        }
        return Unit.a;
    }
}
