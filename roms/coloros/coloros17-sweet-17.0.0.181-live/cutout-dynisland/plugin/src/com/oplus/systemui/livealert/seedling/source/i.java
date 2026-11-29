package com.oplus.systemui.livealert.seedling.source;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.pid.PidObserver;
import com.oplus.systemui.livealert.seedling.origin.C;
import com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0021g {
    public final /* synthetic */ SeedlingSourceProvider a;

    public i(SeedlingSourceProvider seedlingSourceProvider) {
        this.a = seedlingSourceProvider;
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g
    public final void a() {
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g
    public final void onDestroy() {
        Unit unit;
        Object obj = C.k;
        pantanal.client.a aVarA = ((C) com.heytap.log.core.bean.b.o()).a();
        aVarA.getClass();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "PantanalClient", "clearPidObserver begin.", false, null, false, 0, false, null, 252, null);
        ISeedlingManager iSeedlingManagerE = aVarA.e();
        if (iSeedlingManagerE != null) {
            iSeedlingManagerE.clearPidObserver();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ILog.DefaultImpls.i$default(oh, "PantanalClient", "clearPidObserver failed, cause seedlingmanger is null.", false, null, false, 0, false, null, 252, null);
        }
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g
    public final void onSuccess() {
        Unit unit;
        int i;
        Object obj;
        String str;
        String str2;
        Object obj2 = C.k;
        pantanal.client.a aVarA = ((C) com.heytap.log.core.bean.b.o()).a();
        PidObserver pidObserver = this.a.pidObserver;
        aVarA.getClass();
        Intrinsics.checkNotNullParameter(pidObserver, "pidObserver");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "PantanalClient", "registerPidObserver begin", false, null, false, 0, false, null, 252, null);
        if (aVarA.g.get()) {
            ISeedlingManager iSeedlingManagerE = aVarA.e();
            if (iSeedlingManagerE != null) {
                iSeedlingManagerE.registerPidObserver(pidObserver);
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
            i = 252;
            obj = null;
            str = "PantanalClient";
            str2 = "registerPidObserver failed, cause seedlingmanger is null.";
        } else {
            i = 252;
            obj = null;
            str = "PantanalClient";
            str2 = "registerPidObserver failed,should init failed.";
        }
        ILog.DefaultImpls.i$default(oh, str, str2, false, null, false, 0, false, null, i, obj);
    }
}
