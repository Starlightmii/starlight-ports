package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O6 extends Yd {
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O6(List list, int i) {
        super(list);
        this.i = i;
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object f(Xd xd, float f) {
        Object obj;
        switch (this.i) {
            case 0:
                return Integer.valueOf(k(xd, f));
            case 1:
                return Integer.valueOf(k(xd, f));
            default:
                C0667x1 c0667x1 = this.e;
                Object obj2 = xd.b;
                if (c0667x1 == null) {
                    return (f != 1.0f || (obj = xd.c) == null) ? (Y8) obj2 : (Y8) obj;
                }
                Float f2 = xd.h;
                float fFloatValue = f2 == null ? Float.MAX_VALUE : f2.floatValue();
                Y8 y8 = (Y8) obj2;
                Object obj3 = xd.c;
                return (Y8) c0667x1.p(xd.g, fFloatValue, y8, obj3 == null ? y8 : (Y8) obj3, f, c(), this.d);
        }
    }

    public int k(Xd xd, float f) {
        Float f2;
        float f3;
        switch (this.i) {
            case 0:
                if (xd.b == null || xd.c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                C0667x1 c0667x1 = this.e;
                Object obj = xd.b;
                if (c0667x1 != null && (f2 = xd.h) != null) {
                    Integer num = (Integer) c0667x1.p(xd.g, f2.floatValue(), (Integer) obj, (Integer) xd.c, f, d(), this.d);
                    if (num != null) {
                        return num.intValue();
                    }
                }
                return AbstractC0324kl.p(Fg.b(f, 0.0f, 1.0f), ((Integer) obj).intValue(), ((Integer) xd.c).intValue());
            default:
                if (xd.b == null || xd.c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                C0667x1 c0667x2 = this.e;
                Object obj2 = xd.b;
                if (c0667x2 != null) {
                    f3 = f;
                    Integer num2 = (Integer) c0667x2.p(xd.g, xd.h.floatValue(), (Integer) obj2, (Integer) xd.c, f, d(), this.d);
                    if (num2 != null) {
                        return num2.intValue();
                    }
                } else {
                    f3 = f;
                }
                if (xd.k == 784923401) {
                    xd.k = ((Integer) obj2).intValue();
                }
                int i = xd.k;
                if (xd.l == 784923401) {
                    xd.l = ((Integer) xd.c).intValue();
                }
                int i2 = xd.l;
                PointF pointF = Fg.a;
                return (int) (((i2 - i) * f3) + i);
        }
    }
}
