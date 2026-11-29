package com.coui.appcompat.viewpager;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.q1;

/* JADX INFO: loaded from: classes.dex */
public class f extends androidx.recyclerview.widget.e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ COUIViewPager2 f4848y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(COUIViewPager2 cOUIViewPager2, Context context) {
        super(context);
        this.f4848y = cOUIViewPager2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    @Override // androidx.recyclerview.widget.s1
    public void l(View view, q1 q1Var) {
        int i9;
        int iP;
        int i10;
        PointF pointF = this.f2067m;
        int iP2 = 0;
        if (pointF != null) {
            float f3 = pointF.x;
            if (f3 == 0.0f) {
                i9 = 0;
            } else {
                i9 = f3 > 0.0f ? 1 : -1;
            }
        } else {
            i9 = 0;
        }
        e1 e1Var = this.f2074t;
        if (e1Var == null || !e1Var.d()) {
            iP = 0;
        } else {
            f1 f1Var = (f1) view.getLayoutParams();
            iP = p(e1.z(view) - ((ViewGroup.MarginLayoutParams) f1Var).leftMargin, e1.B(view) + ((ViewGroup.MarginLayoutParams) f1Var).rightMargin, e1Var.G(), e1Var.f2091n - e1Var.H(), i9);
        }
        PointF pointF2 = this.f2067m;
        if (pointF2 != null) {
            float f10 = pointF2.y;
            if (f10 == 0.0f) {
                i10 = 0;
            } else {
                i10 = f10 > 0.0f ? 1 : -1;
            }
        } else {
            i10 = 0;
        }
        e1 e1Var2 = this.f2074t;
        if (e1Var2 != null && e1Var2.e()) {
            f1 f1Var2 = (f1) view.getLayoutParams();
            iP2 = p(e1.C(view) - ((ViewGroup.MarginLayoutParams) f1Var2).topMargin, e1.y(view) + ((ViewGroup.MarginLayoutParams) f1Var2).bottomMargin, e1Var2.I(), e1Var2.f2092o - e1Var2.F(), i10);
        }
        int iSqrt = (int) Math.sqrt((iP2 * iP2) + (iP * iP));
        COUIViewPager2 cOUIViewPager2 = this.f4848y;
        androidx.appcompat.app.i iVar = cOUIViewPager2.D.f4846a;
        if (iVar != null) {
            boolean z10 = q1Var instanceof androidx.recyclerview.widget.d;
            com.coui.appcompat.animation.j jVar = (com.coui.appcompat.animation.j) iVar.f477b;
            int i11 = iVar.f476a;
            if (z10) {
                ((androidx.recyclerview.widget.d) q1Var).c(-iP, -iP2, jVar, i11);
                return;
            } else {
                q1Var.c(-iP, -iP2, jVar, i11);
                return;
            }
        }
        int iCeil = (int) Math.ceil(r(iSqrt) / 0.3356f);
        if (iCeil > 0) {
            if (!(q1Var instanceof androidx.recyclerview.widget.d)) {
                q1Var.c(-iP, -iP2, cOUIViewPager2.A, cOUIViewPager2.B);
                return;
            }
            int i12 = cOUIViewPager2.B;
            if (i12 == Integer.MIN_VALUE) {
                ((androidx.recyclerview.widget.d) q1Var).c(-iP, -iP2, this.f2064j, iCeil);
            } else {
                ((androidx.recyclerview.widget.d) q1Var).c(-iP, -iP2, cOUIViewPager2.A, i12);
            }
        }
    }
}
