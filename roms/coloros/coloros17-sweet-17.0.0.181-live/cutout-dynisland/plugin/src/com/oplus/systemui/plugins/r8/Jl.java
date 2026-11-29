package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Jl extends V2 {
    public final Dl i;
    public final Path j;
    public Path k;
    public Path l;
    public ArrayList m;

    public Jl(List list) {
        super(list);
        this.i = new Dl();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object f(Xd xd, float f) {
        Dl dl;
        int i;
        int i2;
        int i3;
        Dl dl2 = (Dl) xd.b;
        Dl dl3 = (Dl) xd.c;
        Dl dl4 = dl3 == null ? dl2 : dl3;
        Dl dl5 = this.i;
        if (dl5.b == null) {
            dl5.b = new PointF();
        }
        boolean z = true;
        dl5.c = dl2.c || dl4.c;
        ArrayList arrayList = dl2.a;
        int size = arrayList.size();
        int size2 = dl4.a.size();
        ArrayList arrayList2 = dl4.a;
        if (size != size2) {
            AbstractC0068bf.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = dl5.a;
        if (arrayList3.size() < iMin) {
            for (int size3 = arrayList3.size(); size3 < iMin; size3++) {
                arrayList3.add(new C0256i8());
            }
        } else if (arrayList3.size() > iMin) {
            for (int size4 = arrayList3.size() - 1; size4 >= iMin; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = dl2.b;
        PointF pointF2 = dl4.b;
        dl5.a(Fg.e(pointF.x, pointF2.x, f), Fg.e(pointF.y, pointF2.y, f));
        int size5 = arrayList3.size() - 1;
        while (size5 >= 0) {
            C0256i8 c0256i8 = (C0256i8) arrayList.get(size5);
            C0256i8 c0256i9 = (C0256i8) arrayList2.get(size5);
            PointF pointF3 = c0256i8.a;
            PointF pointF4 = c0256i9.a;
            boolean z2 = z;
            Dl dl6 = dl5;
            ((C0256i8) arrayList3.get(size5)).a.set(Fg.e(pointF3.x, pointF4.x, f), Fg.e(pointF3.y, pointF4.y, f));
            C0256i8 c0256i10 = (C0256i8) arrayList3.get(size5);
            PointF pointF5 = c0256i8.b;
            float f2 = pointF5.x;
            PointF pointF6 = c0256i9.b;
            c0256i10.b.set(Fg.e(f2, pointF6.x, f), Fg.e(pointF5.y, pointF6.y, f));
            C0256i8 c0256i11 = (C0256i8) arrayList3.get(size5);
            PointF pointF7 = c0256i8.c;
            float f3 = pointF7.x;
            PointF pointF8 = c0256i9.c;
            c0256i11.c.set(Fg.e(f3, pointF8.x, f), Fg.e(pointF7.y, pointF8.y, f));
            size5--;
            z = z2;
            dl5 = dl6;
        }
        Dl dl7 = dl5;
        boolean z3 = z;
        ArrayList arrayList4 = this.m;
        if (arrayList4 != null) {
            int size6 = arrayList4.size() - 1;
            dl = dl7;
            while (size6 >= 0) {
                Zj zj = (Zj) this.m.get(size6);
                zj.getClass();
                ArrayList arrayList5 = dl.a;
                if (arrayList5.size() <= 2) {
                    i = size6;
                } else {
                    float fFloatValue = ((Float) zj.b.e()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i = size6;
                    } else {
                        boolean z4 = dl.c;
                        int size7 = arrayList5.size() - 1;
                        int i4 = 0;
                        while (size7 >= 0) {
                            C0256i8 c0256i12 = (C0256i8) arrayList5.get(size7);
                            C0256i8 c0256i13 = (C0256i8) arrayList5.get(Zj.d(size7 - 1, arrayList5.size()));
                            PointF pointF9 = (size7 != 0 || z4) ? c0256i13.c : dl.b;
                            int i5 = size6;
                            i4 = (((size7 != 0 || z4) ? c0256i13.b : pointF9).equals(pointF9) && c0256i12.a.equals(pointF9) && !((dl.c || (size7 != 0 && size7 != arrayList5.size() + (-1))) ? false : z3)) ? i4 + 2 : i4 + 1;
                            size7--;
                            size6 = i5;
                        }
                        i = size6;
                        Dl dl8 = zj.c;
                        if (dl8 == null || dl8.a.size() != i4) {
                            ArrayList arrayList6 = new ArrayList(i4);
                            for (int i6 = 0; i6 < i4; i6++) {
                                arrayList6.add(new C0256i8());
                            }
                            i2 = 0;
                            zj.c = new Dl(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i2 = 0;
                        }
                        Dl dl9 = zj.c;
                        dl9.c = z4;
                        PointF pointF10 = dl.b;
                        dl9.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = dl9.a;
                        boolean z5 = dl.c;
                        int i7 = i2;
                        int i8 = i7;
                        while (i7 < arrayList5.size()) {
                            C0256i8 c0256i14 = (C0256i8) arrayList5.get(i7);
                            C0256i8 c0256i15 = (C0256i8) arrayList5.get(Zj.d(i7 - 1, arrayList5.size()));
                            C0256i8 c0256i16 = (C0256i8) arrayList5.get(Zj.d(i7 - 2, arrayList5.size()));
                            PointF pointF11 = (i7 != 0 || z5) ? c0256i15.c : dl.b;
                            PointF pointF12 = (i7 != 0 || z5) ? c0256i15.b : pointF11;
                            float f4 = fFloatValue;
                            PointF pointF13 = c0256i14.a;
                            PointF pointF14 = c0256i16.c;
                            boolean z6 = z5;
                            boolean z7 = (dl.c || !(i7 == 0 || i7 == arrayList5.size() + (-1))) ? false : z3;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z7) {
                                float f5 = pointF11.x;
                                float f6 = f5 - pointF14.x;
                                float f7 = pointF11.y;
                                float f8 = f7 - pointF14.y;
                                PointF pointF15 = c0256i14.c;
                                float f9 = pointF15.x - f5;
                                float f10 = pointF15.y - f7;
                                float fHypot = (float) Math.hypot(f6, f8);
                                float fHypot2 = (float) Math.hypot(f9, f10);
                                float fMin = Math.min(f4 / fHypot, 0.5f);
                                float fMin2 = Math.min(f4 / fHypot2, 0.5f);
                                float f11 = pointF11.x;
                                float fA = com.heytap.log.a.a(pointF14.x, f11, fMin, f11);
                                float f12 = pointF11.y;
                                float fA2 = com.heytap.log.a.a(pointF14.y, f12, fMin, f12);
                                float fA3 = com.heytap.log.a.a(pointF15.x, f11, fMin2, f11);
                                float fA4 = com.heytap.log.a.a(pointF15.y, f12, fMin2, f12);
                                float f13 = fA - ((fA - f11) * 0.5519f);
                                float f14 = fA2 - ((fA2 - f12) * 0.5519f);
                                float f15 = fA3 - ((fA3 - f11) * 0.5519f);
                                float f16 = fA4 - ((fA4 - f12) * 0.5519f);
                                C0256i8 c0256i17 = (C0256i8) arrayList7.get(Zj.d(i8 - 1, arrayList7.size()));
                                C0256i8 c0256i18 = (C0256i8) arrayList7.get(i8);
                                i3 = i7;
                                c0256i17.b.set(fA, fA2);
                                c0256i17.c.set(fA, fA2);
                                if (i3 == 0) {
                                    dl9.a(fA, fA2);
                                }
                                c0256i18.a.set(f13, f14);
                                C0256i8 c0256i19 = (C0256i8) arrayList7.get(i8 + 1);
                                c0256i18.b.set(f15, f16);
                                c0256i18.c.set(fA3, fA4);
                                c0256i19.a.set(fA3, fA4);
                                i8 += 2;
                            } else {
                                i3 = i7;
                                C0256i8 c0256i20 = (C0256i8) arrayList7.get(Zj.d(i8 - 1, arrayList7.size()));
                                C0256i8 c0256i21 = (C0256i8) arrayList7.get(i8);
                                PointF pointF16 = c0256i15.b;
                                c0256i20.b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = c0256i15.c;
                                c0256i20.c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = c0256i14.a;
                                c0256i21.a.set(pointF18.x, pointF18.y);
                                i8++;
                            }
                            i7 = i3 + 1;
                            arrayList5 = arrayList5;
                            fFloatValue = f4;
                            z5 = z6;
                            dl = dl;
                            dl2 = dl2;
                        }
                        dl = dl9;
                    }
                }
                size6 = i - 1;
                dl2 = dl2;
            }
        } else {
            dl = dl7;
        }
        Dl dl10 = dl2;
        Path path = this.j;
        Fg.d(dl, path);
        if (this.e == null) {
            return path;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        Fg.d(dl10, this.k);
        if (dl3 != null) {
            Fg.d(dl3, this.l);
        }
        C0667x1 c0667x1 = this.e;
        float fFloatValue2 = xd.h.floatValue();
        Path path2 = this.k;
        return (Path) c0667x1.p(xd.g, fFloatValue2, path2, dl3 == null ? path2 : this.l, f, d(), this.d);
    }
}
