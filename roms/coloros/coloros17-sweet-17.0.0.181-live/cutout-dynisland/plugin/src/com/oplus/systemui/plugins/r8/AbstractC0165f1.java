package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0165f1 {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1) {
        Objects.requireNonNull(layoutInflaterFactory2C0332l1);
        C0137e1 c0137e1 = new C0137e1(0, layoutInflaterFactory2C0332l1);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, c0137e1);
        return c0137e1;
    }

    public static void c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
