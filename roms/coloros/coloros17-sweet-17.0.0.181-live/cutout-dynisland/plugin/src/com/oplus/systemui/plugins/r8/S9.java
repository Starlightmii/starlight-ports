package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.callback.StartActivityCallback;
import com.oplus.seedling.sdk.seedling.ISeedling;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.ILaunchInterceptor;
import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes.dex */
public final class S9 implements StartActivityCallback {
    public ILaunchInterceptor a;
    public boolean b;

    @Override // com.oplus.seedling.sdk.callback.StartActivityCallback
    public final boolean onStartActivity(ISeedling seedling, List intentList) {
        Intrinsics.checkNotNullParameter(seedling, "seedling");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "EntranceActivityStarter", "onStartActivity: begin,intent List = " + intentList + ",seedling = " + seedling + " ,enableV2Callback=" + this.b, false, null, false, 0, false, null, 252, null);
        ILaunchInterceptor iLaunchInterceptor = this.a;
        if (iLaunchInterceptor == null) {
            ILog.DefaultImpls.i$default(oh, "EntranceActivityStarter", "onStartActivity: begin, launchInterceptor is null.", false, null, false, 0, false, null, 252, null);
            return false;
        }
        Unit unit = null;
        if (this.b) {
            if (iLaunchInterceptor != null) {
                iLaunchInterceptor.onStartActivityV2(seedling.getView(), CardCategory.SEEDLING, null, intentList, seedling, null);
                unit = Unit.a;
            }
            ILog.DefaultImpls.i$default(oh, "EntranceActivityStarter", "onStartActivityV2: result = " + unit, false, null, false, 0, false, null, 252, null);
            return true;
        }
        if (iLaunchInterceptor != null) {
            iLaunchInterceptor.onStartActivity(seedling.getView(), CardCategory.SEEDLING, null, intentList);
            unit = Unit.a;
        }
        ILog.DefaultImpls.i$default(oh, "EntranceActivityStarter", "onStartActivity: result = " + unit, false, null, false, 0, false, null, 252, null);
        return true;
    }

    @Override // com.oplus.seedling.sdk.callback.StartActivityCallback
    public final boolean onStartActivityV2(ISeedling iSeedling, List list, View view) {
        return StartActivityCallback.DefaultImpls.onStartActivityV2(this, iSeedling, list, view);
    }
}
