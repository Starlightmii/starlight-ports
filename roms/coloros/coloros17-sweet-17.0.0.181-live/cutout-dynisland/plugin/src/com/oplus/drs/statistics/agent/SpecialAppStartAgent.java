package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;

/* JADX INFO: loaded from: classes2.dex */
public class SpecialAppStartAgent {
    public static void onSpecialAppStart(Context context, String str, int i) throws Throwable {
        AppStartBean appStartBean = new AppStartBean(context, AbstractC0594uc.j());
        appStartBean.setAppId(String.valueOf(i));
        SimplerRouter.getInstance().addTrackEvent(context, str, appStartBean);
    }
}
