package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;

/* JADX INFO: loaded from: classes.dex */
public class CommonAgent extends BaseAgent {
    public static void recordCommon(Context context, String str, CommonBean commonBean) {
        try {
            SimplerRouter.getInstance().addTrackEvent(context, str, commonBean);
        } catch (Throwable th) {
            AbstractC0594uc.h("CommonAgent", "recordCommon: addTrackEvent exception:" + th);
        }
    }
}
