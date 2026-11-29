package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.support.poplist.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {
    public static final boolean R;
    public static final Rect S;
    public static final Rect T;
    public int A;
    public int B;
    public int C;
    public int D;
    public ResponsiveUIModel E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public boolean M;
    public boolean N;
    public boolean O;
    public DisplayCutout P;
    public View Q;
    public final s0 c;
    public final aa.g d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w0 f3924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final x0 f3925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x0 f3926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final x0 f3927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y0 f3928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final x0 f3929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w0 f3930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final w0 f3931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final w0 f3932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final u0 f3933v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final v0 f3934w;
    public final t0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u0 f3935y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final u0 f3936z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3914a = new int[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f3915b = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f3916e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f3917f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f3918g = new Rect();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f3919h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3920i = new Rect();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f3921j = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f3922k = new int[2];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f3923l = new int[2];
    public boolean K = false;
    public final boolean L = true;

    static {
        R = e2.a.f8630b || Log.isLoggable("PopupMenuLocateHelper", 3);
        S = new Rect();
        T = new Rect();
    }

    /* JADX WARN: Type inference failed for: r5v14, types: [com.coui.appcompat.poplist.t0] */
    public a1(Context context) {
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.F = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_top_status_bar_margin);
        this.G = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_bottom_navigation_bar_margin);
        this.H = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_main_menu_shrink_width);
        this.I = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_horizontal_overlap_between_main_and_sub_menu);
        this.J = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_vertical_overlap_between_main_and_sub_menu);
        s0 s0Var = new s0();
        s0Var.f4112h = new Rect();
        s0Var.f4113i = new Rect();
        s0Var.f4114j = new Rect();
        s0Var.f4115k = new Rect();
        s0Var.f4116l = new Rect();
        s0Var.f4117m = new Rect();
        s0Var.f4118n = new Rect();
        s0Var.f4119o = new Rect();
        s0Var.f4120p = new Rect();
        new Rect();
        s0Var.f4122r = 0;
        s0Var.f4123s = 1;
        s0Var.f4124t = 0.0f;
        s0Var.f4125u = 0.0f;
        s0Var.f4126v = -1;
        this.c = s0Var;
        this.d = new aa.g(3);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_default_vertical_gap_to_anchor);
        T.set(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        this.f3924m = new w0(this, 0);
        this.f3925n = new x0(this, 0);
        this.f3926o = new x0(this, 1);
        this.f3927p = new x0(this, 2);
        this.f3928q = new y0(this);
        this.f3929r = new x0(this, 3);
        this.f3930s = new w0(this, 1);
        this.f3931t = new w0(this, 2);
        this.f3932u = new w0(this, 3);
        this.f3933v = new u0(this, 2);
        this.f3934w = new v0(this);
        this.x = new q0() { // from class: com.coui.appcompat.poplist.t0
            @Override // com.coui.appcompat.poplist.q0
            public final void a(s0 s0Var2) {
                a1 a1Var = this.f4130a;
                a1Var.getClass();
                s0Var2.getClass();
                Rect rect = a1Var.f3918g;
                int i9 = rect.left;
                Rect rect2 = s0Var2.f4114j;
                int iMin = Math.min(Math.max(i9, rect2.left), rect.right - rect2.width());
                int iMin2 = Math.min(Math.max(rect.top, rect2.top), rect.bottom - rect2.height());
                rect2.set(iMin, iMin2, rect2.width() + iMin, rect2.height() + iMin2);
            }
        };
        this.f3935y = new u0(this, 3);
        this.f3936z = new u0(this, 4);
        new u0(this, 0);
        new u0(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof p0) {
            p0 p0Var = (p0) view;
            if (p0Var.getType() == 2) {
                this.d.e(p0Var, this.c);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                a(viewGroup.getChildAt(i9));
            }
        }
    }

    public final int b() {
        boolean zD = d();
        s0 s0Var = this.c;
        return zD ? s0Var.a0() : s0Var.a0() - this.H;
    }

    public final int c(View view) {
        AnimLevel animLevel = b3.d.f2616a;
        int[] iArr = this.f3914a;
        if (view == null || iArr == null) {
            Log.e("UIUtil", "getLocationOnScreen error, view = " + view + ", position = " + iArr);
        } else if (s4.a.g(37, 4)) {
            int[] locationOnScreen = com.oplus.wrapper.view.View.getLocationOnScreen(view);
            iArr[0] = locationOnScreen[0];
            iArr[1] = locationOnScreen[1];
        } else {
            view.getLocationOnScreen(iArr);
        }
        int i9 = iArr[0];
        view.getLocationInWindow(iArr);
        return i9 - iArr[0];
    }

    public final boolean d() {
        ResponsiveUIModel responsiveUIModel = this.E;
        return responsiveUIModel != null && responsiveUIModel.windowSizeClass().getWindowTotalSizeClass() == WindowTotalSizeClass.Compact;
    }

    public final void e(int i9, int i10) {
        s0 s0Var = this.c;
        Rect rect = this.f3918g;
        s0Var.Z(rect);
        this.A = Math.min(i9, Math.abs(rect.width()));
        this.B = Math.min(i10, Math.abs(rect.height()));
        u0 u0Var = this.f3933v;
        aa.g gVar = this.d;
        gVar.e(u0Var, s0Var);
        gVar.e(this.f3934w, s0Var);
        gVar.e(this.x, s0Var);
        s0Var.X();
        StringBuilder sb2 = (StringBuilder) gVar.c;
        if (sb2 != null) {
            e2.a.d("PopupMenuRuleExecutor", sb2.toString());
        } else {
            e2.a.c("PopupMenuRuleExecutor", "No config rules record! Not initialized!");
        }
    }
}
