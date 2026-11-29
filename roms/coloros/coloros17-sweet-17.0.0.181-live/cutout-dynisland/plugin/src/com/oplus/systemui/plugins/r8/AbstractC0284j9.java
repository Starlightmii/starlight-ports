package com.oplus.systemui.plugins.r8;

import android.widget.AbsListView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0284j9 {
    public static boolean a(AbsListView absListView) {
        return absListView.isSelectedChildViewEnabled();
    }

    public static void b(AbsListView absListView, boolean z) {
        absListView.setSelectedChildViewEnabled(z);
    }
}
