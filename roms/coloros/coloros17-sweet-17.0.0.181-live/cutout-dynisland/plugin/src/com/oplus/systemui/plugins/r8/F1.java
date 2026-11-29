package com.oplus.systemui.plugins.r8;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F1 {
    public static int a(View view) {
        return view.getTextAlignment();
    }

    public static int b(View view) {
        return view.getTextDirection();
    }

    public static void c(View view, int i) {
        view.setTextAlignment(i);
    }

    public static void d(View view, int i) {
        view.setTextDirection(i);
    }
}
