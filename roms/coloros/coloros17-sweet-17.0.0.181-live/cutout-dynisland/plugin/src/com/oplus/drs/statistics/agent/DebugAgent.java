package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.DebugBean;
import com.oplus.drs.statistics.record.SimplerRouter;

/* JADX INFO: loaded from: classes2.dex */
public class DebugAgent {
    public static void setDebug(Context context, String str, boolean z) throws Throwable {
        SimplerRouter.getInstance().addTrackEvent(context, str, new DebugBean(context, z));
    }
}
