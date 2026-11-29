package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;

/* JADX INFO: loaded from: classes2.dex */
public class AppStartAgent {
    public static void recordAppStart(Context context, String str) {
        AbstractC0594uc.m("AppStartAgent", "AppStart invoked");
        SimplerRouter.getInstance().addTrackEvent(context, str, new AppStartBean(context, AbstractC0594uc.j()));
    }
}
