package com.oplus.systemui.plugins.r8;

import android.graphics.Rect;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Fe {
    public static void a(PopupWindow popupWindow, Rect rect) {
        popupWindow.setEpicenterBounds(rect);
    }

    public static void b(PopupWindow popupWindow, boolean z) {
        popupWindow.setIsClippedToScreen(z);
    }
}
