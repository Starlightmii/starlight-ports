package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.support.preference.R$bool;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import m1.a;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class SecondToolbarBehavior extends b implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f3312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3313b;
    public View c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup.LayoutParams f3315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3323n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3324o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Resources f3325p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3326q;

    public SecondToolbarBehavior() {
        this.f3314e = new int[2];
    }

    public final void a() {
        this.c = null;
        View view = this.f3313b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    if (viewGroup.getChildAt(i9).getVisibility() == 0) {
                        this.c = viewGroup.getChildAt(i9);
                        break;
                    }
                }
            }
        }
        if (this.c == null) {
            this.c = this.f3313b;
        }
        View view2 = this.c;
        int[] iArr = this.f3314e;
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f3313b.getRootView().getLocationOnScreen(iArr2);
        int i11 = iArr2[1];
        if (i11 != 0) {
            i10 -= i11;
        }
        this.d = 0;
        if (i10 < this.f3318i) {
            this.d = this.f3319j;
        } else {
            int i12 = this.f3317h;
            if (i10 > i12) {
                this.d = 0;
            } else {
                this.d = i12 - i10;
            }
        }
        int i13 = this.d;
        if (this.f3324o <= 1.0f) {
            float fAbs = Math.abs(i13) / this.f3319j;
            this.f3324o = fAbs;
            this.f3312a.setAlpha(fAbs);
        }
        if (i10 < this.f3320k) {
            this.d = this.f3322m;
        } else {
            int i14 = this.f3321l;
            if (i10 > i14) {
                this.d = 0;
            } else {
                this.d = i14 - i10;
            }
        }
        float fAbs2 = Math.abs(this.d) / this.f3322m;
        ViewGroup.LayoutParams layoutParams = this.f3315f;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int i15 = (int) ((1.0f - fAbs2) * this.f3316g);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i15;
            marginLayoutParams.rightMargin = i15;
        }
        this.f3312a.setLayoutParams(layoutParams);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i9, int i10, int i11) {
        a();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i9) {
    }

    @Override // p.b
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i9, int i10) {
        ViewGroup viewGroup = (ViewGroup) view;
        boolean z10 = (i9 & 2) != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= viewGroup.getHeight();
        if (!this.f3326q && z10) {
            if (this.f3317h <= 0) {
                this.f3313b = view3;
                this.f3312a = viewGroup.findViewById(R$id.divider_line);
            }
            int measuredHeight = viewGroup.getMeasuredHeight();
            this.f3317h = measuredHeight;
            this.f3318i = measuredHeight - this.f3319j;
            int i11 = measuredHeight - this.f3323n;
            this.f3321l = i11;
            this.f3320k = i11 - this.f3322m;
            this.f3312a.getWidth();
            this.f3315f = this.f3312a.getLayoutParams();
            viewGroup.getMeasuredWidth();
            view3.setOnScrollChangeListener(new a(this, 0));
        }
        return false;
    }

    public SecondToolbarBehavior(Context context, AttributeSet attributeSet) {
        this.f3314e = new int[2];
        Resources resources = context.getResources();
        this.f3325p = resources;
        this.f3316g = resources.getDimensionPixelOffset(R$dimen.preference_divider_margin_horizontal);
        this.f3319j = this.f3325p.getDimensionPixelOffset(R$dimen.preference_line_alpha_range_change_offset);
        this.f3322m = this.f3325p.getDimensionPixelOffset(R$dimen.preference_divider_width_change_offset);
        this.f3323n = this.f3325p.getDimensionPixelOffset(R$dimen.preference_divider_width_start_count_offset);
        this.f3326q = this.f3325p.getBoolean(R$bool.is_dialog_preference_immersive);
    }
}
