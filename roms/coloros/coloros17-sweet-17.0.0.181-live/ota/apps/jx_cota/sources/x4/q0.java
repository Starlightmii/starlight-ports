package x4;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.support.poplist.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public static final boolean O;
    public static final Rect P;
    public static final Rect Q;
    public int A;
    public int B;
    public int C;
    public ResponsiveUIModel D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public boolean L;
    public DisplayCutout M;
    public View N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f10595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r8.y f10596c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m0 f10603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n0 f10604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n0 f10605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n0 f10606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final o0 f10607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n0 f10608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m0 f10609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m0 f10610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final m0 f10611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k0 f10612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l0 f10613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j0 f10614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final k0 f10615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k0 f10616y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10617z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10594a = new Rect();
    public final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f10597e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f10598f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f10599g = new Rect();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f10600h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f10601i = new int[2];
    public final int[] j = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f10602k = new int[2];
    public boolean J = false;
    public final boolean K = true;

    static {
        O = w4.a.f10032b || Log.isLoggable("PopupMenuLocateHelper", 3);
        P = new Rect();
        Q = new Rect();
    }

    /* JADX WARN: Type inference failed for: r4v14, types: [x4.j0] */
    public q0(Context context) {
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.E = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_top_status_bar_margin);
        this.F = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_bottom_navigation_bar_margin);
        this.G = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_main_menu_shrink_width);
        this.H = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_horizontal_overlap_between_main_and_sub_menu);
        this.I = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_vertical_overlap_between_main_and_sub_menu);
        i0 i0Var = new i0();
        i0Var.f10542b = new Rect();
        i0Var.f10543c = new Rect();
        i0Var.d = new Rect();
        i0Var.f10544e = new Rect();
        i0Var.f10545f = new Rect();
        i0Var.f10546g = new Rect();
        i0Var.f10547h = new Rect();
        i0Var.f10548i = new Rect();
        i0Var.j = new Rect();
        this.f10595b = i0Var;
        this.f10596c = new r8.y(14);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_default_vertical_gap_to_anchor);
        Q.set(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        this.f10603l = new m0(this, 0);
        this.f10604m = new n0(this, 0);
        this.f10605n = new n0(this, 1);
        this.f10606o = new n0(this, 2);
        this.f10607p = new o0(this);
        this.f10608q = new n0(this, 3);
        this.f10609r = new m0(this, 1);
        this.f10610s = new m0(this, 2);
        this.f10611t = new m0(this, 3);
        this.f10612u = new k0(this, 2);
        this.f10613v = new l0(this);
        this.f10614w = new h0() { // from class: x4.j0
            @Override // x4.h0
            public final void a(i0 i0Var2) {
                q0 q0Var = this.f10574a;
                q0Var.getClass();
                i0Var2.getClass();
                Rect rect = q0Var.f10598f;
                int i7 = rect.left;
                Rect rect2 = i0Var2.d;
                int iMin = Math.min(Math.max(i7, rect2.left), rect.right - rect2.width());
                int iMin2 = Math.min(Math.max(rect.top, rect2.top), rect.bottom - rect2.height());
                rect2.set(iMin, iMin2, rect2.width() + iMin, rect2.height() + iMin2);
            }
        };
        this.f10615x = new k0(this, 3);
        this.f10616y = new k0(this, 4);
        new k0(this, 0);
        new k0(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof g0) {
            g0 g0Var = (g0) view;
            if (g0Var.getType() == 2) {
                this.f10596c.e(g0Var, this.f10595b);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                a(viewGroup.getChildAt(i7));
            }
        }
    }

    public final int b() {
        boolean zC = c();
        i0 i0Var = this.f10595b;
        return zC ? i0Var.q() : i0Var.q() - this.G;
    }

    public final boolean c() {
        ResponsiveUIModel responsiveUIModel = this.D;
        return responsiveUIModel != null && responsiveUIModel.windowSizeClass().getWindowTotalSizeClass() == WindowTotalSizeClass.Compact;
    }

    public final void d(int i7, int i10) {
        i0 i0Var = this.f10595b;
        Rect rect = this.f10598f;
        i0Var.p(rect);
        this.f10617z = Math.min(i7, Math.abs(rect.width()));
        this.A = Math.min(i10, Math.abs(rect.height()));
        k0 k0Var = this.f10612u;
        r8.y yVar = this.f10596c;
        yVar.e(k0Var, i0Var);
        yVar.e(this.f10613v, i0Var);
        yVar.e(this.f10614w, i0Var);
        i0Var.n();
        StringBuilder sb = (StringBuilder) yVar.f8692c;
        if (sb != null) {
            w4.a.c("PopupMenuRuleExecutor", sb.toString());
        } else {
            w4.a.b("PopupMenuRuleExecutor", "No config rules record! Not initialized!");
        }
    }
}
