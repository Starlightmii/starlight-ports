package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.ExceptionBean;
import com.oplus.drs.statistics.record.SimplerRouter;

/* JADX INFO: loaded from: classes2.dex */
public class ExceptionAgent {
    public static void recordException(Context context, String str, ExceptionBean exceptionBean) {
        SimplerRouter.getInstance().addTrackEvent(context, str, exceptionBean);
    }
}
