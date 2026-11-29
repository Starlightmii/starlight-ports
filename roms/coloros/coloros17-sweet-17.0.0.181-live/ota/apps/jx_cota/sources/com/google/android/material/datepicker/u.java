package com.google.android.material.datepicker;

import android.view.View;
import i0.i1;

/* JADX INFO: loaded from: classes.dex */
public final class u implements i0.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4484c;

    public u(u1.a aVar, String str, String str2) {
        if (aVar.f9525n == null) {
            aVar.f9525n = this;
        } else {
            aVar.f9526o.f4484c = this;
        }
        aVar.f9526o = this;
        this.f4482a = aVar.d(str);
        this.f4483b = aVar.d(str2);
    }

    @Override // i0.u
    public i1 onApplyWindowInsets(View view, i1 i1Var) {
        int i7 = i1Var.f6318a.f(7).f11b;
        View view2 = (View) this.f4484c;
        int i10 = this.f4482a;
        if (i10 >= 0) {
            view2.getLayoutParams().height = i10 + i7;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f4483b + i7, view2.getPaddingRight(), view2.getPaddingBottom());
        return i1Var;
    }
}
