package com.oplus.systemui.livealert.notification.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: classes.dex */
public final class a extends HandlerThread {
    public static final Object c = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(2));
    public Looper b;

    public final Handler a() {
        Looper looper = this.b;
        if (looper != null) {
            return new Handler(looper);
        }
        start();
        this.b = getLooper();
        return new Handler(getLooper());
    }
}
