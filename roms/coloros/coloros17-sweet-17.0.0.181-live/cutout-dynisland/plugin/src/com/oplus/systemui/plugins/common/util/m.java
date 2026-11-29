package com.oplus.systemui.plugins.common.util;

import android.content.Context;
import android.os.PowerManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final com.heytap.log.core.bean.c e = new com.heytap.log.core.bean.c(18);
    public static m f = null;
    public static boolean g = true;
    public final Context a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final com.oplus.systemui.livealert.seedling.origin.q c = new com.oplus.systemui.livealert.seedling.origin.q(1, this);
    public final PowerManager d;

    public m(Context context) {
        this.a = context;
        this.d = (PowerManager) context.getSystemService(PowerManager.class);
    }

    public final void a(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList.contains(listener)) {
            return;
        }
        copyOnWriteArrayList.add(listener);
    }
}
