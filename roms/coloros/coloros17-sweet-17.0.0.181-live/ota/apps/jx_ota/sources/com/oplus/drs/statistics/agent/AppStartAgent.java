package com.oplus.drs.statistics.agent;

import a.a;
import a8.e;
import android.content.Context;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.record.SimplerRouter;

/* JADX INFO: loaded from: classes.dex */
public class AppStartAgent {
    public static void recordAppStart(Context context, String str) {
        a.C("AppStartAgent", "AppStart invoked");
        SimplerRouter.getInstance().addTrackEvent(context, str, new AppStartBean(context, e.A()));
    }
}
