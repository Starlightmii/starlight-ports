package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.oplus.systemui.plugins.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Pp implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ InterfaceC0460ph a;

    public Pp(View view, InterfaceC0460ph interfaceC0460ph) {
        this.a = interfaceC0460ph;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        boolean z;
        boolean z2;
        boolean z3;
        Wq wqB = Wq.b(windowInsets, view);
        C0054b1 c0054b1 = (C0054b1) this.a;
        c0054b1.getClass();
        Vq vq = wqB.a;
        int i = vq.g().b;
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = c0054b1.b;
        layoutInflaterFactory2C0332l1.getClass();
        int i2 = vq.g().b;
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C0332l1.o;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C0332l1.o.getLayoutParams();
            if (layoutInflaterFactory2C0332l1.o.isShown()) {
                if (layoutInflaterFactory2C0332l1.W == null) {
                    layoutInflaterFactory2C0332l1.W = new Rect();
                    layoutInflaterFactory2C0332l1.X = new Rect();
                }
                Rect rect = layoutInflaterFactory2C0332l1.W;
                Rect rect2 = layoutInflaterFactory2C0332l1.X;
                rect.set(vq.g().a, vq.g().b, vq.g().c, vq.g().d);
                ViewGroup viewGroup = layoutInflaterFactory2C0332l1.u;
                Method method = AbstractC0664wq.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i3 = rect.top;
                int i4 = rect.left;
                int i5 = rect.right;
                ViewGroup viewGroup2 = layoutInflaterFactory2C0332l1.u;
                WeakHashMap weakHashMap = Yp.a;
                Wq wqA = Rp.a(viewGroup2);
                int i6 = wqA == null ? 0 : wqA.a.g().a;
                int i7 = wqA == null ? 0 : wqA.a.g().c;
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z3 = true;
                }
                Context context = layoutInflaterFactory2C0332l1.f;
                if (i3 <= 0 || layoutInflaterFactory2C0332l1.w != null) {
                    View view2 = layoutInflaterFactory2C0332l1.w;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != i6 || marginLayoutParams2.rightMargin != i7) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = i6;
                            marginLayoutParams2.rightMargin = i7;
                            layoutInflaterFactory2C0332l1.w.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C0332l1.w = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i6;
                    layoutParams.rightMargin = i7;
                    layoutInflaterFactory2C0332l1.u.addView(layoutInflaterFactory2C0332l1.w, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C0332l1.w;
                boolean z4 = view4 != null;
                if (z4 && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C0332l1.w;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? T7.a(context, R.color.abc_decor_view_status_guard_light) : T7.a(context, R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C0332l1.B && z4) {
                    i2 = 0;
                }
                z = z4;
                z2 = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                layoutInflaterFactory2C0332l1.o.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C0332l1.w;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        if (i != i2) {
            int i10 = vq.g().a;
            int i11 = vq.g().c;
            int i12 = vq.g().d;
            Oq oq = new Oq(wqB);
            oq.d(Lc.a(i10, i2, i11, i12));
            wqB = oq.b();
        }
        WeakHashMap weakHashMap2 = Yp.a;
        WindowInsets windowInsetsA = wqB.a();
        if (windowInsetsA != null) {
            WindowInsets windowInsetsB = Op.b(view, windowInsetsA);
            if (!windowInsetsB.equals(windowInsetsA)) {
                wqB = Wq.b(windowInsetsB, view);
            }
        }
        return wqB.a();
    }
}
