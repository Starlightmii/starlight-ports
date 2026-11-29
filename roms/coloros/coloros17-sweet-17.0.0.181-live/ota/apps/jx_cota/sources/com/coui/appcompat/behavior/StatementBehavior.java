package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import g4.a;
import v.b;

/* JADX INFO: loaded from: classes.dex */
public class StatementBehavior extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f3013c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup.LayoutParams f3017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3018i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3022n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3023o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3024p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Resources f3025q;

    public StatementBehavior() {
        this.f3016g = new int[2];
    }

    @Override // v.b
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i10) {
        if (this.j <= 0) {
            int[] iArr = this.f3016g;
            view.getLocationOnScreen(iArr);
            this.j = iArr[1];
            this.f3013c = view3;
            View viewFindViewById = view.findViewById(R$id.divider_line);
            this.f3012b = viewFindViewById;
            this.f3011a = viewFindViewById.getWidth();
            this.f3017h = this.f3012b.getLayoutParams();
            int i11 = this.j;
            this.f3019k = i11 - this.f3020l;
            int dimensionPixelOffset = i11 - this.f3025q.getDimensionPixelOffset(R$dimen.preference_divider_width_start_count_offset);
            this.f3022n = dimensionPixelOffset;
            this.f3021m = dimensionPixelOffset - this.f3023o;
        }
        view3.setOnScrollChangeListener(new a(this, 1));
        return false;
    }

    public StatementBehavior(Context context, AttributeSet attributeSet) {
        this.f3016g = new int[2];
        Resources resources = context.getResources();
        this.f3025q = resources;
        this.f3018i = resources.getDimensionPixelOffset(R$dimen.preference_divider_margin_horizontal) * 2;
        this.f3020l = this.f3025q.getDimensionPixelOffset(R$dimen.preference_line_alpha_range_change_offset);
        this.f3023o = this.f3025q.getDimensionPixelOffset(R$dimen.preference_divider_width_change_offset);
    }
}
