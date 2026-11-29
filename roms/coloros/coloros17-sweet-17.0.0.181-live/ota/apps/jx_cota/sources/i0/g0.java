package i0;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static i1 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        i1 i1VarF = i1.f(rootWindowInsets, null);
        g1 g1Var = i1VarF.f6318a;
        g1Var.o(i1VarF);
        g1Var.d(view.getRootView());
        return i1VarF;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i7) {
        view.setScrollIndicators(i7);
    }

    public static void d(View view, int i7, int i10) {
        view.setScrollIndicators(i7, i10);
    }
}
