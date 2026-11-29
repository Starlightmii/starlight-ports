package d8;

import android.graphics.Path;
import android.graphics.PointF;
import c8.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h8.k f8515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f8516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f8517k;

    public n(List list) {
        super(list);
        this.f8515i = new h8.k();
        this.f8516j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0308  */
    /* JADX WARN: Code duplicated, block: B:34:0x0142  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v9, types: [int] */
    /* JADX WARN: Type inference failed for: r11v10, types: [int] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [int] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.ArrayList, java.util.List] */
    @Override // d8.e
    public final Object g(m8.b bVar, float f3) {
        int i9;
        int i10;
        int i11;
        int i12;
        h8.k kVar;
        ?? r10;
        int i13;
        n nVar = this;
        h8.k kVar2 = (h8.k) bVar.f11545b;
        h8.k kVar3 = (h8.k) bVar.c;
        h8.k kVar4 = nVar.f8515i;
        if (kVar4.f9549b == null) {
            kVar4.f9549b = new PointF();
        }
        int i14 = 1;
        boolean z10 = false;
        kVar4.c = kVar2.c || kVar3.c;
        ArrayList arrayList = kVar2.f9548a;
        int size = arrayList.size();
        int size2 = kVar3.f9548a.size();
        ArrayList arrayList2 = kVar3.f9548a;
        if (size != size2) {
            l8.c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = kVar4.f9548a;
        if (arrayList3.size() < iMin) {
            for (int size3 = arrayList3.size(); size3 < iMin; size3++) {
                arrayList3.add(new f8.a());
            }
        } else if (arrayList3.size() > iMin) {
            for (int size4 = arrayList3.size() - 1; size4 >= iMin; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = kVar2.f9549b;
        PointF pointF2 = kVar3.f9549b;
        kVar4.a(l8.e.d(pointF.x, pointF2.x, f3), l8.e.d(pointF.y, pointF2.y, f3));
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            f8.a aVar = (f8.a) arrayList.get(size5);
            f8.a aVar2 = (f8.a) arrayList2.get(size5);
            PointF pointF3 = aVar.f8862a;
            PointF pointF4 = aVar2.f8862a;
            ((f8.a) arrayList3.get(size5)).f8862a.set(l8.e.d(pointF3.x, pointF4.x, f3), l8.e.d(pointF3.y, pointF4.y, f3));
            f8.a aVar3 = (f8.a) arrayList3.get(size5);
            PointF pointF5 = aVar.f8863b;
            float f10 = pointF5.x;
            PointF pointF6 = aVar2.f8863b;
            aVar3.f8863b.set(l8.e.d(f10, pointF6.x, f3), l8.e.d(pointF5.y, pointF6.y, f3));
            f8.a aVar4 = (f8.a) arrayList3.get(size5);
            PointF pointF7 = aVar.c;
            float f11 = pointF7.x;
            PointF pointF8 = aVar2.c;
            aVar4.c.set(l8.e.d(f11, pointF8.x, f3), l8.e.d(pointF7.y, pointF8.y, f3));
        }
        ArrayList arrayList4 = nVar.f8517k;
        if (arrayList4 != null) {
            int size6 = arrayList4.size() - 1;
            while (size6 >= 0) {
                s sVar = (s) nVar.f8517k.get(size6);
                sVar.getClass();
                ArrayList arrayList5 = kVar4.f9548a;
                if (arrayList5.size() <= 2) {
                    i9 = size6;
                    i10 = i14;
                } else {
                    float fFloatValue = ((Float) sVar.f2867b.f()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i9 = size6;
                        i10 = i14;
                    } else {
                        boolean z11 = kVar4.c;
                        int size7 = arrayList5.size() - i14;
                        ?? r11 = z10;
                        while (size7 >= 0) {
                            f8.a aVar5 = (f8.a) arrayList5.get(size7);
                            f8.a aVar6 = (f8.a) arrayList5.get(s.d(size7 - 1, arrayList5.size()));
                            PointF pointF9 = (size7 != 0 || z11) ? aVar6.c : kVar4.f9549b;
                            int i15 = (((size7 != 0 || z11) ? aVar6.f8863b : pointF9).equals(pointF9) && aVar5.f8862a.equals(pointF9) && ((kVar4.c || size7 != 0 || size7 != arrayList5.size() - i14) ? z10 : i14) == 0) ? r11 + 2 : r11 + 1;
                            size7--;
                            r11 = i15;
                        }
                        h8.k kVar5 = sVar.c;
                        if (kVar5 == null || kVar5.f9548a.size() != r11) {
                            ArrayList arrayList6 = new ArrayList((int) r11);
                            for (?? r12 = z10; r12 < r11; r12++) {
                                arrayList6.add(new f8.a());
                            }
                            sVar.c = new h8.k(new PointF(0.0f, 0.0f), z10, arrayList6);
                        }
                        h8.k kVar6 = sVar.c;
                        kVar6.c = z11;
                        PointF pointF10 = kVar4.f9549b;
                        kVar6.a(pointF10.x, pointF10.y);
                        ?? r13 = kVar6.f9548a;
                        boolean z12 = kVar4.c;
                        boolean z13 = z10;
                        ?? r14 = z13;
                        ?? r6 = arrayList5;
                        ?? r15 = z13;
                        while (r15 < r6.size()) {
                            f8.a aVar7 = (f8.a) r6.get(r15);
                            f8.a aVar8 = (f8.a) r6.get(s.d(r15 - 1, r6.size()));
                            f8.a aVar9 = (f8.a) r6.get(s.d(r15 - 2, r6.size()));
                            PointF pointF11 = (r15 != 0 || z12) ? aVar8.c : kVar4.f9549b;
                            PointF pointF12 = (r15 != 0 || z12) ? aVar8.f8863b : pointF11;
                            PointF pointF13 = aVar7.f8862a;
                            PointF pointF14 = aVar9.c;
                            boolean z14 = z12;
                            if (kVar4.c || r15 != 0) {
                                i11 = 1;
                            } else {
                                i11 = 1;
                                boolean z15 = r15 == r6.size() + (-1);
                                if (pointF12.equals(pointF11) || !pointF13.equals(pointF11) || z15) {
                                    i12 = size6;
                                    kVar = kVar4;
                                    r10 = r15;
                                    f8.a aVar10 = (f8.a) r13.get(s.d(r14 - 1, r13.size()));
                                    f8.a aVar11 = (f8.a) r13.get(r14);
                                    PointF pointF15 = aVar8.f8863b;
                                    aVar10.f8863b.set(pointF15.x, pointF15.y);
                                    PointF pointF16 = aVar8.c;
                                    aVar10.c.set(pointF16.x, pointF16.y);
                                    PointF pointF17 = aVar7.f8862a;
                                    aVar11.f8862a.set(pointF17.x, pointF17.y);
                                    i13 = r14 + 1;
                                } else {
                                    float f12 = pointF11.x;
                                    float f13 = f12 - pointF14.x;
                                    float f14 = pointF11.y;
                                    float f15 = f14 - pointF14.y;
                                    PointF pointF18 = aVar7.c;
                                    float f16 = pointF18.x - f12;
                                    float f17 = pointF18.y - f14;
                                    double d = f13;
                                    i12 = size6;
                                    r10 = r15;
                                    float fHypot = (float) Math.hypot(d, f15);
                                    h8.k kVar7 = kVar4;
                                    float fHypot2 = (float) Math.hypot(f16, f17);
                                    float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                                    float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                                    float f18 = pointF11.x;
                                    float fA = androidx.view.e.a(pointF14.x, f18, fMin, f18);
                                    float f19 = pointF11.y;
                                    float fA2 = androidx.view.e.a(pointF14.y, f19, fMin, f19);
                                    float fA3 = androidx.view.e.a(pointF18.x, f18, fMin2, f18);
                                    float fA4 = androidx.view.e.a(pointF18.y, f19, fMin2, f19);
                                    float f20 = fA - ((fA - f18) * 0.5519f);
                                    float f21 = fA2 - ((fA2 - f19) * 0.5519f);
                                    float f22 = fA3 - ((fA3 - f18) * 0.5519f);
                                    float f23 = fA4 - ((fA4 - f19) * 0.5519f);
                                    f8.a aVar12 = (f8.a) r13.get(s.d(r14 - 1, r13.size()));
                                    f8.a aVar13 = (f8.a) r13.get(r14);
                                    kVar = kVar7;
                                    aVar12.f8863b.set(fA, fA2);
                                    aVar12.c.set(fA, fA2);
                                    if (r10 == 0) {
                                        kVar6.a(fA, fA2);
                                    }
                                    aVar13.f8862a.set(f20, f21);
                                    f8.a aVar14 = (f8.a) r13.get(r14 + 1);
                                    aVar13.f8863b.set(f22, f23);
                                    aVar13.c.set(fA3, fA4);
                                    aVar14.f8862a.set(fA3, fA4);
                                    i13 = r14 + 2;
                                }
                                z12 = z14;
                                i14 = i11;
                                r6 = r6;
                                size6 = i12;
                                kVar4 = kVar;
                                r15 = r10 + 1;
                                r14 = i13;
                            }
                            if (pointF12.equals(pointF11)) {
                                i12 = size6;
                                kVar = kVar4;
                                r10 = r15;
                                f8.a aVar15 = (f8.a) r13.get(s.d(r14 - 1, r13.size()));
                                f8.a aVar16 = (f8.a) r13.get(r14);
                                PointF pointF19 = aVar8.f8863b;
                                aVar15.f8863b.set(pointF19.x, pointF19.y);
                                PointF pointF110 = aVar8.c;
                                aVar15.c.set(pointF110.x, pointF110.y);
                                PointF pointF111 = aVar7.f8862a;
                                aVar16.f8862a.set(pointF111.x, pointF111.y);
                                i13 = r14 + 1;
                            } else {
                                i12 = size6;
                                kVar = kVar4;
                                r10 = r15;
                                f8.a aVar17 = (f8.a) r13.get(s.d(r14 - 1, r13.size()));
                                f8.a aVar18 = (f8.a) r13.get(r14);
                                PointF pointF112 = aVar8.f8863b;
                                aVar17.f8863b.set(pointF112.x, pointF112.y);
                                PointF pointF113 = aVar8.c;
                                aVar17.c.set(pointF113.x, pointF113.y);
                                PointF pointF114 = aVar7.f8862a;
                                aVar18.f8862a.set(pointF114.x, pointF114.y);
                                i13 = r14 + 1;
                            }
                            z12 = z14;
                            i14 = i11;
                            r6 = r6;
                            size6 = i12;
                            kVar4 = kVar;
                            r15 = r10 + 1;
                            r14 = i13;
                        }
                        i9 = size6;
                        i10 = i14;
                        kVar4 = kVar6;
                    }
                }
                size6 = i9 - 1;
                nVar = this;
                i14 = i10;
                z10 = false;
            }
        }
        Path path = this.f8516j;
        path.reset();
        PointF pointF20 = kVar4.f9549b;
        path.moveTo(pointF20.x, pointF20.y);
        PointF pointF21 = l8.e.f11409a;
        pointF21.set(pointF20.x, pointF20.y);
        int i16 = 0;
        while (true) {
            ArrayList arrayList7 = kVar4.f9548a;
            if (i16 >= arrayList7.size()) {
                break;
            }
            f8.a aVar19 = (f8.a) arrayList7.get(i16);
            PointF pointF22 = aVar19.f8862a;
            boolean zEquals = pointF22.equals(pointF21);
            PointF pointF23 = aVar19.f8863b;
            PointF pointF24 = aVar19.c;
            if (zEquals && pointF23.equals(pointF24)) {
                path.lineTo(pointF24.x, pointF24.y);
            } else {
                path.cubicTo(pointF22.x, pointF22.y, pointF23.x, pointF23.y, pointF24.x, pointF24.y);
            }
            pointF21.set(pointF24.x, pointF24.y);
            i16++;
        }
        if (kVar4.c) {
            path.close();
        }
        return path;
    }
}
