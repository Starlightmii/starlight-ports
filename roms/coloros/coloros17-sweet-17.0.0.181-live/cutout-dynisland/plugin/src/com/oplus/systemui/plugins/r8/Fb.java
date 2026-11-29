package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Fb extends Yd {
    public final /* synthetic */ int i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fb(List list, int i) {
        super(list);
        this.i = i;
        switch (i) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new C0407nk();
                break;
            default:
                int iMax = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Eb eb = (Eb) ((Xd) list.get(i2)).b;
                    if (eb != null) {
                        iMax = Math.max(iMax, eb.b.length);
                    }
                }
                this.j = new Eb(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object f(Xd xd, float f) {
        Object obj;
        float f2;
        switch (this.i) {
            case 0:
                Eb eb = (Eb) xd.b;
                Eb eb2 = (Eb) xd.c;
                Eb eb3 = (Eb) this.j;
                eb3.getClass();
                if (eb.equals(eb2) || f <= 0.0f) {
                    eb3.a(eb);
                } else if (f >= 1.0f) {
                    eb3.a(eb2);
                } else {
                    int[] iArr = eb.b;
                    int length = iArr.length;
                    int[] iArr2 = eb2.b;
                    if (length != iArr2.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr.length);
                        sb.append(" vs ");
                        throw new IllegalArgumentException(com.heytap.log.a.i(sb, iArr2.length, ")"));
                    }
                    int i = 0;
                    while (true) {
                        int length2 = iArr.length;
                        int[] iArr3 = eb3.b;
                        float[] fArr = eb3.a;
                        if (i < length2) {
                            fArr[i] = Fg.e(eb.a[i], eb2.a[i], f);
                            iArr3[i] = AbstractC0324kl.p(f, iArr[i], iArr2[i]);
                            i++;
                        } else {
                            for (int length3 = iArr.length; length3 < fArr.length; length3++) {
                                fArr[length3] = fArr[iArr.length - 1];
                                iArr3[length3] = iArr3[iArr.length - 1];
                            }
                        }
                    }
                }
                return eb3;
            case 1:
                return k(xd, f, f, f);
            default:
                Object obj2 = xd.b;
                if (obj2 == null || (obj = xd.c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                C0407nk c0407nk = (C0407nk) obj2;
                C0407nk c0407nk2 = (C0407nk) obj;
                C0667x1 c0667x1 = this.e;
                if (c0667x1 != null) {
                    f2 = f;
                    C0407nk c0407nk3 = (C0407nk) c0667x1.p(xd.g, xd.h.floatValue(), c0407nk, c0407nk2, f2, d(), this.d);
                    if (c0407nk3 != null) {
                        return c0407nk3;
                    }
                } else {
                    f2 = f;
                }
                float fE = Fg.e(c0407nk.a, c0407nk2.a, f2);
                float fE2 = Fg.e(c0407nk.b, c0407nk2.b, f2);
                C0407nk c0407nk4 = (C0407nk) this.j;
                c0407nk4.a = fE;
                c0407nk4.b = fE2;
                return c0407nk4;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public /* bridge */ /* synthetic */ Object g(Xd xd, float f, float f2, float f3) {
        switch (this.i) {
            case 1:
                return k(xd, f, f2, f3);
            default:
                return super.g(xd, f, f2, f3);
        }
    }

    public PointF k(Xd xd, float f, float f2, float f3) {
        Object obj;
        Object obj2 = xd.b;
        if (obj2 == null || (obj = xd.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        C0667x1 c0667x1 = this.e;
        if (c0667x1 != null) {
            PointF pointF3 = (PointF) c0667x1.p(xd.g, xd.h.floatValue(), pointF, pointF2, f, d(), this.d);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = (PointF) this.j;
        float f4 = pointF.x;
        float fA = com.heytap.log.a.a(pointF2.x, f4, f2, f4);
        float f5 = pointF.y;
        pointF4.set(fA, com.heytap.log.a.a(pointF2.y, f5, f3, f5));
        return pointF4;
    }
}
