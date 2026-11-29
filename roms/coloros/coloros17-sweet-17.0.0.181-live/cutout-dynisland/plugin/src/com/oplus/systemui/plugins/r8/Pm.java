package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class Pm extends AbstractC0028a3 {
    public final X2 r;
    public final String s;
    public final boolean t;
    public final O6 u;
    public C0719yp v;

    /* JADX WARN: Illegal instructions before constructor call */
    public Pm(com.airbnb.lottie.b bVar, X2 x2, Nl nl) {
        int iOrdinal = nl.g.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = nl.h.ordinal();
        super(bVar, x2, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, nl.i, nl.e, nl.f, nl.c, nl.b);
        this.r = x2;
        this.s = nl.a;
        this.t = nl.j;
        V2 v2A = nl.d.a();
        this.u = (O6) v2A;
        v2A.a(this);
        x2.e(v2A);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0028a3, com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        super.d(colorFilter, c0667x1);
        PointF pointF = Ef.a;
        O6 o6 = this.u;
        if (colorFilter == 2) {
            o6.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.F) {
            C0719yp c0719yp = this.v;
            X2 x2 = this.r;
            if (c0719yp != null) {
                x2.o(c0719yp);
            }
            C0719yp c0719yp2 = new C0719yp(c0667x1, null);
            this.v = c0719yp2;
            c0719yp2.a(this);
            x2.e(o6);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0028a3, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        if (this.t) {
            return;
        }
        O6 o6 = this.u;
        int iK = o6.k(o6.c.i(), o6.c());
        C0123de c0123de = this.i;
        c0123de.setColor(iK);
        C0719yp c0719yp = this.v;
        if (c0719yp != null) {
            c0123de.setColorFilter((ColorFilter) c0719yp.e());
        }
        super.g(canvas, matrix, i);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.s;
    }
}
