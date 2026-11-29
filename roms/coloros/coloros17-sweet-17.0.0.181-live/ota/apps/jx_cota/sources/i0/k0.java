package i0;

import android.view.View;
import androidx.core.R$id;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static void a(View view, n0 n0Var) {
        int i7 = R$id.tag_unhandled_key_listeners;
        l.l lVar = (l.l) view.getTag(i7);
        if (lVar == null) {
            lVar = new l.l();
            view.setTag(i7, lVar);
        }
        Objects.requireNonNull(n0Var);
        View.OnUnhandledKeyEventListener j0Var = new j0();
        lVar.put(n0Var, j0Var);
        view.addOnUnhandledKeyEventListener(j0Var);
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

    public static void e(View view, n0 n0Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        l.l lVar = (l.l) view.getTag(R$id.tag_unhandled_key_listeners);
        if (lVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) lVar.getOrDefault(n0Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i7) {
        return (T) view.requireViewById(i7);
    }

    public static void g(View view, boolean z10) {
        view.setAccessibilityHeading(z10);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, l0.a aVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z10) {
        view.setScreenReaderFocusable(z10);
    }
}
