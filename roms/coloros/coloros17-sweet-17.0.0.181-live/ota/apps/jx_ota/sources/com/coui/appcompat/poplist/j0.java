package com.coui.appcompat.poplist;

import android.graphics.Point;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4025b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j0(Object obj, View view, int i9) {
        this.f4024a = i9;
        this.c = obj;
        this.f4025b = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        boolean z10;
        switch (this.f4024a) {
            case 0:
                k0 k0Var = (k0) this.c;
                o0 o0Var = k0Var.c;
                if (o0Var != null) {
                    int i17 = k0Var.d;
                    View view2 = this.f4025b;
                    m0 m0Var = k0Var.f4032g;
                    m0.a(m0Var, view2, o0Var, i17);
                    if (k0Var.f4030e && !(z10 = m0Var.f4081q) && i11 - i9 > 0) {
                        if (!z10) {
                            m0Var.f4081q = true;
                        }
                        boolean z11 = m0Var.f4081q;
                        break;
                    }
                }
                break;
            case 1:
                l0 l0Var = (l0) this.c;
                o0 o0Var2 = l0Var.f4038h;
                if (o0Var2 != null) {
                    m0.a(l0Var.f4041k, this.f4025b, o0Var2, l0Var.f4039i);
                    break;
                }
                break;
            default:
                View view3 = this.f4025b;
                view3.removeOnLayoutChangeListener(this);
                jc.i iVar = (jc.i) this.c;
                view3.post(new bf.b((Window) iVar.f10448a, (View) iVar.c, (Point) iVar.f10449b, (Point) iVar.d, 9));
                break;
        }
    }
}
