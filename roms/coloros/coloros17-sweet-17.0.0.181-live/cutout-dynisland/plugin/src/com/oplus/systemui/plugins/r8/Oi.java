package com.oplus.systemui.plugins.r8;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Oi {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
