package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.callback.StartActivityCallback;
import com.oplus.seedling.sdk.seedling.ISeedling;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.ILaunchInterceptorV2;
import pantanal.app.bean.CardCategory;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0102cl implements StartActivityCallback {
    public final ILaunchInterceptorV2 a;
    public final boolean b;

    public C0102cl(ILaunchInterceptorV2 iLaunchInterceptorV2, boolean z) {
        this.a = iLaunchInterceptorV2;
        this.b = z;
    }

    @Override // com.oplus.seedling.sdk.callback.StartActivityCallback
    public final boolean onStartActivity(ISeedling seedling, List intentList) {
        Intrinsics.checkNotNullParameter(seedling, "seedling");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingStartActivityInterceptorWrapper", "onStartActivity,seedling= " + seedling + ",intentList = " + intentList, false, null, false, 0, false, null, 252, null);
        boolean zOnStartActivity = false;
        ILaunchInterceptorV2 iLaunchInterceptorV2 = this.a;
        if (iLaunchInterceptorV2 == null) {
            ILog.DefaultImpls.i$default(oh, "SeedlingStartActivityInterceptorWrapper", "onStartActivity return false,launchInterceptor is null.", false, null, false, 0, false, null, 252, null);
            return false;
        }
        if (this.b) {
            if (iLaunchInterceptorV2 != null) {
                zOnStartActivity = iLaunchInterceptorV2.onStartActivityV2(seedling.getView(), CardCategory.SEEDLING, null, intentList, seedling, null);
            }
        } else if (iLaunchInterceptorV2 != null) {
            zOnStartActivity = iLaunchInterceptorV2.onStartActivity(seedling.getView(), CardCategory.SEEDLING, null, intentList, seedling);
        }
        ILog.DefaultImpls.i$default(oh, "SeedlingStartActivityInterceptorWrapper", AbstractC0517rj.j("onStartActivity,intercept result = ", zOnStartActivity), false, null, false, 0, false, null, 252, null);
        return zOnStartActivity;
    }

    @Override // com.oplus.seedling.sdk.callback.StartActivityCallback
    public final boolean onStartActivityV2(ISeedling iSeedling, List list, View view) {
        return StartActivityCallback.DefaultImpls.onStartActivityV2(this, iSeedling, list, view);
    }
}
