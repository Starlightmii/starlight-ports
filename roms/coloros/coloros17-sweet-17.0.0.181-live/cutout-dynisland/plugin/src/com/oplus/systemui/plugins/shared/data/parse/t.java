package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t extends s {
    public final Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, Context hostContext) {
        super(context, hostContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.c = context;
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c c(StatusBarNotification data, LinkedHashMap dataRepo) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Notification notification = data.getNotification();
        boolean z = (notification == null || (bundle = notification.extras) == null || !bundle.getBoolean("android.colorized")) ? false : true;
        Notification notification2 = data.getNotification();
        return new com.oplus.systemui.plugins.shared.data.media.parse.c(z, notification2 != null ? notification2.color : 0, this, data, dataRepo);
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c e(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c f(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(UTraceSQLiteHelperKt.COL_INFO, s.k(this, data, dataRepo, true, null, null, null, null, null, null, null, 2040));
        com.oplus.systemui.plugins.shared.data.model.e eVarJ = j(data, dataRepo);
        if (eVarJ != null) {
        }
        return new com.oplus.systemui.plugins.shared.data.media.parse.e(dataRepo, linkedHashMap, 5);
    }
}
