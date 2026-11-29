package com.pantanal.server.content.upkmanage.config;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0255i7;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.upkmanage.config.IServiceListCenter$queryAndNotify$1$newList$1", f = "IServiceListCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class IServiceListCenter$queryAndNotify$1$newList$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super List<Object>>, Object> {
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IServiceListCenter$queryAndNotify$1$newList$1(a aVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IServiceListCenter$queryAndNotify$1$newList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super List<Object>> continuation) {
        return ((IServiceListCenter$queryAndNotify$1$newList$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        C0255i7 c0255i7 = this.this$0.b;
        try {
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            IUserContext iUserContext = c0730z8.j().b;
            Uri SERVICE_CONFIG_URI = C0255i7.h;
            Intrinsics.checkNotNullExpressionValue(SERVICE_CONFIG_URI, "SERVICE_CONFIG_URI");
            if (iUserContext != null) {
                Ze.e("ConfigDao", "get IUserContext,call IServiceDao query()");
                SERVICE_CONFIG_URI = Hc.q(SERVICE_CONFIG_URI);
                contentProviderClientAcquireUnstableContentProviderClient = iUserContext.acquireUnstableContentProviderClient(SERVICE_CONFIG_URI);
            } else {
                Ze.e("ConfigDao", "get Context,call IServiceDao query()");
                ContentResolver contentResolver = c0730z8.h().getContentResolver();
                Intrinsics.checkNotNullExpressionValue(SERVICE_CONFIG_URI, "SERVICE_CONFIG_URI");
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(SERVICE_CONFIG_URI);
            }
            ContentProviderClient contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            Uri uri = SERVICE_CONFIG_URI;
            if (contentProviderClient != null) {
                try {
                    Cursor cursorQuery = contentProviderClient.query(uri, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            Ze.a("ConfigDao", Intrinsics.stringPlus("query , cursor count: ", Integer.valueOf(cursorQuery.getCount())));
                            ArrayList arrayList = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    try {
                                        arrayList.add(c0255i7.E(cursorQuery));
                                    } catch (IllegalArgumentException e) {
                                        Ze.d("ConfigDao", "get item from cursor error, abandon this item", e);
                                    }
                                } catch (Exception e2) {
                                    Ze.d("ConfigDao", "get item from cursor error, abandon this item", e2);
                                }
                            }
                            Ze.a("ConfigDao", Intrinsics.stringPlus("query finished, list size： ", Integer.valueOf(arrayList.size())));
                            cursorQuery.close();
                            AbstractC0324kl.n(contentProviderClient, null);
                            return arrayList;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0423o8.g(cursorQuery, th);
                                throw th2;
                            }
                        }
                    }
                    AbstractC0324kl.n(contentProviderClient, null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC0324kl.n(contentProviderClient, th3);
                        throw th4;
                    }
                }
                Ze.c("ConfigDao", Intrinsics.stringPlus("query error,SecurityException info ", e.getMessage()));
                return new ArrayList();
            }
            Ze.c("ConfigDao", "query, client or cursor is null");
            return new ArrayList();
        } catch (SecurityException e3) {
            Ze.c("ConfigDao", Intrinsics.stringPlus("query error,SecurityException info ", e3.getMessage()));
            return new ArrayList();
        } catch (Throwable th5) {
            Ze.c("ConfigDao", Intrinsics.stringPlus("query error,info ", th5.getMessage()));
            return new ArrayList();
        }
    }
}
