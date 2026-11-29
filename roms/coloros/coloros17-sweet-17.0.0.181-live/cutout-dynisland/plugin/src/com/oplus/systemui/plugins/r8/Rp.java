package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Rp {
    public static Wq a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        Wq wqB = Wq.b(rootWindowInsets, null);
        Vq vq = wqB.a;
        vq.l(wqB);
        vq.d(view.getRootView());
        return wqB;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
