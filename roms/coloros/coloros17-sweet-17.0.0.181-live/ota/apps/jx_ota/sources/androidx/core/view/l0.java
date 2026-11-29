package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static n1 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        n1 n1VarF = n1.f(rootWindowInsets, null);
        l1 l1Var = n1VarF.f1401a;
        l1Var.n(n1VarF);
        l1Var.d(view.getRootView());
        return n1VarF;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i9) {
        view.setScrollIndicators(i9);
    }

    public static void d(View view, int i9, int i10) {
        view.setScrollIndicators(i9, i10);
    }
}
