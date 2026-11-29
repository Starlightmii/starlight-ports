package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.R$id;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static n1 b(View view, n1 n1Var, Rect rect) {
        WindowInsets windowInsetsE = n1Var.e();
        if (windowInsetsE != null) {
            return n1.f(view.computeSystemWindowInsets(windowInsetsE, rect), view);
        }
        rect.setEmpty();
        return n1Var;
    }

    public static boolean c(View view, float f3, float f10, boolean z10) {
        return view.dispatchNestedFling(f3, f10, z10);
    }

    public static boolean d(View view, float f3, float f10) {
        return view.dispatchNestedPreFling(f3, f10);
    }

    public static boolean e(View view, int i9, int i10, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i9, i10, iArr, iArr2);
    }

    public static boolean f(View view, int i9, int i10, int i11, int i12, int[] iArr) {
        return view.dispatchNestedScroll(i9, i10, i11, i12, iArr);
    }

    public static ColorStateList g(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode h(View view) {
        return view.getBackgroundTintMode();
    }

    public static float i(View view) {
        return view.getElevation();
    }

    public static n1 j(View view) {
        if (!c1.d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = c1.f1383a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) c1.f1384b.get(obj);
            Rect rect2 = (Rect) c1.c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            e1 e1Var = new e1();
            e1Var.c(u.c.a(rect.left, rect.top, rect.right, rect.bottom));
            e1Var.d(u.c.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
            n1 n1VarB = e1Var.b();
            n1VarB.f1401a.n(n1VarB);
            n1VarB.f1401a.d(view.getRootView());
            return n1VarB;
        } catch (IllegalAccessException e3) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e3.getMessage(), e3);
            return null;
        }
    }

    public static String k(View view) {
        return view.getTransitionName();
    }

    public static float l(View view) {
        return view.getTranslationZ();
    }

    public static float m(View view) {
        return view.getZ();
    }

    public static boolean n(View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean o(View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean p(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void s(View view, float f3) {
        view.setElevation(f3);
    }

    public static void t(View view, boolean z10) {
        view.setNestedScrollingEnabled(z10);
    }

    public static void u(View view, w wVar) {
        if (wVar == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new j0(view, wVar));
        }
    }

    public static void v(View view, String str) {
        view.setTransitionName(str);
    }

    public static void w(View view, float f3) {
        view.setTranslationZ(f3);
    }

    public static void x(View view, float f3) {
        view.setZ(f3);
    }

    public static boolean y(View view, int i9) {
        return view.startNestedScroll(i9);
    }

    public static void z(View view) {
        view.stopNestedScroll();
    }
}
