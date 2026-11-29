package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.systemui.plugins.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Up {
    public static void a(View view, Xp xp) {
        Xl xl = (Xl) view.getTag(R.id.tag_unhandled_key_listeners);
        if (xl == null) {
            xl = new Xl(0);
            view.setTag(R.id.tag_unhandled_key_listeners, xl);
        }
        Objects.requireNonNull(xp);
        View.OnUnhandledKeyEventListener tp = new Tp();
        xl.put(xp, tp);
        view.addOnUnhandledKeyEventListener(tp);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, Xp xp) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        Xl xl = (Xl) view.getTag(R.id.tag_unhandled_key_listeners);
        if (xl == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) xl.get(xp)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, O2 o2) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
