package com.oplus.systemui.plugins.r8;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E1 {
    public static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }
}
