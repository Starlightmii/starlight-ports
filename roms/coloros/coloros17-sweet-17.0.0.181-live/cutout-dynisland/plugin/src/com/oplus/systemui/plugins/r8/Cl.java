package com.oplus.systemui.plugins.r8;

import android.graphics.ColorFilter;
import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Cl implements InterfaceC0099ci, R2, Wd {
    public final String b;
    public final boolean c;
    public final com.airbnb.lottie.b d;
    public final Jl e;
    public boolean f;
    public final Path a = new Path();
    public final Vg g = new Vg(8);

    public Cl(com.airbnb.lottie.b bVar, X2 x2, Ll ll) {
        this.b = ll.a;
        this.c = ll.d;
        this.d = bVar;
        Jl jl = new Jl((List) ll.c.b);
        this.e = jl;
        x2.e(jl);
        jl.a(this);
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b A[SYNTHETIC] */
    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i >= arrayList2.size()) {
                this.e.m = arrayList;
                return;
            }
            I7 i7 = (I7) arrayList2.get(i);
            if (i7 instanceof C0662wo) {
                C0662wo c0662wo = (C0662wo) i7;
                if (c0662wo.c == ShapeTrimPath$Type.b) {
                    ((ArrayList) this.g.c).add(c0662wo);
                    c0662wo.d(this);
                } else if (!(i7 instanceof Zj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((Zj) i7);
                }
            } else if (!(i7 instanceof Zj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((Zj) i7);
            }
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        if (colorFilter == Ef.K) {
            this.e.j(c0667x1);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        Fg.f(ud, i, arrayList, ud2, this);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0099ci
    public final Path h() {
        boolean z = this.f;
        Path path = this.a;
        Jl jl = this.e;
        if (z && jl.e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) jl.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.e(path);
        this.f = true;
        return path;
    }
}
