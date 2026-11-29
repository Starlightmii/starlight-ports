package com.coui.appcompat.viewpager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.m1;
import androidx.viewpager2.widget.n;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import x3.k;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {
    public final /* synthetic */ n A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ y8.c f4121z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, Context context, y8.c cVar) {
        super((COUIViewPager2) nVar.f2313f, context);
        this.A = nVar;
        this.f4121z = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // com.coui.appcompat.viewpager.e, androidx.recyclerview.widget.o1
    public final void l(View view, m1 m1Var) {
        a1 layoutManager;
        int i7;
        int i10;
        double dCeil;
        int iMax;
        if (view == null) {
            return;
        }
        n nVar = this.A;
        h hVar = ((COUIViewPager2) nVar.f2313f).f4088e;
        if (hVar == null || (layoutManager = hVar.getLayoutManager()) == null) {
            return;
        }
        int[] iArrC = nVar.c(layoutManager, view);
        int i11 = iArrC[0];
        int i12 = iArrC[1];
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) nVar.f2313f;
        float f2 = cOUIViewPager2.f4107y;
        float f10 = cOUIViewPager2.f4108z;
        if (Math.abs(i11) > Math.abs(i12)) {
            i7 = i11;
        } else {
            f2 = f10;
            i7 = i12;
        }
        y8.c cVar = this.f4121z;
        if (f2 != 0.0f) {
            float fAbs = Math.abs(i7);
            float fAbs2 = Math.abs(f2);
            cVar.getClass();
            if (fAbs2 > 2500.0f) {
                fAbs2 = Math.min(fAbs2, 2500.0f + ((float) Math.sqrt(Math.min(6000, fAbs2 - 2500.0f) * 1000.0f)));
            }
            if (fAbs2 != 0.0f) {
                dCeil = Math.ceil(((2.0f * fAbs) / fAbs2) * 1000.0f);
            } else {
                i10 = 500;
            }
            cVar.getClass();
            iMax = Math.max(Math.min(i10, TarArchiveEntry.MILLIS_PER_SECOND), 500);
            if (iMax > 0) {
                m1Var.c(i11, i12, (k) cVar.f10811b, iMax);
            }
        }
        dCeil = Math.ceil(r(Math.abs(i7)) / 0.3356f);
        i10 = (int) dCeil;
        cVar.getClass();
        iMax = Math.max(Math.min(i10, TarArchiveEntry.MILLIS_PER_SECOND), 500);
        if (iMax > 0) {
            m1Var.c(i11, i12, (k) cVar.f10811b, iMax);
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
