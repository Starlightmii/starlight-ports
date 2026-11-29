package com.oplus.systemui.plugins.r8;

import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Iq {
    public static void a(Window.Callback callback, boolean z) {
        callback.onPointerCaptureChanged(z);
    }
}
