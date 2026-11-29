package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import m1.a;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class StatementBehavior extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3328b;
    public View c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup.LayoutParams f3332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3340p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Resources f3341q;

    public StatementBehavior() {
        this.f3331g = new int[2];
    }

    @Override // p.b
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i9, int i10) {
        if (this.f3334j <= 0) {
            int[] iArr = this.f3331g;
            view.getLocationOnScreen(iArr);
            this.f3334j = iArr[1];
            this.c = view3;
            View viewFindViewById = view.findViewById(R$id.divider_line);
            this.f3328b = viewFindViewById;
            this.f3327a = viewFindViewById.getWidth();
            this.f3332h = this.f3328b.getLayoutParams();
            int i11 = this.f3334j;
            this.f3335k = i11 - this.f3336l;
            int dimensionPixelOffset = i11 - this.f3341q.getDimensionPixelOffset(R$dimen.preference_divider_width_start_count_offset);
            this.f3338n = dimensionPixelOffset;
            this.f3337m = dimensionPixelOffset - this.f3339o;
        }
        view3.setOnScrollChangeListener(new a(this, 1));
        return false;
    }

    public StatementBehavior(Context context, AttributeSet attributeSet) {
        this.f3331g = new int[2];
        Resources resources = context.getResources();
        this.f3341q = resources;
        this.f3333i = resources.getDimensionPixelOffset(R$dimen.preference_divider_margin_horizontal) * 2;
        this.f3336l = this.f3341q.getDimensionPixelOffset(R$dimen.preference_line_alpha_range_change_offset);
        this.f3339o = this.f3341q.getDimensionPixelOffset(R$dimen.preference_divider_width_change_offset);
    }
}
