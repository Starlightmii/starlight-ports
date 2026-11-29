package com.oplus.systemui.plugins.r8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class X2 implements InterfaceC0201g9, R2, Vd {
    public float A;
    public BlurMaskFilter B;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final C0123de d = new C0123de(1, 0);
    public final C0123de e;
    public final C0123de f;
    public final C0123de g;
    public final C0123de h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final com.airbnb.lottie.b o;
    public final C0150ee p;
    public final C0222h2 q;
    public final Ma r;
    public X2 s;
    public X2 t;
    public List u;
    public final ArrayList v;
    public final C0244ho w;
    public boolean x;
    public boolean y;
    public C0123de z;

    public X2(com.airbnb.lottie.b bVar, C0150ee c0150ee) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new C0123de(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new C0123de(mode2);
        C0123de c0123de = new C0123de(1, 0);
        this.g = c0123de;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        C0123de c0123de2 = new C0123de();
        c0123de2.setXfermode(new PorterDuffXfermode(mode3));
        this.h = c0123de2;
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.o = bVar;
        this.p = c0150ee;
        if (c0150ee.u == Layer$MatteType.c) {
            c0123de.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c0123de.setXfermode(new PorterDuffXfermode(mode));
        }
        K0 k0 = c0150ee.i;
        k0.getClass();
        C0244ho c0244ho = new C0244ho(k0);
        this.w = c0244ho;
        c0244ho.b(this);
        List list = c0150ee.h;
        if (list != null && !list.isEmpty()) {
            C0222h2 c0222h2 = new C0222h2(list);
            this.q = c0222h2;
            ArrayList arrayList = (ArrayList) c0222h2.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((V2) obj).a(this);
            }
            ArrayList arrayList2 = (ArrayList) this.q.c;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                V2 v2 = (V2) obj2;
                e(v2);
                v2.a(this);
            }
        }
        C0150ee c0150ee2 = this.p;
        if (c0150ee2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        Ma ma = new Ma(c0150ee2.t);
        this.r = ma;
        ma.b = true;
        ma.a(new R2() { // from class: com.oplus.systemui.plugins.r8.W2
            @Override // com.oplus.systemui.plugins.r8.R2
            public final void b() {
                X2 x2 = this.a;
                boolean z = x2.r.k() == 1.0f;
                if (z != x2.x) {
                    x2.x = z;
                    x2.o.invalidateSelf();
                }
            }
        });
        boolean z = ((Float) this.r.e()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        e(this.r);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((X2) this.u.get(size)).w.e());
                }
            } else {
                X2 x2 = this.t;
                if (x2 != null) {
                    matrix2.preConcat(x2.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.o.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        this.w.c(colorFilter, c0667x1);
    }

    public final void e(V2 v2) {
        if (v2 == null) {
            return;
        }
        this.v.add(v2);
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        X2 x2 = this.s;
        C0150ee c0150ee = this.p;
        if (x2 != null) {
            String str = x2.p.c;
            Ud ud3 = new Ud(ud2);
            ud3.a.add(str);
            if (ud.a(i, this.s.p.c)) {
                X2 x3 = this.s;
                Ud ud4 = new Ud(ud3);
                ud4.b = x3;
                arrayList.add(ud4);
            }
            if (ud.d(i, c0150ee.c)) {
                this.s.p(ud, ud.b(i, this.s.p.c) + i, arrayList, ud3);
            }
        }
        if (ud.c(i, c0150ee.c)) {
            String str2 = c0150ee.c;
            if (!"__container".equals(str2)) {
                Ud ud5 = new Ud(ud2);
                ud5.a.add(str2);
                if (ud.a(i, str2)) {
                    Ud ud6 = new Ud(ud5);
                    ud6.b = this;
                    arrayList.add(ud6);
                }
                ud2 = ud5;
            }
            if (ud.d(i, str2)) {
                p(ud, ud.b(i, str2) + i, arrayList, ud2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        int i2;
        float f;
        RectF rectF;
        C0123de c0123de;
        char c;
        Integer num;
        int i3 = 1;
        if (this.x) {
            C0150ee c0150ee = this.p;
            if (c0150ee.v) {
                return;
            }
            i();
            Matrix matrix2 = this.b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((X2) this.u.get(size)).w.e());
            }
            C0244ho c0244ho = this.w;
            V2 v2 = c0244ho.j;
            int iIntValue = (int) ((((i / 255.0f) * ((v2 == null || (num = (Integer) v2.e()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (!(this.s != null) && !m()) {
                matrix2.preConcat(c0244ho.e());
                j(canvas, matrix2, iIntValue);
                n();
                return;
            }
            RectF rectF2 = this.i;
            a(rectF2, matrix2, false);
            if (this.s != null && c0150ee.u != Layer$MatteType.c) {
                RectF rectF3 = this.l;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.s.a(rectF3, matrix, true);
                if (!rectF2.intersect(rectF3)) {
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(c0244ho.e());
            RectF rectF4 = this.k;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zM = m();
            Path path = this.a;
            C0222h2 c0222h2 = this.q;
            int i4 = 3;
            int i5 = 2;
            if (zM) {
                int size2 = ((List) c0222h2.a).size();
                int i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        Wf wf = (Wf) ((List) c0222h2.a).get(i6);
                        Path path2 = (Path) ((V2) ((ArrayList) c0222h2.b).get(i6)).e();
                        if (path2 != null) {
                            path.set(path2);
                            path.transform(matrix2);
                            int iOrdinal = wf.a.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != i3) {
                                    if (iOrdinal != i5) {
                                        if (iOrdinal == i4) {
                                        }
                                        rectF = this.m;
                                        path.computeBounds(rectF, false);
                                        if (i6 == 0) {
                                            rectF4.set(rectF);
                                        } else {
                                            rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                        }
                                    }
                                }
                                i2 = i3;
                            }
                            if (wf.d) {
                                i2 = i3;
                            }
                            rectF = this.m;
                            path.computeBounds(rectF, false);
                            if (i6 == 0) {
                                rectF4.set(rectF);
                            } else {
                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                            }
                        }
                        i6++;
                        i3 = i3;
                        i5 = 2;
                        i4 = 3;
                    } else {
                        i2 = i3;
                        if (!rectF2.intersect(rectF4)) {
                            f = 0.0f;
                            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                    f = 0.0f;
                }
            } else {
                f = 0.0f;
                i2 = 1;
            }
            RectF rectF5 = this.j;
            rectF5.set(f, f, canvas.getWidth(), canvas.getHeight());
            Matrix matrix3 = this.c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF2.intersect(rectF5)) {
                rectF2.set(f, f, f, f);
            }
            if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                C0123de c0123de2 = this.d;
                c0123de2.setAlpha(255);
                com.heytap.log.core.a aVar = AbstractC0579tp.a;
                canvas.saveLayer(rectF2, c0123de2);
                canvas.drawRect(rectF2.left - 1.0f, rectF2.top - 1.0f, rectF2.right + 1.0f, rectF2.bottom + 1.0f, this.h);
                j(canvas, matrix2, iIntValue);
                if (m()) {
                    C0123de c0123de3 = this.e;
                    canvas.saveLayer(rectF2, c0123de3);
                    int i7 = 0;
                    while (i7 < ((List) c0222h2.a).size()) {
                        List list = (List) c0222h2.a;
                        Wf wf2 = (Wf) list.get(i7);
                        ArrayList arrayList = (ArrayList) c0222h2.b;
                        V2 v3 = (V2) arrayList.get(i7);
                        V2 v4 = (V2) ((ArrayList) c0222h2.c).get(i7);
                        int iOrdinal2 = wf2.a.ordinal();
                        int i8 = i7;
                        C0123de c0123de4 = this.f;
                        boolean z = wf2.d;
                        if (iOrdinal2 == 0) {
                            c = 255;
                            if (z) {
                                com.heytap.log.core.a aVar2 = AbstractC0579tp.a;
                                canvas.saveLayer(rectF2, c0123de2);
                                canvas.drawRect(rectF2, c0123de2);
                                path.set((Path) v3.e());
                                path.transform(matrix2);
                                c0123de2.setAlpha((int) (((Integer) v4.e()).intValue() * 2.55f));
                                canvas.drawPath(path, c0123de4);
                                canvas.restore();
                            } else {
                                path.set((Path) v3.e());
                                path.transform(matrix2);
                                c0123de2.setAlpha((int) (((Integer) v4.e()).intValue() * 2.55f));
                                canvas.drawPath(path, c0123de2);
                            }
                        } else if (iOrdinal2 != i2) {
                            if (iOrdinal2 != 2) {
                                if (iOrdinal2 == 3 && !arrayList.isEmpty()) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= list.size()) {
                                            c0123de2.setAlpha(255);
                                            canvas.drawRect(rectF2, c0123de2);
                                            break;
                                        } else if (((Wf) list.get(i9)).a != Mask$MaskMode.e) {
                                            break;
                                        } else {
                                            i9++;
                                        }
                                    }
                                }
                            } else if (z) {
                                com.heytap.log.core.a aVar3 = AbstractC0579tp.a;
                                canvas.saveLayer(rectF2, c0123de3);
                                canvas.drawRect(rectF2, c0123de2);
                                c0123de4.setAlpha((int) (((Integer) v4.e()).intValue() * 2.55f));
                                path.set((Path) v3.e());
                                path.transform(matrix2);
                                canvas.drawPath(path, c0123de4);
                                canvas.restore();
                            } else {
                                com.heytap.log.core.a aVar4 = AbstractC0579tp.a;
                                canvas.saveLayer(rectF2, c0123de3);
                                path.set((Path) v3.e());
                                path.transform(matrix2);
                                c0123de2.setAlpha((int) (((Integer) v4.e()).intValue() * 2.55f));
                                canvas.drawPath(path, c0123de2);
                                canvas.restore();
                            }
                            c = 255;
                        } else {
                            if (i8 == 0) {
                                c0123de2.setColor(-16777216);
                                c = 255;
                                c0123de2.setAlpha(255);
                                canvas.drawRect(rectF2, c0123de2);
                            } else {
                                c = 255;
                            }
                            if (z) {
                                com.heytap.log.core.a aVar5 = AbstractC0579tp.a;
                                canvas.saveLayer(rectF2, c0123de4);
                                canvas.drawRect(rectF2, c0123de2);
                                c0123de4.setAlpha((int) (((Integer) v4.e()).intValue() * 2.55f));
                                path.set((Path) v3.e());
                                path.transform(matrix2);
                                canvas.drawPath(path, c0123de4);
                                canvas.restore();
                            } else {
                                path.set((Path) v3.e());
                                path.transform(matrix2);
                                canvas.drawPath(path, c0123de4);
                            }
                        }
                        i2 = 1;
                        i7 = i8 + 1;
                    }
                    canvas.restore();
                }
                if (this.s != null) {
                    canvas.saveLayer(rectF2, this.g);
                    canvas.drawRect(rectF2.left - 1.0f, rectF2.top - 1.0f, rectF2.right + 1.0f, rectF2.bottom + 1.0f, this.h);
                    this.s.g(canvas, matrix, iIntValue);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.y && (c0123de = this.z) != null) {
                c0123de.setStyle(Paint.Style.STROKE);
                this.z.setColor(-251901);
                this.z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF2, this.z);
                this.z.setStyle(Paint.Style.FILL);
                this.z.setColor(1357638635);
                canvas.drawRect(rectF2, this.z);
            }
            n();
        }
    }

    public final void i() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (X2 x2 = this.t; x2 != null; x2 = x2.t) {
            this.u.add(x2);
        }
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i);

    public Vg k() {
        return this.p.w;
    }

    public N6 l() {
        return this.p.x;
    }

    public final boolean m() {
        C0222h2 c0222h2 = this.q;
        return (c0222h2 == null || ((ArrayList) c0222h2.b).isEmpty()) ? false : true;
    }

    public final void n() {
        C0238hi c0238hi = this.o.b.a;
        String str = this.p.c;
        if (c0238hi.a) {
            HashMap map = c0238hi.c;
            Xf xf = (Xf) map.get(str);
            if (xf == null) {
                xf = new Xf();
                map.put(str, xf);
            }
            int i = xf.a + 1;
            xf.a = i;
            if (i == Integer.MAX_VALUE) {
                xf.a = i / 2;
            }
            if (str.equals("__container")) {
                B2 b2 = c0238hi.b;
                b2.getClass();
                C0556t2 c0556t2 = new C0556t2(b2);
                if (c0556t2.hasNext()) {
                    c0556t2.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void o(V2 v2) {
        this.v.remove(v2);
    }

    public void p(Ud ud, int i, ArrayList arrayList, Ud ud2) {
    }

    public void q(boolean z) {
        if (z && this.z == null) {
            this.z = new C0123de();
        }
        this.y = z;
    }

    public void r(float f) {
        C0244ho c0244ho = this.w;
        V2 v2 = c0244ho.j;
        if (v2 != null) {
            v2.i(f);
        }
        V2 v3 = c0244ho.m;
        if (v3 != null) {
            v3.i(f);
        }
        V2 v4 = c0244ho.n;
        if (v4 != null) {
            v4.i(f);
        }
        V2 v5 = c0244ho.f;
        if (v5 != null) {
            v5.i(f);
        }
        V2 v6 = c0244ho.g;
        if (v6 != null) {
            v6.i(f);
        }
        V2 v7 = c0244ho.h;
        if (v7 != null) {
            v7.i(f);
        }
        V2 v8 = c0244ho.i;
        if (v8 != null) {
            v8.i(f);
        }
        Ma ma = c0244ho.k;
        if (ma != null) {
            ma.i(f);
        }
        Ma ma2 = c0244ho.l;
        if (ma2 != null) {
            ma2.i(f);
        }
        C0222h2 c0222h2 = this.q;
        if (c0222h2 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) c0222h2.b;
                if (i >= arrayList.size()) {
                    break;
                }
                ((V2) arrayList.get(i)).i(f);
                i++;
            }
        }
        Ma ma3 = this.r;
        if (ma3 != null) {
            ma3.i(f);
        }
        X2 x2 = this.s;
        if (x2 != null) {
            x2.r(f);
        }
        ArrayList arrayList2 = this.v;
        arrayList2.size();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((V2) arrayList2.get(i2)).i(f);
        }
        arrayList2.size();
    }
}
