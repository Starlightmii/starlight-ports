package com.coui.appcompat.viewpager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.q1;
import androidx.viewpager2.widget.m;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ m f4850z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context) {
        super((COUIViewPager2) mVar.f2413f, context);
        this.f4850z = mVar;
    }

    @Override // com.coui.appcompat.viewpager.f, androidx.recyclerview.widget.s1
    public final void l(View view, q1 q1Var) {
        m mVar = this.f4850z;
        int[] iArrC = mVar.c(((COUIViewPager2) mVar.f2413f).f4821e.getLayoutManager(), view);
        int i9 = iArrC[0];
        int i10 = iArrC[1];
        int iCeil = (int) Math.ceil(r(Math.max(Math.abs(i9), Math.abs(i10))) / 0.3356f);
        if (iCeil > 0) {
            q1Var.c(i9, i10, this.f2064j, iCeil);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final float q(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.e
    public final int r(int i9) {
        return Math.min(100, super.r(i9));
    }
}
