package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.view.n1;

/* JADX INFO: loaded from: classes.dex */
public final class s implements androidx.core.view.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5539b;
    public final int c;
    public final Object d;

    public /* synthetic */ s(int i9, Object obj, int i10, int i11) {
        this.f5538a = i11;
        this.f5539b = i9;
        this.d = obj;
        this.c = i10;
    }

    @Override // androidx.core.view.w
    public n1 onApplyWindowInsets(View view, n1 n1Var) {
        int i9 = n1Var.f1401a.f(7).f13209b;
        View view2 = (View) this.d;
        int i10 = this.f5539b;
        if (i10 >= 0) {
            view2.getLayoutParams().height = i10 + i9;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.c + i9, view2.getPaddingRight(), view2.getPaddingBottom());
        return n1Var;
    }

    public String toString() {
        switch (this.f5538a) {
            case 2:
                StringBuilder sb2 = new StringBuilder("IngestResult{code=");
                sb2.append(this.f5539b);
                sb2.append(", message='");
                sb2.append((String) this.d);
                sb2.append("', count=");
                return dc.a.g(sb2, this.c, '}');
            default:
                return super.toString();
        }
    }

    public s() {
        this.f5538a = 1;
        this.d = new s[256];
        this.f5539b = 0;
        this.c = 0;
    }

    public s(int i9, int i10) {
        this.f5538a = 1;
        this.d = null;
        this.f5539b = i9;
        int i11 = i10 & 7;
        this.c = i11 == 0 ? 8 : i11;
    }
}
