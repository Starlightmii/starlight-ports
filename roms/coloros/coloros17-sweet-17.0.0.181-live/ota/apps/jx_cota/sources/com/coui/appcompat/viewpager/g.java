package com.coui.appcompat.viewpager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.m1;
import androidx.viewpager2.widget.n;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ n f4122z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar, Context context) {
        super((COUIViewPager2) nVar.f2313f, context);
        this.f4122z = nVar;
    }

    @Override // com.coui.appcompat.viewpager.e, androidx.recyclerview.widget.o1
    public final void l(View view, m1 m1Var) {
        n nVar = this.f4122z;
        int[] iArrC = nVar.c(((COUIViewPager2) nVar.f2313f).f4088e.getLayoutManager(), view);
        int i7 = iArrC[0];
        int i10 = iArrC[1];
        int iCeil = (int) Math.ceil(r(Math.max(Math.abs(i7), Math.abs(i10))) / 0.3356f);
        if (iCeil > 0) {
            m1Var.c(i7, i10, this.j, iCeil);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final float q(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.e
    public final int r(int i7) {
        return Math.min(100, super.r(i7));
    }
}
