package com.coui.appcompat.viewpager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.q1;
import androidx.viewpager2.widget.m;
import com.heytap.msp.okipc.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {
    public final /* synthetic */ m A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ d f4849z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, Context context, d dVar) {
        super((COUIViewPager2) mVar.f2413f, context);
        this.A = mVar;
        this.f4849z = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // com.coui.appcompat.viewpager.f, androidx.recyclerview.widget.s1
    public final void l(View view, q1 q1Var) {
        e1 layoutManager;
        int i9;
        int i10;
        double dCeil;
        int iMax;
        if (view == null) {
            return;
        }
        m mVar = this.A;
        i iVar = ((COUIViewPager2) mVar.f2413f).f4821e;
        if (iVar == null || (layoutManager = iVar.getLayoutManager()) == null) {
            return;
        }
        int[] iArrC = mVar.c(layoutManager, view);
        int i11 = iArrC[0];
        int i12 = iArrC[1];
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) mVar.f2413f;
        float f3 = cOUIViewPager2.E;
        float f10 = cOUIViewPager2.F;
        if (Math.abs(i11) > Math.abs(i12)) {
            i9 = i11;
        } else {
            f3 = f10;
            i9 = i12;
        }
        d dVar = this.f4849z;
        if (f3 != 0.0f) {
            float fAbs = Math.abs(i9);
            float fAbs2 = Math.abs(f3);
            float f11 = dVar.d;
            if (fAbs2 > f11) {
                fAbs2 = Math.min(fAbs2, f11 + ((float) Math.sqrt(Math.min(dVar.f4844e, fAbs2 - f11) * 1000.0f)));
            }
            if (fAbs2 != 0.0f) {
                dCeil = Math.ceil(((dVar.f4845f * fAbs) / fAbs2) * 1000.0f);
            } else {
                i10 = Constants.STATUS_INTER_ERROR;
            }
            iMax = Math.max(Math.min(i10, dVar.f4843b), dVar.f4842a);
            if (iMax > 0) {
                q1Var.c(i11, i12, dVar.c, iMax);
            }
        }
        dCeil = Math.ceil(r(Math.abs(i9)) / 0.3356f);
        i10 = (int) dCeil;
        iMax = Math.max(Math.min(i10, dVar.f4843b), dVar.f4842a);
        if (iMax > 0) {
            q1Var.c(i11, i12, dVar.c, iMax);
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
