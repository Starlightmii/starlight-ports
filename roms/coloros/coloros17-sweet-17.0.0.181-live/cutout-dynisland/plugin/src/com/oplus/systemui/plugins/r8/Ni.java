package com.oplus.systemui.plugins.r8;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ni {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC0532s6(1, runnable));
    }
}
