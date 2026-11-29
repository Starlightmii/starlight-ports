package com.coui.appcompat.viewpager;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.m1;
import com.coui.appcompat.progressbar.q;
import x3.k;

/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.recyclerview.widget.e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ COUIViewPager2 f4120y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(COUIViewPager2 cOUIViewPager2, Context context) {
        super(context);
        this.f4120y = cOUIViewPager2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    @Override // androidx.recyclerview.widget.o1
    public void l(View view, m1 m1Var) {
        int i7;
        e eVar;
        int iP;
        int i10;
        PointF pointF = this.f1897m;
        int iP2 = 0;
        if (pointF != null) {
            float f2 = pointF.x;
            if (f2 == 0.0f) {
                i7 = 0;
            } else {
                i7 = f2 > 0.0f ? 1 : -1;
            }
        } else {
            i7 = 0;
        }
        a1 a1Var = this.f1904t;
        if (a1Var == null || !a1Var.d()) {
            eVar = this;
            iP = 0;
        } else {
            b1 b1Var = (b1) view.getLayoutParams();
            eVar = this;
            iP = eVar.p(a1.z(view) - ((ViewGroup.MarginLayoutParams) b1Var).leftMargin, a1.B(view) + ((ViewGroup.MarginLayoutParams) b1Var).rightMargin, a1Var.G(), a1Var.f1853n - a1Var.H(), i7);
        }
        PointF pointF2 = eVar.f1897m;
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
        a1 a1Var2 = eVar.f1904t;
        if (a1Var2 != null && a1Var2.e()) {
            b1 b1Var2 = (b1) view.getLayoutParams();
            iP2 = eVar.p(a1.C(view) - ((ViewGroup.MarginLayoutParams) b1Var2).topMargin, a1.y(view) + ((ViewGroup.MarginLayoutParams) b1Var2).bottomMargin, a1Var2.I(), a1Var2.f1854o - a1Var2.F(), i10);
        }
        int iSqrt = (int) Math.sqrt((iP2 * iP2) + (iP * iP));
        COUIViewPager2 cOUIViewPager2 = eVar.f4120y;
        q qVar = cOUIViewPager2.f4106x.f4117a;
        if (qVar != null) {
            boolean z10 = m1Var instanceof androidx.recyclerview.widget.d;
            k kVar = (k) qVar.f3684b;
            if (z10) {
                ((androidx.recyclerview.widget.d) m1Var).c(-iP, -iP2, kVar, 650);
                return;
            } else {
                m1Var.c(-iP, -iP2, kVar, 650);
                return;
            }
        }
        int iCeil = (int) Math.ceil(eVar.r(iSqrt) / 0.3356f);
        if (iCeil > 0) {
            if (!(m1Var instanceof androidx.recyclerview.widget.d)) {
                m1Var.c(-iP, -iP2, cOUIViewPager2.f4103u, cOUIViewPager2.f4104v);
                return;
            }
            int i11 = cOUIViewPager2.f4104v;
            if (i11 == Integer.MIN_VALUE) {
                ((androidx.recyclerview.widget.d) m1Var).c(-iP, -iP2, eVar.j, iCeil);
            } else {
                ((androidx.recyclerview.widget.d) m1Var).c(-iP, -iP2, cOUIViewPager2.f4103u, i11);
            }
        }
    }
}
