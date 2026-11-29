package com.oplus.systemui.plugins.r8;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class Zp {
    public static float a(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float b(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }
}
