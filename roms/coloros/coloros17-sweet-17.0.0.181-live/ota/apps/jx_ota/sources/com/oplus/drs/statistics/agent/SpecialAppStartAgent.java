package com.oplus.drs.statistics.agent;

import a8.e;
import android.content.Context;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.record.SimplerRouter;

/* JADX INFO: loaded from: classes.dex */
public class SpecialAppStartAgent {
    public static void onSpecialAppStart(Context context, String str, int i9) {
        AppStartBean appStartBean = new AppStartBean(context, e.A());
        appStartBean.setAppId(String.valueOf(i9));
        SimplerRouter.getInstance().addTrackEvent(context, str, appStartBean);
    }
}
