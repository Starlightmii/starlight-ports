package com.pantanal.server.content.exception;

import android.net.Uri;
import com.oplus.systemui.plugins.r8.C0024a;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Ze;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1", f = "AbnormalCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1(Uri uri, Continuation continuation) {
        super(2, continuation);
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1(this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super List<? extends String>> continuation) {
        return ((AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String serviceId;
        List listD;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        b.c.getClass();
        C0024a c0024a = (C0024a) b.e.getValue();
        Uri uri = this.$uri;
        c0024a.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (uri != null) {
            String queryParameter = uri.getQueryParameter("code");
            String packageName = uri.getQueryParameter("pkg");
            String queryParameter2 = uri.getQueryParameter("ids");
            Ze.f("AbnormalDao", "uri getQueryParameter code = " + ((Object) queryParameter) + ", packageName = " + ((Object) packageName) + ", serviceIds = " + ((Object) queryParameter2));
            if (queryParameter2 != null && (listD = StringsKt.D(queryParameter2, new String[]{","}, 0, 6)) != null) {
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add((String) it.next());
                }
            }
            if (packageName != null) {
                com.pantanal.server.content.upkmanage.protocol.a aVarA = com.pantanal.server.content.upkmanage.protocol.a.d.a();
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                UpkEntity upkEntityC = aVarA.a().c(packageName);
                if (upkEntityC != null && (serviceId = upkEntityC.getServiceId()) != null) {
                    linkedHashSet.add(serviceId);
                }
            }
        }
        List listR0 = L6.r0(linkedHashSet);
        Ze.a("AbnormalDao", Intrinsics.stringPlus("getKilledAppServiceIdsFromUms result = ", listR0));
        return listR0;
    }
}
