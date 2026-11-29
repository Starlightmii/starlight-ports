package com.oplus.systemui.plugins.common.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static final void b(String str, long j, String str2, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        o.d("Capsule", "ThreadUtil", str2 + "-runOnUiThreadDelay token:" + str, null, 8);
        a.postDelayed(runnable, str, j);
    }
}
