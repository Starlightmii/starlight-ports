package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import android.view.View;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.wrapper.os.Trace;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.Card;
import pantanal.app.OnLoadCallback;

/* JADX INFO: loaded from: classes.dex */
public final class u implements OnLoadCallback {
    public final /* synthetic */ v a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ com.oplus.systemui.livealert.seedling.source.g c;
    public final /* synthetic */ Card d;

    public u(v vVar, Function1 function1, com.oplus.systemui.livealert.seedling.source.g gVar, Card card) {
        this.a = vVar;
        this.b = function1;
        this.c = gVar;
        this.d = card;
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onCardViewCreated(Object obj, View view, Map map) {
        OnLoadCallback.DefaultImpls.onCardViewCreated(this, obj, view, map);
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onError(final int i, final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Function1 function1 = this.b;
        final com.oplus.systemui.livealert.seedling.source.g gVar = this.c;
        final Card card = this.d;
        final v vVar = this.a;
        com.oplus.systemui.plugins.common.util.n.a(new Runnable() { // from class: com.oplus.systemui.livealert.seedling.origin.t
            @Override // java.lang.Runnable
            public final void run() {
                v info = vVar;
                String str = info.C;
                int i2 = info.H;
                int i3 = info.J;
                StringBuilder sbO = com.heytap.log.a.o("onLoadFailed, key:", str, ", entry:");
                sbO.append(info.d);
                sbO.append(", msg: ");
                String errorMsg = message;
                sbO.append(errorMsg);
                sbO.append(", errorCode: ");
                int i4 = i;
                com.heytap.log.a.x(sbO, i4, ", state: ", i2, ", retryTimes: ");
                sbO.append(i3);
                com.oplus.systemui.plugins.common.util.o.j("Origin", "SeedlingDataModel", sbO.toString(), 8);
                boolean zIsSupportTryAgain = SeedlingSdk.isSupportTryAgain(i4);
                int i5 = info.J;
                if (i5 < 1 && zIsSupportTryAgain) {
                    info.J = i5 + 1;
                    function1.invoke(new com.oplus.systemui.livealert.classic.origin.d(info, card, this, 4));
                    return;
                }
                info.w();
                AbstractC0018d abstractC0018d = info.c;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
                String strValueOf = String.valueOf(i4);
                String serviceId = info.e.getServiceId();
                Context context = abstractC0018d.a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter("seeding_error", "eventId");
                kVarR.b(new com.oplus.systemui.plugins.common.track.b(2, context, strValueOf, serviceId, errorMsg));
                gVar.invoke(Boolean.FALSE);
            }
        });
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onFirstFrame(View view) {
        OnLoadCallback.DefaultImpls.onFirstFrame(this, view);
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onPreview(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        com.oplus.systemui.plugins.common.util.o.d("Origin", "SeedlingDataModel", "onPreview, view:" + view, null, 8);
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onSuccess(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        long j = Trace.TRACE_TAG_VIEW;
        v vVar = this.a;
        Trace.traceBegin(j, "appCard.load#onSuccess#" + vVar.a);
        if (!vVar.a() && vVar.t == null && vVar.a == 16) {
            Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
            com.heytap.log.strategy.f.x().a().post(new com.oplus.systemui.livealert.classic.source.d(6, vVar, this));
        } else {
            com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.origin.d(vVar, vVar.t, this.c, 3));
        }
        Trace.traceEnd(j);
    }
}
