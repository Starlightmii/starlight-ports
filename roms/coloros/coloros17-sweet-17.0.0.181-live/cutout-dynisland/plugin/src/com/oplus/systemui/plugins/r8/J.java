package com.oplus.systemui.plugins.r8;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class J {
    public final AccessibilityNodeInfo.CollectionItemInfo a;

    public J(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.a = collectionItemInfo;
    }

    public static J a(int i, int i2, int i3, int i4) {
        return new J(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, false));
    }
}
