package androidx.core.view;

import android.view.View;
import androidx.core.R$id;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static void a(View view, s0 s0Var) {
        int i9 = R$id.tag_unhandled_key_listeners;
        k.j jVar = (k.j) view.getTag(i9);
        if (jVar == null) {
            jVar = new k.j();
            view.setTag(i9, jVar);
        }
        Objects.requireNonNull(s0Var);
        View.OnUnhandledKeyEventListener o0Var = new o0();
        jVar.put(s0Var, o0Var);
        view.addOnUnhandledKeyEventListener(o0Var);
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

    public static void e(View view, s0 s0Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        k.j jVar = (k.j) view.getTag(R$id.tag_unhandled_key_listeners);
        if (jVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) jVar.getOrDefault(s0Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i9) {
        return (T) view.requireViewById(i9);
    }

    public static void g(View view, boolean z10) {
        view.setAccessibilityHeading(z10);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, boolean z10) {
        view.setScreenReaderFocusable(z10);
    }
}
