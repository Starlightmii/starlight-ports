package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends l0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ o0 f2170q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var, Context context) {
        super(context);
        this.f2170q = o0Var;
    }

    @Override // androidx.recyclerview.widget.l0, androidx.recyclerview.widget.s1
    public final void l(View view, q1 q1Var) {
        o0 o0Var = this.f2170q;
        int[] iArrC = o0Var.c(o0Var.f2174a.getLayoutManager(), view);
        int i9 = iArrC[0];
        int i10 = iArrC[1];
        int iCeil = (int) Math.ceil(((double) r(Math.max(Math.abs(i9), Math.abs(i10)))) / 0.3356d);
        if (iCeil > 0) {
            q1Var.c(i9, i10, this.f2151j, iCeil);
        }
    }

    @Override // androidx.recyclerview.widget.l0
    public final float q(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l0
    public final int r(int i9) {
        return Math.min(100, super.r(i9));
    }
}
