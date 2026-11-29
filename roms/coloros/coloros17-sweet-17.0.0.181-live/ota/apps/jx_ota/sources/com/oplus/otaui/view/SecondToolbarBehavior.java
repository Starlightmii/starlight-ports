package com.oplus.otaui.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.ota.R;
import m1.a;
import p.b;

/* JADX INFO: loaded from: classes2.dex */
public class SecondToolbarBehavior extends b implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f8317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f8318b;
    public View c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f8320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup.LayoutParams f8321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8326l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8327m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f8328n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8329o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Resources f8330p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8331q;

    public SecondToolbarBehavior() {
        this.f8320f = new int[2];
    }

    public final void a() {
        this.c = null;
        View view = this.f8318b;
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
            this.c = this.f8318b;
        }
        View view2 = this.c;
        int[] iArr = this.f8320f;
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[1];
        this.d = i10;
        this.f8319e = 0;
        if (i10 < this.f8324j) {
            this.f8319e = this.f8325k;
        } else {
            int i11 = this.f8323i;
            if (i10 > i11) {
                this.f8319e = 0;
            } else {
                this.f8319e = i11 - i10;
            }
        }
        int i12 = this.f8319e;
        if (this.f8329o <= 1.0f) {
            float fAbs = Math.abs(i12) / this.f8325k;
            this.f8329o = fAbs;
            this.f8317a.setAlpha(fAbs);
        }
        int i13 = this.d;
        if (i13 < this.f8326l) {
            this.f8319e = this.f8328n;
        } else {
            int i14 = this.f8327m;
            if (i13 > i14) {
                this.f8319e = 0;
            } else {
                this.f8319e = i14 - i13;
            }
        }
        float fAbs2 = Math.abs(this.f8319e) / this.f8328n;
        ViewGroup.LayoutParams layoutParams = this.f8321g;
        layoutParams.width = (int) ((this.f8322h * fAbs2) + this.f8331q);
        this.f8317a.setLayoutParams(layoutParams);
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
        AppBarLayout appBarLayout = (AppBarLayout) view;
        if ((i9 & 2) == 0 || coordinatorLayout.getHeight() - view2.getHeight() > appBarLayout.getHeight()) {
            return false;
        }
        if (this.f8323i <= 0) {
            this.f8323i = appBarLayout.getMeasuredHeight();
            this.f8318b = view3;
            View viewFindViewById = appBarLayout.findViewById(R.id.divider_line);
            this.f8317a = viewFindViewById;
            this.f8331q = viewFindViewById.getWidth();
            this.f8321g = this.f8317a.getLayoutParams();
            appBarLayout.getMeasuredWidth();
            int i11 = this.f8323i;
            this.f8324j = i11 - this.f8325k;
            int dimensionPixelOffset = i11 - this.f8330p.getDimensionPixelOffset(R.dimen.divider_width_start_count_offset);
            this.f8327m = dimensionPixelOffset;
            this.f8326l = dimensionPixelOffset - this.f8328n;
        }
        view3.setOnScrollChangeListener(new a(this, 2));
        return false;
    }

    public SecondToolbarBehavior(Context context, AttributeSet attributeSet) {
        this.f8320f = new int[2];
        Resources resources = context.getResources();
        this.f8330p = resources;
        this.f8322h = resources.getDimensionPixelOffset(R.dimen.common_margin) * 2;
        this.f8325k = this.f8330p.getDimensionPixelOffset(R.dimen.line_alpha_range_change_offset);
        this.f8328n = this.f8330p.getDimensionPixelOffset(R.dimen.divider_width_change_offset);
    }
}
