package com.oplus.systemui.plugins.r8;

import android.transition.Transition;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0431og {
    public static void a(PopupWindow popupWindow, Transition transition) {
        popupWindow.setEnterTransition(transition);
    }

    public static void b(PopupWindow popupWindow, Transition transition) {
        popupWindow.setExitTransition(transition);
    }
}
