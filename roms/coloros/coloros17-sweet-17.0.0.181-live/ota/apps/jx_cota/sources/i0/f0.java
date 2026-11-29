package i0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.R$id;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static i1 b(View view, i1 i1Var, Rect rect) {
        WindowInsets windowInsetsE = i1Var.e();
        if (windowInsetsE != null) {
            return i1.f(view.computeSystemWindowInsets(windowInsetsE, rect), view);
        }
        rect.setEmpty();
        return i1Var;
    }

    public static boolean c(View view, float f2, float f10, boolean z10) {
        return view.dispatchNestedFling(f2, f10, z10);
    }

    public static boolean d(View view, float f2, float f10) {
        return view.dispatchNestedPreFling(f2, f10);
    }

    public static boolean e(View view, int i7, int i10, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i7, i10, iArr, iArr2);
    }

    public static boolean f(View view, int i7, int i10, int i11, int i12, int[] iArr) {
        return view.dispatchNestedScroll(i7, i10, i11, i12, iArr);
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

    public static i1 j(View view) {
        if (!x0.d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = x0.f6342a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) x0.f6343b.get(obj);
            Rect rect2 = (Rect) x0.f6344c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            z0 z0Var = new z0();
            z0Var.d(a0.f.a(rect.left, rect.top, rect.right, rect.bottom));
            z0Var.c(a0.f.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
            i1 i1VarB = z0Var.b();
            i1VarB.f6318a.o(i1VarB);
            i1VarB.f6318a.d(view.getRootView());
            return i1VarB;
        } catch (IllegalAccessException e10) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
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

    public static void s(View view, float f2) {
        view.setElevation(f2);
    }

    public static void t(View view, boolean z10) {
        view.setNestedScrollingEnabled(z10);
    }

    public static void u(View view, u uVar) {
        if (uVar == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new e0(view, uVar));
        }
    }

    public static void v(View view, String str) {
        view.setTransitionName(str);
    }

    public static void w(View view, float f2) {
        view.setTranslationZ(f2);
    }

    public static void x(View view, float f2) {
        view.setZ(f2);
    }

    public static boolean y(View view, int i7) {
        return view.startNestedScroll(i7);
    }

    public static void z(View view) {
        view.stopNestedScroll();
    }
}
