package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.callback.StartActivityCallback;
import com.oplus.seedling.sdk.seedling.ISeedling;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.CardLaunchInterceptor;
import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes.dex */
public final class L5 implements StartActivityCallback {
    public CardLaunchInterceptor a;
    public pantanal.app.seedling.b b;
    public String c;

    @Override // com.oplus.seedling.sdk.callback.StartActivityCallback
    public final boolean onStartActivity(ISeedling seedling, List intentList) {
        Intrinsics.checkNotNullParameter(seedling, "seedling");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        return false;
    }

    @Override // com.oplus.seedling.sdk.callback.StartActivityCallback
    public final boolean onStartActivityV2(ISeedling seedling, List intentList, View view) {
        Intrinsics.checkNotNullParameter(seedling, "seedling");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "CardLaunchInterceptorWrapper", "onStartActivityV2,view= " + view + ",intentList = " + intentList + ", card=" + this.b + ", cardName=" + this.c, false, null, false, 0, false, null, 252, null);
        boolean zOnStartActivity = this.a.onStartActivity(view, CardCategory.SEEDLING, this.c, intentList, this.b);
        ILog.DefaultImpls.i$default(oh, "CardLaunchInterceptorWrapper", AbstractC0517rj.j("onStartActivityV2,intercept result = ", zOnStartActivity), false, null, false, 0, false, null, 252, null);
        return zOnStartActivity;
    }
}
