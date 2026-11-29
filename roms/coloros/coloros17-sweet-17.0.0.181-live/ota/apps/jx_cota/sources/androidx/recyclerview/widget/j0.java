package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends h0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k0 f1962q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, Context context) {
        super(context);
        this.f1962q = k0Var;
    }

    @Override // androidx.recyclerview.widget.h0, androidx.recyclerview.widget.o1
    public final void l(View view, m1 m1Var) {
        k0 k0Var = this.f1962q;
        int[] iArrC = k0Var.c(k0Var.f1967a.getLayoutManager(), view);
        int i7 = iArrC[0];
        int i10 = iArrC[1];
        int iCeil = (int) Math.ceil(((double) r(Math.max(Math.abs(i7), Math.abs(i10)))) / 0.3356d);
        if (iCeil > 0) {
            m1Var.c(i7, i10, this.j, iCeil);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public final float q(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.h0
    public final int r(int i7) {
        return Math.min(100, super.r(i7));
    }
}
