package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.UserActionBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class UserActionAgent {
    public static void recordUserAction(Context context, String str, int i9, int i10) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new UserActionBean(context, i9, new SimpleDateFormat("yyyyMMddHH").format(new Date()), i10));
    }
}
