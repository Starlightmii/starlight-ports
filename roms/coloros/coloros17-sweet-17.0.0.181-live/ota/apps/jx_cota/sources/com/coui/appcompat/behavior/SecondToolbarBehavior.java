package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.support.preference.R$bool;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import g4.a;
import v.b;

/* JADX INFO: loaded from: classes.dex */
public class SecondToolbarBehavior extends b implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f2996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f2997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f2998c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f2999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup.LayoutParams f3000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3003i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3007n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3008o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Resources f3009p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3010q;

    public SecondToolbarBehavior() {
        this.f2999e = new int[2];
    }

    public final void a() {
        this.f2998c = null;
        View view = this.f2997b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                    if (viewGroup.getChildAt(i7).getVisibility() == 0) {
                        this.f2998c = viewGroup.getChildAt(i7);
                        break;
                    }
                }
            }
        }
        if (this.f2998c == null) {
            this.f2998c = this.f2997b;
        }
        View view2 = this.f2998c;
        int[] iArr = this.f2999e;
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f2997b.getRootView().getLocationOnScreen(iArr2);
        int i11 = iArr2[1];
        if (i11 != 0) {
            i10 -= i11;
        }
        this.d = 0;
        if (i10 < this.f3003i) {
            this.d = this.j;
        } else {
            int i12 = this.f3002h;
            if (i10 > i12) {
                this.d = 0;
            } else {
                this.d = i12 - i10;
            }
        }
        int i13 = this.d;
        if (this.f3008o <= 1.0f) {
            float fAbs = Math.abs(i13) / this.j;
            this.f3008o = fAbs;
            this.f2996a.setAlpha(fAbs);
        }
        if (i10 < this.f3004k) {
            this.d = this.f3006m;
        } else {
            int i14 = this.f3005l;
            if (i10 > i14) {
                this.d = 0;
            } else {
                this.d = i14 - i10;
            }
        }
        float fAbs2 = Math.abs(this.d) / this.f3006m;
        ViewGroup.LayoutParams layoutParams = this.f3000f;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int i15 = (int) ((1.0f - fAbs2) * this.f3001g);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i15;
            marginLayoutParams.rightMargin = i15;
        }
        this.f2996a.setLayoutParams(layoutParams);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i7, int i10, int i11) {
        a();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i7) {
    }

    @Override // v.b
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i10) {
        AppBarLayout appBarLayout = (AppBarLayout) view;
        boolean z10 = (i7 & 2) != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight();
        if (!this.f3010q && z10) {
            if (this.f3002h <= 0) {
                this.f2997b = view3;
                this.f2996a = appBarLayout.findViewById(R$id.divider_line);
            }
            int measuredHeight = appBarLayout.getMeasuredHeight();
            this.f3002h = measuredHeight;
            this.f3003i = measuredHeight - this.j;
            int i11 = measuredHeight - this.f3007n;
            this.f3005l = i11;
            this.f3004k = i11 - this.f3006m;
            this.f2996a.getWidth();
            this.f3000f = this.f2996a.getLayoutParams();
            appBarLayout.getMeasuredWidth();
            view3.setOnScrollChangeListener(new a(this, 0));
        }
        return false;
    }

    public SecondToolbarBehavior(Context context, AttributeSet attributeSet) {
        this.f2999e = new int[2];
        Resources resources = context.getResources();
        this.f3009p = resources;
        this.f3001g = resources.getDimensionPixelOffset(R$dimen.preference_divider_margin_horizontal);
        this.j = this.f3009p.getDimensionPixelOffset(R$dimen.preference_line_alpha_range_change_offset);
        this.f3006m = this.f3009p.getDimensionPixelOffset(R$dimen.preference_divider_width_change_offset);
        this.f3007n = this.f3009p.getDimensionPixelOffset(R$dimen.preference_divider_width_start_count_offset);
        this.f3010q = this.f3009p.getBoolean(R$bool.is_dialog_preference_immersive);
    }
}
