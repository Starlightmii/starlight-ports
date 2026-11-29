package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.R;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0136e0 extends C0403ng {
    public final /* synthetic */ int l = 0;
    public final /* synthetic */ C0275j0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0136e0(C0275j0 c0275j0, Context context, MenuC0069bg menuC0069bg, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC0069bg, true);
        this.m = c0275j0;
        this.f = 8388613;
        C0248i0 c0248i0 = c0275j0.x;
        this.h = c0248i0;
        AbstractC0319kg abstractC0319kg = this.i;
        if (abstractC0319kg != null) {
            abstractC0319kg.i(c0248i0);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0403ng
    public final void c() {
        switch (this.l) {
            case 0:
                C0275j0 c0275j0 = this.m;
                c0275j0.u = null;
                c0275j0.getClass();
                super.c();
                break;
            default:
                C0275j0 c0275j1 = this.m;
                MenuC0069bg menuC0069bg = c0275j1.d;
                if (menuC0069bg != null) {
                    menuC0069bg.c(true);
                }
                c0275j1.t = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0136e0(C0275j0 c0275j0, Context context, Qm qm, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, qm, false);
        this.m = c0275j0;
        if ((qm.B.x & 32) != 32) {
            View view2 = c0275j0.j;
            this.e = view2 == null ? (View) c0275j0.i : view2;
        }
        C0248i0 c0248i0 = c0275j0.x;
        this.h = c0248i0;
        AbstractC0319kg abstractC0319kg = this.i;
        if (abstractC0319kg != null) {
            abstractC0319kg.i(c0248i0);
        }
    }
}
