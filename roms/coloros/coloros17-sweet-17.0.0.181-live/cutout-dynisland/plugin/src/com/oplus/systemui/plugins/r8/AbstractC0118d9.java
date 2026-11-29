package com.oplus.systemui.plugins.r8;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0118d9 {
    public static int a(Drawable drawable) {
        return drawable.getLayoutDirection();
    }

    public static boolean b(Drawable drawable, int i) {
        return drawable.setLayoutDirection(i);
    }
}
