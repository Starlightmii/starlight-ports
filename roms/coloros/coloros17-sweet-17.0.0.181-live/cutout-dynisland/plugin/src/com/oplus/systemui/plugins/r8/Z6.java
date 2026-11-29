package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Z6 extends X2 {
    public V2 C;
    public final ArrayList D;
    public final RectF E;
    public final RectF F;
    public final Paint G;
    public float H;
    public boolean I;

    public Z6(com.airbnb.lottie.b bVar, C0150ee c0150ee, List list, C0346lf c0346lf) {
        int i;
        X2 x2;
        X2 z6;
        super(bVar, c0150ee);
        this.D = new ArrayList();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new Paint();
        this.I = true;
        F0 f0 = c0150ee.s;
        if (f0 != null) {
            V2 v2A = f0.a();
            this.C = v2A;
            e(v2A);
            this.C.a(this);
        } else {
            this.C = null;
        }
        C0179ff c0179ff = new C0179ff(c0346lf.j.size());
        int size = list.size() - 1;
        X2 x3 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C0150ee c0150ee2 = (C0150ee) list.get(size);
            int iOrdinal = c0150ee2.e.ordinal();
            if (iOrdinal == 0) {
                z6 = new Z6(bVar, c0150ee2, (List) c0346lf.c.get(c0150ee2.g), c0346lf);
            } else if (iOrdinal == 1) {
                z6 = new C0103cm(bVar, c0150ee2);
            } else if (iOrdinal == 2) {
                z6 = new C0706yc(bVar, c0150ee2);
            } else if (iOrdinal == 3) {
                z6 = new C0181fh(bVar, c0150ee2);
            } else if (iOrdinal == 4) {
                z6 = new Kl(bVar, c0150ee2, this, c0346lf);
            } else if (iOrdinal != 5) {
                AbstractC0068bf.b("Unknown layer type " + c0150ee2.e);
                z6 = null;
            } else {
                z6 = new C0605un(bVar, c0150ee2);
            }
            if (z6 != null) {
                c0179ff.e(z6.p.d, z6);
                if (x3 != null) {
                    x3.s = z6;
                    x3 = null;
                } else {
                    this.D.add(0, z6);
                    int iOrdinal2 = c0150ee2.u.ordinal();
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        x3 = z6;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < c0179ff.f(); i++) {
            X2 x4 = (X2) c0179ff.b(c0179ff.d(i));
            if (x4 != null && (x2 = (X2) c0179ff.b(x4.p.f)) != null) {
                x4.t = x2;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((X2) arrayList.get(size)).a(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        super.d(colorFilter, c0667x1);
        if (colorFilter == Ef.z) {
            C0719yp c0719yp = new C0719yp(c0667x1, null);
            this.C = c0719yp;
            c0719yp.a(this);
            e(this.C);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void j(Canvas canvas, Matrix matrix, int i) {
        RectF rectF = this.F;
        C0150ee c0150ee = this.p;
        rectF.set(0.0f, 0.0f, c0150ee.o, c0150ee.p);
        matrix.mapRect(rectF);
        boolean z = this.o.u;
        ArrayList arrayList = this.D;
        boolean z2 = z && arrayList.size() > 1 && i != 255;
        if (z2) {
            Paint paint = this.G;
            paint.setAlpha(i);
            com.heytap.log.core.a aVar = AbstractC0579tp.a;
            canvas.saveLayer(rectF, paint);
        } else {
            canvas.save();
        }
        if (z2) {
            i = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((this.I || !"__container".equals(c0150ee.c)) && !rectF.isEmpty()) ? canvas.clipRect(rectF) : true) {
                ((X2) arrayList.get(size)).g(canvas, matrix, i);
            }
        }
        canvas.restore();
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void p(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((X2) arrayList2.get(i2)).f(ud, i, arrayList, ud2);
            i2++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void q(boolean z) {
        super.q(z);
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((X2) obj).q(z);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void r(float f) {
        this.H = f;
        super.r(f);
        V2 v2 = this.C;
        C0150ee c0150ee = this.p;
        if (v2 != null) {
            C0346lf c0346lf = this.o.b;
            f = ((((Float) v2.e()).floatValue() * c0150ee.b.n) - c0150ee.b.l) / ((c0346lf.m - c0346lf.l) + 0.01f);
        }
        if (this.C == null) {
            C0346lf c0346lf2 = c0150ee.b;
            f -= c0150ee.n / (c0346lf2.m - c0346lf2.l);
        }
        if (c0150ee.m != 0.0f && !"__container".equals(c0150ee.c)) {
            f /= c0150ee.m;
        }
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((X2) arrayList.get(size)).r(f);
        }
    }
}
