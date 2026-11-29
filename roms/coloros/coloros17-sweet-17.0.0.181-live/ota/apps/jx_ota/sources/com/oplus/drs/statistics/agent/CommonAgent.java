package com.oplus.drs.statistics.agent;

import a.a;
import android.content.Context;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.record.SimplerRouter;

/* JADX INFO: loaded from: classes.dex */
public class CommonAgent extends BaseAgent {
    public static void recordCommon(Context context, String str, CommonBean commonBean) {
        try {
            SimplerRouter.getInstance().addTrackEvent(context, str, commonBean);
        } catch (Throwable th) {
            a.r("CommonAgent", "recordCommon: addTrackEvent exception:" + th);
        }
    }
}
