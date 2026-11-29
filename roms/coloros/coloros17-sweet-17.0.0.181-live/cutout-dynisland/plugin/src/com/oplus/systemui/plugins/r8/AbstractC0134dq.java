package com.oplus.systemui.plugins.r8;

import android.view.ViewGroup;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0134dq {
    public static int a(ViewGroup viewGroup, int i) {
        return viewGroup.getChildDrawingOrder(i);
    }

    public static void b(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }
}
