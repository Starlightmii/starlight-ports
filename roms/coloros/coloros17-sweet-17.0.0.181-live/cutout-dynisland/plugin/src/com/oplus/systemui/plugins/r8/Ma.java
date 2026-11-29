package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Ma extends Yd {
    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object f(Xd xd, float f) {
        return Float.valueOf(l(xd, f));
    }

    public final float k() {
        return l(this.c.i(), c());
    }

    public final float l(Xd xd, float f) {
        float f2;
        if (xd.b == null || xd.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C0667x1 c0667x1 = this.e;
        Object obj = xd.b;
        if (c0667x1 != null) {
            Float f3 = (Float) xd.c;
            float fD = d();
            float f4 = this.d;
            f2 = f;
            Float f5 = (Float) c0667x1.p(xd.g, xd.h.floatValue(), (Float) obj, f3, f2, fD, f4);
            if (f5 != null) {
                return f5.floatValue();
            }
        } else {
            f2 = f;
        }
        if (xd.i == -3987645.8f) {
            xd.i = ((Float) obj).floatValue();
        }
        float f6 = xd.i;
        if (xd.j == -3987645.8f) {
            xd.j = ((Float) xd.c).floatValue();
        }
        return Fg.e(f6, xd.j, f2);
    }
}
