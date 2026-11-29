package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class Cj implements InterfaceC0201g9, InterfaceC0099ci, Pb, R2, Wd {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final com.airbnb.lottie.b c;
    public final X2 d;
    public final String e;
    public final boolean f;
    public final Ma g;
    public final Ma h;
    public final C0244ho i;
    public L7 j;

    public Cj(com.airbnb.lottie.b bVar, X2 x2, C0462pj c0462pj) {
        this.c = bVar;
        this.d = x2;
        this.e = (String) c0462pj.b;
        this.f = c0462pj.d;
        V2 v2A = c0462pj.c.a();
        this.g = (Ma) v2A;
        x2.e(v2A);
        v2A.a(this);
        V2 v2A2 = ((F0) c0462pj.e).a();
        this.h = (Ma) v2A2;
        x2.e(v2A2);
        v2A2.a(this);
        K0 k0 = (K0) c0462pj.f;
        k0.getClass();
        C0244ho c0244ho = new C0244ho(k0);
        this.i = c0244ho;
        c0244ho.a(x2);
        c0244ho.b(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        this.j.a(rectF, matrix, z);
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.c.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        this.j.c(list, list2);
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        if (this.i.c(colorFilter, c0667x1)) {
            return;
        }
        if (colorFilter == Ef.p) {
            this.g.j(c0667x1);
        } else if (colorFilter == Ef.q) {
            this.h.j(c0667x1);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Pb
    public final void e(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((I7) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new L7(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        Fg.f(ud, i, arrayList, ud2, this);
        for (int i2 = 0; i2 < this.j.h.size(); i2++) {
            I7 i7 = (I7) this.j.h.get(i2);
            if (i7 instanceof Wd) {
                Fg.f(ud, i, arrayList, ud2, (Wd) i7);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        C0244ho c0244ho = this.i;
        float fFloatValue3 = ((Float) c0244ho.m.e()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) c0244ho.n.e()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrix2 = this.a;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(c0244ho.f(f + fFloatValue2));
            this.j.g(canvas, matrix2, (int) (Fg.e(fFloatValue3, fFloatValue4, f / fFloatValue) * i));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0099ci
    public final Path h() {
        Path pathH = this.j.h();
        Path path = this.b;
        path.reset();
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            Matrix matrix = this.a;
            matrix.set(this.i.f(i + fFloatValue2));
            path.addPath(pathH, matrix);
        }
        return path;
    }
}
