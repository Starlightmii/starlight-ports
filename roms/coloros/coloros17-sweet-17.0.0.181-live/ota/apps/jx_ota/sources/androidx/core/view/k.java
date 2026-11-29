package androidx.core.view;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getLayoutDirection();
    }

    public static int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    public static int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    public static boolean d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.isMarginRelative();
    }

    public static void e(ViewGroup.MarginLayoutParams marginLayoutParams, int i9) {
        marginLayoutParams.resolveLayoutDirection(i9);
    }

    public static void f(ViewGroup.MarginLayoutParams marginLayoutParams, int i9) {
        marginLayoutParams.setLayoutDirection(i9);
    }

    public static void g(ViewGroup.MarginLayoutParams marginLayoutParams, int i9) {
        marginLayoutParams.setMarginEnd(i9);
    }

    public static void h(ViewGroup.MarginLayoutParams marginLayoutParams, int i9) {
        marginLayoutParams.setMarginStart(i9);
    }
}
