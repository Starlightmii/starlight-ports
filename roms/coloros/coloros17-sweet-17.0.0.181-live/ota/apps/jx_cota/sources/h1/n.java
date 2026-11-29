package h1;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l1.k f6147i;
    public final Path j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f6148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Path f6149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f6150m;

    public n(List list) {
        super(list);
        this.f6147i = new l1.k();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
    @Override // h1.d
    public final Object f(r1.a aVar, float f2) {
        l1.k kVar;
        int i7;
        int i10;
        int i11;
        l1.k kVar2 = (l1.k) aVar.f8478b;
        l1.k kVar3 = (l1.k) aVar.f8479c;
        l1.k kVar4 = kVar3 == null ? kVar2 : kVar3;
        l1.k kVar5 = this.f6147i;
        if (kVar5.f6921b == null) {
            kVar5.f6921b = new PointF();
        }
        boolean z10 = true;
        kVar5.f6922c = kVar2.f6922c || kVar4.f6922c;
        ArrayList arrayList = kVar2.f6920a;
        int size = arrayList.size();
        int size2 = kVar4.f6920a.size();
        ArrayList arrayList2 = kVar4.f6920a;
        if (size != size2) {
            q1.b.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = kVar5.f6920a;
        if (arrayList3.size() < iMin) {
            for (int size3 = arrayList3.size(); size3 < iMin; size3++) {
                arrayList3.add(new j1.a());
            }
        } else if (arrayList3.size() > iMin) {
            for (int size4 = arrayList3.size() - 1; size4 >= iMin; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = kVar2.f6921b;
        PointF pointF2 = kVar4.f6921b;
        kVar5.a(q1.f.e(pointF.x, pointF2.x, f2), q1.f.e(pointF.y, pointF2.y, f2));
        int size5 = arrayList3.size() - 1;
        while (size5 >= 0) {
            j1.a aVar2 = (j1.a) arrayList.get(size5);
            j1.a aVar3 = (j1.a) arrayList2.get(size5);
            PointF pointF3 = aVar2.f6411a;
            PointF pointF4 = aVar3.f6411a;
            boolean z11 = z10;
            l1.k kVar6 = kVar5;
            ((j1.a) arrayList3.get(size5)).f6411a.set(q1.f.e(pointF3.x, pointF4.x, f2), q1.f.e(pointF3.y, pointF4.y, f2));
            j1.a aVar4 = (j1.a) arrayList3.get(size5);
            PointF pointF5 = aVar2.f6412b;
            float f10 = pointF5.x;
            PointF pointF6 = aVar3.f6412b;
            aVar4.f6412b.set(q1.f.e(f10, pointF6.x, f2), q1.f.e(pointF5.y, pointF6.y, f2));
            j1.a aVar5 = (j1.a) arrayList3.get(size5);
            PointF pointF7 = aVar2.f6413c;
            float f11 = pointF7.x;
            PointF pointF8 = aVar3.f6413c;
            aVar5.f6413c.set(q1.f.e(f11, pointF8.x, f2), q1.f.e(pointF7.y, pointF8.y, f2));
            size5--;
            z10 = z11;
            kVar5 = kVar6;
        }
        l1.k kVar7 = kVar5;
        boolean z12 = z10;
        ArrayList arrayList4 = this.f6150m;
        if (arrayList4 != null) {
            int size6 = arrayList4.size() - 1;
            kVar = kVar7;
            while (size6 >= 0) {
                g1.r rVar = (g1.r) this.f6150m.get(size6);
                rVar.getClass();
                ArrayList arrayList5 = kVar.f6920a;
                if (arrayList5.size() <= 2) {
                    i7 = size6;
                } else {
                    float fFloatValue = ((Float) rVar.f5967b.e()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i7 = size6;
                    } else {
                        boolean z13 = kVar.f6922c;
                        int size7 = arrayList5.size() - 1;
                        int i12 = 0;
                        while (size7 >= 0) {
                            j1.a aVar6 = (j1.a) arrayList5.get(size7);
                            j1.a aVar7 = (j1.a) arrayList5.get(g1.r.d(size7 - 1, arrayList5.size()));
                            PointF pointF9 = (size7 != 0 || z13) ? aVar7.f6413c : kVar.f6921b;
                            int i13 = size6;
                            i12 = (((size7 != 0 || z13) ? aVar7.f6412b : pointF9).equals(pointF9) && aVar6.f6411a.equals(pointF9) && !((kVar.f6922c || (size7 != 0 && size7 != arrayList5.size() + (-1))) ? false : z12)) ? i12 + 2 : i12 + 1;
                            size7--;
                            size6 = i13;
                        }
                        i7 = size6;
                        l1.k kVar8 = rVar.f5968c;
                        if (kVar8 == null || kVar8.f6920a.size() != i12) {
                            ArrayList arrayList6 = new ArrayList(i12);
                            for (int i14 = 0; i14 < i12; i14++) {
                                arrayList6.add(new j1.a());
                            }
                            i10 = 0;
                            rVar.f5968c = new l1.k(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i10 = 0;
                        }
                        l1.k kVar9 = rVar.f5968c;
                        kVar9.f6922c = z13;
                        PointF pointF10 = kVar.f6921b;
                        kVar9.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = kVar9.f6920a;
                        boolean z14 = kVar.f6922c;
                        int i15 = i10;
                        int i16 = i15;
                        while (i15 < arrayList5.size()) {
                            j1.a aVar8 = (j1.a) arrayList5.get(i15);
                            j1.a aVar9 = (j1.a) arrayList5.get(g1.r.d(i15 - 1, arrayList5.size()));
                            j1.a aVar10 = (j1.a) arrayList5.get(g1.r.d(i15 - 2, arrayList5.size()));
                            PointF pointF11 = (i15 != 0 || z14) ? aVar9.f6413c : kVar.f6921b;
                            PointF pointF12 = (i15 != 0 || z14) ? aVar9.f6412b : pointF11;
                            float f12 = fFloatValue;
                            PointF pointF13 = aVar8.f6411a;
                            PointF pointF14 = aVar10.f6413c;
                            boolean z15 = z14;
                            boolean z16 = (kVar.f6922c || !(i15 == 0 || i15 == arrayList5.size() + (-1))) ? false : z12;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z16) {
                                float f13 = pointF11.x;
                                float f14 = f13 - pointF14.x;
                                float f15 = pointF11.y;
                                float f16 = f15 - pointF14.y;
                                PointF pointF15 = aVar8.f6413c;
                                float f17 = pointF15.x - f13;
                                float f18 = pointF15.y - f15;
                                float fHypot = (float) Math.hypot(f14, f16);
                                float fHypot2 = (float) Math.hypot(f17, f18);
                                float fMin = Math.min(f12 / fHypot, 0.5f);
                                float fMin2 = Math.min(f12 / fHypot2, 0.5f);
                                float f19 = pointF11.x;
                                float fC = okio.a.c(pointF14.x, f19, fMin, f19);
                                float f20 = pointF11.y;
                                float fC2 = okio.a.c(pointF14.y, f20, fMin, f20);
                                float fC3 = okio.a.c(pointF15.x, f19, fMin2, f19);
                                float fC4 = okio.a.c(pointF15.y, f20, fMin2, f20);
                                float f21 = fC - ((fC - f19) * 0.5519f);
                                float f22 = fC2 - ((fC2 - f20) * 0.5519f);
                                float f23 = fC3 - ((fC3 - f19) * 0.5519f);
                                float f24 = fC4 - ((fC4 - f20) * 0.5519f);
                                j1.a aVar11 = (j1.a) arrayList7.get(g1.r.d(i16 - 1, arrayList7.size()));
                                j1.a aVar12 = (j1.a) arrayList7.get(i16);
                                i11 = i15;
                                aVar11.f6412b.set(fC, fC2);
                                aVar11.f6413c.set(fC, fC2);
                                if (i11 == 0) {
                                    kVar9.a(fC, fC2);
                                }
                                aVar12.f6411a.set(f21, f22);
                                j1.a aVar13 = (j1.a) arrayList7.get(i16 + 1);
                                aVar12.f6412b.set(f23, f24);
                                aVar12.f6413c.set(fC3, fC4);
                                aVar13.f6411a.set(fC3, fC4);
                                i16 += 2;
                            } else {
                                i11 = i15;
                                j1.a aVar14 = (j1.a) arrayList7.get(g1.r.d(i16 - 1, arrayList7.size()));
                                j1.a aVar15 = (j1.a) arrayList7.get(i16);
                                PointF pointF16 = aVar9.f6412b;
                                aVar14.f6412b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = aVar9.f6413c;
                                aVar14.f6413c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = aVar8.f6411a;
                                aVar15.f6411a.set(pointF18.x, pointF18.y);
                                i16++;
                            }
                            i15 = i11 + 1;
                            arrayList5 = arrayList5;
                            fFloatValue = f12;
                            z14 = z15;
                            kVar = kVar;
                            kVar2 = kVar2;
                        }
                        kVar = kVar9;
                    }
                }
                size6 = i7 - 1;
                kVar2 = kVar2;
            }
        } else {
            kVar = kVar7;
        }
        l1.k kVar10 = kVar2;
        Path path = this.j;
        q1.f.d(kVar, path);
        if (this.f6126e == null) {
            return path;
        }
        if (this.f6148k == null) {
            this.f6148k = new Path();
            this.f6149l = new Path();
        }
        q1.f.d(kVar10, this.f6148k);
        if (kVar3 != null) {
            q1.f.d(kVar3, this.f6149l);
        }
        q8.b bVar = this.f6126e;
        float fFloatValue2 = aVar.f8483h.floatValue();
        Path path2 = this.f6148k;
        return (Path) bVar.m(aVar.f8482g, fFloatValue2, path2, kVar3 == null ? path2 : this.f6149l, f2, d(), this.d);
    }
}
