package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150ee {
    public final List a;
    public final C0346lf b;
    public final String c;
    public final long d;
    public final Layer$LayerType e;
    public final long f;
    public final String g;
    public final List h;
    public final K0 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final E0 q;
    public final R7 r;
    public final F0 s;
    public final List t;
    public final Layer$MatteType u;
    public final boolean v;
    public final Vg w;
    public final N6 x;
    public final LBlendMode y;

    public C0150ee(List list, C0346lf c0346lf, String str, long j, Layer$LayerType layer$LayerType, long j2, String str2, List list2, K0 k0, int i, int i2, int i3, float f, float f2, float f3, float f4, E0 e0, R7 r7, List list3, Layer$MatteType layer$MatteType, F0 f0, boolean z, Vg vg, N6 n6, LBlendMode lBlendMode) {
        this.a = list;
        this.b = c0346lf;
        this.c = str;
        this.d = j;
        this.e = layer$LayerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = k0;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = e0;
        this.r = r7;
        this.t = list3;
        this.u = layer$MatteType;
        this.s = f0;
        this.v = z;
        this.w = vg;
        this.x = n6;
        this.y = lBlendMode;
    }

    public final String a(String str) {
        int i;
        StringBuilder sbM = com.heytap.log.a.m(str);
        sbM.append(this.c);
        sbM.append("\n");
        C0346lf c0346lf = this.b;
        C0150ee c0150ee = (C0150ee) c0346lf.i.b(this.f);
        if (c0150ee != null) {
            sbM.append("\t\tParents: ");
            sbM.append(c0150ee.c);
            for (C0150ee c0150ee2 = (C0150ee) c0346lf.i.b(c0150ee.f); c0150ee2 != null; c0150ee2 = (C0150ee) c0346lf.i.b(c0150ee2.f)) {
                sbM.append("->");
                sbM.append(c0150ee2.c);
            }
            sbM.append(str);
            sbM.append("\n");
        }
        List list = this.h;
        if (!list.isEmpty()) {
            sbM.append(str);
            sbM.append("\tMasks: ");
            sbM.append(list.size());
            sbM.append("\n");
        }
        int i2 = this.j;
        if (i2 != 0 && (i = this.k) != 0) {
            sbM.append(str);
            sbM.append("\tBackground: ");
            sbM.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.l)));
        }
        List list2 = this.a;
        if (!list2.isEmpty()) {
            sbM.append(str);
            sbM.append("\tShapes:\n");
            for (Object obj : list2) {
                sbM.append(str);
                sbM.append("\t\t");
                sbM.append(obj);
                sbM.append("\n");
            }
        }
        return sbM.toString();
    }

    public final String toString() {
        return a("");
    }
}
