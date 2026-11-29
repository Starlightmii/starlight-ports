package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.PantaCardEngineType;

/* JADX INFO: loaded from: classes.dex */
public final class Rh implements InitCallback {
    public final /* synthetic */ pantanal.client.a a;
    public final /* synthetic */ com.oplus.systemui.livealert.seedling.origin.y b;

    public Rh(pantanal.client.a aVar, com.oplus.systemui.livealert.seedling.origin.y yVar) {
        this.a = aVar;
        this.b = yVar;
    }

    @Override // com.oplus.seedling.sdk.callback.InitCallback
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.a.h = false;
        ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", "SeedlingSdk init failed,errorCode = " + i + ",msg = " + errorMsg, false, null, false, 0, false, null, 252, null);
        com.oplus.systemui.livealert.seedling.origin.y yVar = this.b;
        PantaCardEngineType engineType = PantaCardEngineType.SEEDLING;
        yVar.getClass();
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        int i2 = yVar.e.b;
        boolean z = yVar.b;
        int userId = yVar.a.getUserId();
        StringBuilder sbN = com.heytap.log.a.n("init onFailed.. errorCode: ", i, i2, ", retryTimes: ", " isDestroy: ");
        sbN.append(z);
        sbN.append("userId: ");
        sbN.append(userId);
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", sbN.toString());
        if (yVar.b) {
            return;
        }
        yVar.c = 2;
        Iterator it = yVar.e.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0021g) it.next()).a();
        }
        if (SeedlingSdk.isSupportTryAgain(i)) {
            com.oplus.systemui.livealert.seedling.origin.C c = yVar.e;
            int i3 = c.b + 1;
            c.b = i3;
            c.e.postDelayed(c.f, ((long) i3) * AlwaysPuller.INTERVAL_REBIND);
        }
        com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
        if (lVar != null) {
            com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
            Context context = lVar.b;
            String strValueOf = String.valueOf(i);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("seeding_error", "eventId");
            kVarR.b(new com.oplus.systemui.plugins.common.track.b(1, context, strValueOf, null, errorMsg));
        }
    }

    @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
    public final void onPluginCheckUpdateResult(int i, int i2) {
        ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", AbstractC0517rj.g(i, i2, "onPluginCheckUpdateResult, onNewPluginFound,new plugin, status = ", ", pluginType= "), false, null, false, 0, false, null, 252, null);
        this.b.getClass();
    }

    @Override // com.oplus.seedling.sdk.callback.InitCallback
    public final void onSuccess() {
        this.a.h = true;
        ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "SeedlingSdk init success,begin init group card!", false, null, false, 0, false, null, 252, null);
        this.a.a(false);
        this.b.a(PantaCardEngineType.SEEDLING);
        Context context = this.a.b;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initContext");
            context = null;
        }
        pantanal.client.a.h(context, this.a.d);
    }

    @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
    public final void onPluginCheckUpdateResult(int i, int i2, int i3, long j) {
        Oh oh = Oh.b;
        StringBuilder sbN = com.heytap.log.a.n("onPluginCheckUpdateResult，onNewSeedlingPluginFound,new seedling plugin,newVersion = ", i2, i, ",status = ", ",oldVersion = ");
        sbN.append(i3);
        sbN.append(",size = ");
        sbN.append(j);
        ILog.DefaultImpls.i$default(oh, "PantanalClient", sbN.toString(), false, null, false, 0, false, null, 252, null);
        com.oplus.systemui.plugins.common.util.o.B("Base", "SeedlingSdkController", "new seedling plugin found. userId: " + this.b.a.getUserId(), 8);
    }
}
