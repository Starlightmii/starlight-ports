package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class L7 implements InterfaceC0201g9, InterfaceC0099ci, R2, Vd {
    public final C0123de a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final ArrayList h;
    public final com.airbnb.lottie.b i;
    public ArrayList j;
    public final C0244ho k;

    public L7(com.airbnb.lottie.b bVar, X2 x2, Hl hl, C0346lf c0346lf) {
        K0 k0;
        String str = hl.a;
        List list = hl.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            I7 i7A = ((P7) list.get(i2)).a(bVar, c0346lf, x2);
            if (i7A != null) {
                arrayList.add(i7A);
            }
        }
        while (true) {
            if (i >= list.size()) {
                k0 = null;
                break;
            }
            P7 p7 = (P7) list.get(i);
            if (p7 instanceof K0) {
                k0 = (K0) p7;
                break;
            }
            i++;
        }
        this(bVar, x2, str, hl.c, arrayList, k0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.c;
        matrix2.set(matrix);
        C0244ho c0244ho = this.k;
        if (c0244ho != null) {
            matrix2.preConcat(c0244ho.e());
        }
        RectF rectF2 = this.e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            I7 i7 = (I7) arrayList.get(size);
            if (i7 instanceof InterfaceC0201g9) {
                ((InterfaceC0201g9) i7).a(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.i.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            I7 i7 = (I7) arrayList.get(size2);
            i7.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(i7);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        C0244ho c0244ho = this.k;
        if (c0244ho != null) {
            c0244ho.c(colorFilter, c0667x1);
        }
    }

    public final List e() {
        if (this.j == null) {
            this.j = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i >= arrayList.size()) {
                    break;
                }
                I7 i7 = (I7) arrayList.get(i);
                if (i7 instanceof InterfaceC0099ci) {
                    this.j.add((InterfaceC0099ci) i7);
                }
                i++;
            }
        }
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        String str = this.f;
        if (!ud.c(i, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            Ud ud3 = new Ud(ud2);
            ud3.a.add(str);
            if (ud.a(i, str)) {
                Ud ud4 = new Ud(ud3);
                ud4.b = this;
                arrayList.add(ud4);
            }
            ud2 = ud3;
        }
        if (!ud.d(i, str)) {
            return;
        }
        int iB = ud.b(i, str) + i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i2 >= arrayList2.size()) {
                return;
            }
            I7 i7 = (I7) arrayList2.get(i2);
            if (i7 instanceof Vd) {
                ((Vd) i7).f(ud, iB, arrayList, ud2);
            }
            i2++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        if (this.g) {
            return;
        }
        Matrix matrix2 = this.c;
        matrix2.set(matrix);
        C0244ho c0244ho = this.k;
        if (c0244ho != null) {
            matrix2.preConcat(c0244ho.e());
            V2 v2 = c0244ho.j;
            i = (int) (((((v2 == null ? 100 : ((Integer) v2.e()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.i.u;
        ArrayList arrayList = this.h;
        boolean z2 = false;
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if ((arrayList.get(i3) instanceof InterfaceC0201g9) && (i2 = i2 + 1) >= 2) {
                    if (i == 255) {
                        break;
                    }
                    z2 = true;
                    break;
                }
            }
        }
        if (z2) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix2, true);
            C0123de c0123de = this.a;
            c0123de.setAlpha(i);
            com.heytap.log.core.a aVar = AbstractC0579tp.a;
            canvas.saveLayer(rectF, c0123de);
        }
        if (z2) {
            i = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof InterfaceC0201g9) {
                ((InterfaceC0201g9) obj).g(canvas, matrix2, i);
            }
        }
        if (z2) {
            canvas.restore();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        throw null;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0099ci
    public final Path h() {
        Matrix matrix = this.c;
        matrix.reset();
        C0244ho c0244ho = this.k;
        if (c0244ho != null) {
            matrix.set(c0244ho.e());
        }
        Path path = this.d;
        path.reset();
        if (!this.g) {
            ArrayList arrayList = this.h;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                I7 i7 = (I7) arrayList.get(size);
                if (i7 instanceof InterfaceC0099ci) {
                    path.addPath(((InterfaceC0099ci) i7).h(), matrix);
                }
            }
        }
        return path;
    }

    public L7(com.airbnb.lottie.b bVar, X2 x2, String str, boolean z, ArrayList arrayList, K0 k0) {
        this.a = new C0123de();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = bVar;
        this.g = z;
        this.h = arrayList;
        if (k0 != null) {
            C0244ho c0244ho = new C0244ho(k0);
            this.k = c0244ho;
            c0244ho.a(x2);
            c0244ho.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            I7 i7 = (I7) arrayList.get(size);
            if (i7 instanceof Pb) {
                arrayList2.add((Pb) i7);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((Pb) arrayList2.get(size2)).e(arrayList.listIterator(arrayList.size()));
        }
    }
}
