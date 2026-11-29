package l7;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import k7.q;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p7.k f7028i;
    public final Path j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f7029k;

    public l(List list) {
        super(list);
        this.f7028i = new p7.k();
        this.j = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v8, types: [int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [int] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList, java.util.List] */
    @Override // l7.c
    public final Object g(v7.a aVar, float f2) {
        float f10;
        int i7;
        p7.k kVar = (p7.k) aVar.f9858b;
        p7.k kVar2 = (p7.k) aVar.f9859c;
        p7.k kVar3 = this.f7028i;
        if (kVar3.f8263b == null) {
            kVar3.f8263b = new PointF();
        }
        int i10 = 1;
        boolean z10 = false;
        kVar3.f8264c = kVar.f8264c || kVar2.f8264c;
        ArrayList arrayList = kVar.f8262a;
        int size = arrayList.size();
        int size2 = kVar2.f8262a.size();
        ArrayList arrayList2 = kVar2.f8262a;
        if (size != size2) {
            u7.c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = kVar3.f8262a;
        if (arrayList3.size() < iMin) {
            for (int size3 = arrayList3.size(); size3 < iMin; size3++) {
                arrayList3.add(new n7.a());
            }
        } else if (arrayList3.size() > iMin) {
            for (int size4 = arrayList3.size() - 1; size4 >= iMin; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = kVar.f8263b;
        PointF pointF2 = kVar2.f8263b;
        kVar3.a(u7.e.d(pointF.x, pointF2.x, f2), u7.e.d(pointF.y, pointF2.y, f2));
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            n7.a aVar2 = (n7.a) arrayList.get(size5);
            n7.a aVar3 = (n7.a) arrayList2.get(size5);
            PointF pointF3 = aVar2.f7313a;
            PointF pointF4 = aVar3.f7313a;
            ((n7.a) arrayList3.get(size5)).f7313a.set(u7.e.d(pointF3.x, pointF4.x, f2), u7.e.d(pointF3.y, pointF4.y, f2));
            n7.a aVar4 = (n7.a) arrayList3.get(size5);
            PointF pointF5 = aVar2.f7314b;
            float f11 = pointF5.x;
            PointF pointF6 = aVar3.f7314b;
            aVar4.f7314b.set(u7.e.d(f11, pointF6.x, f2), u7.e.d(pointF5.y, pointF6.y, f2));
            n7.a aVar5 = (n7.a) arrayList3.get(size5);
            PointF pointF7 = aVar2.f7315c;
            float f12 = pointF7.x;
            PointF pointF8 = aVar3.f7315c;
            aVar5.f7315c.set(u7.e.d(f12, pointF8.x, f2), u7.e.d(pointF7.y, pointF8.y, f2));
        }
        ArrayList arrayList4 = this.f7029k;
        if (arrayList4 != null) {
            int size6 = arrayList4.size() - 1;
            while (size6 >= 0) {
                q qVar = (q) this.f7029k.get(size6);
                qVar.getClass();
                ArrayList arrayList5 = kVar3.f8262a;
                if (arrayList5.size() > 2) {
                    float fFloatValue = ((Float) qVar.f6713b.f()).floatValue();
                    if (fFloatValue != 0.0f) {
                        boolean z11 = kVar3.f8264c;
                        int size7 = arrayList5.size() - i10;
                        ?? r11 = z10;
                        while (size7 >= 0) {
                            n7.a aVar6 = (n7.a) arrayList5.get(size7);
                            n7.a aVar7 = (n7.a) arrayList5.get(q.d(size7 - 1, arrayList5.size()));
                            PointF pointF9 = (size7 != 0 || z11) ? aVar7.f7315c : kVar3.f8263b;
                            int i11 = (((size7 != 0 || z11) ? aVar7.f7314b : pointF9).equals(pointF9) && aVar6.f7313a.equals(pointF9) && ((kVar3.f8264c || size7 != 0 || size7 != arrayList5.size() - i10) ? z10 : i10) == 0) ? r11 + 2 : r11 + 1;
                            size7--;
                            r11 = i11;
                        }
                        p7.k kVar4 = qVar.f6714c;
                        if (kVar4 == null || kVar4.f8262a.size() != r11) {
                            ArrayList arrayList6 = new ArrayList((int) r11);
                            for (?? r12 = z10; r12 < r11; r12++) {
                                arrayList6.add(new n7.a());
                            }
                            qVar.f6714c = new p7.k(new PointF(0.0f, 0.0f), z10, arrayList6);
                        }
                        p7.k kVar5 = qVar.f6714c;
                        kVar5.f8264c = z11;
                        PointF pointF10 = kVar3.f8263b;
                        kVar5.a(pointF10.x, pointF10.y);
                        ?? r10 = kVar5.f8262a;
                        boolean z12 = kVar3.f8264c;
                        boolean z13 = z10;
                        ?? r13 = z13;
                        ?? r5 = arrayList5;
                        ?? r14 = z13;
                        while (r14 < r5.size()) {
                            n7.a aVar8 = (n7.a) r5.get(r14);
                            n7.a aVar9 = (n7.a) r5.get(q.d(r14 - 1, r5.size()));
                            n7.a aVar10 = (n7.a) r5.get(q.d(r14 - 2, r5.size()));
                            PointF pointF11 = (r14 != 0 || z12) ? aVar9.f7315c : kVar3.f8263b;
                            PointF pointF12 = (r14 != 0 || z12) ? aVar9.f7314b : pointF11;
                            PointF pointF13 = aVar8.f7313a;
                            PointF pointF14 = aVar10.f7315c;
                            int i12 = size6;
                            int i13 = (!kVar3.f8264c && r14 == 0 && r14 == r5.size() + (-1)) ? i10 : 0;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && i13 == 0) {
                                float f13 = pointF11.x;
                                float f14 = f13 - pointF14.x;
                                float f15 = pointF11.y;
                                float f16 = f15 - pointF14.y;
                                PointF pointF15 = aVar8.f7315c;
                                float f17 = pointF15.x - f13;
                                float f18 = pointF15.y - f15;
                                f10 = fFloatValue;
                                float fHypot = (float) Math.hypot(f14, f16);
                                float fHypot2 = (float) Math.hypot(f17, f18);
                                float fMin = Math.min(f10 / fHypot, 0.5f);
                                float fMin2 = Math.min(f10 / fHypot2, 0.5f);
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
                                n7.a aVar11 = (n7.a) r10.get(q.d(r13 - 1, r10.size()));
                                n7.a aVar12 = (n7.a) r10.get(r13);
                                aVar11.f7314b.set(fC, fC2);
                                aVar11.f7315c.set(fC, fC2);
                                if (r14 == 0) {
                                    kVar5.a(fC, fC2);
                                }
                                aVar12.f7313a.set(f21, f22);
                                n7.a aVar13 = (n7.a) r10.get(r13 + 1);
                                aVar12.f7314b.set(f23, f24);
                                aVar12.f7315c.set(fC3, fC4);
                                aVar13.f7313a.set(fC3, fC4);
                                i7 = r13 + 2;
                            } else {
                                f10 = fFloatValue;
                                n7.a aVar14 = (n7.a) r10.get(q.d(r13 - 1, r10.size()));
                                n7.a aVar15 = (n7.a) r10.get(r13);
                                PointF pointF16 = aVar9.f7314b;
                                aVar14.f7314b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = aVar9.f7315c;
                                aVar14.f7315c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = aVar8.f7313a;
                                aVar15.f7313a.set(pointF18.x, pointF18.y);
                                i7 = r13 + 1;
                            }
                            i10 = i10;
                            size6 = i12;
                            r5 = r5;
                            kVar3 = kVar3;
                            fFloatValue = f10;
                            z12 = z12;
                            r14++;
                            r13 = i7;
                        }
                        kVar3 = kVar5;
                    }
                }
                size6--;
                i10 = i10;
                z10 = false;
            }
        }
        Path path = this.j;
        path.reset();
        PointF pointF19 = kVar3.f8263b;
        path.moveTo(pointF19.x, pointF19.y);
        PointF pointF20 = u7.e.f9682a;
        pointF20.set(pointF19.x, pointF19.y);
        int i14 = 0;
        while (true) {
            ArrayList arrayList7 = kVar3.f8262a;
            if (i14 >= arrayList7.size()) {
                break;
            }
            n7.a aVar16 = (n7.a) arrayList7.get(i14);
            PointF pointF21 = aVar16.f7313a;
            boolean zEquals = pointF21.equals(pointF20);
            PointF pointF22 = aVar16.f7314b;
            PointF pointF23 = aVar16.f7315c;
            if (zEquals && pointF22.equals(pointF23)) {
                path.lineTo(pointF23.x, pointF23.y);
            } else {
                path.cubicTo(pointF21.x, pointF21.y, pointF22.x, pointF22.y, pointF23.x, pointF23.y);
            }
            pointF20.set(pointF23.x, pointF23.y);
            i14++;
        }
        if (kVar3.f8264c) {
            path.close();
        }
        return path;
    }
}
