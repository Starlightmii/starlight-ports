package com.oplus.systemui.livealert.seedling.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: classes.dex */
public final class a extends HandlerThread {
    public static final Object c = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(3));
    public Looper b;

    public final Handler a() {
        Looper looper = this.b;
        if (looper != null) {
            return new Handler(looper);
        }
        o.B("Origin", "BackgroundThread", "getHandler looper is null, start thread", 8);
        start();
        this.b = getLooper();
        return new Handler(getLooper());
    }
}
