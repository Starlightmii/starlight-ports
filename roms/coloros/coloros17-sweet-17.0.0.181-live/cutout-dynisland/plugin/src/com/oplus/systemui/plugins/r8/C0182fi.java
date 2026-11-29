package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0182fi extends Yd {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public C0154ei m;

    public C0182fi(ArrayList arrayList) {
        super(arrayList);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object f(Xd xd, float f) {
        float f2;
        C0154ei c0154ei = (C0154ei) xd;
        Path path = c0154ei.q;
        if (path == null) {
            return (PointF) xd.b;
        }
        C0667x1 c0667x1 = this.e;
        if (c0667x1 != null) {
            f2 = f;
            PointF pointF = (PointF) c0667x1.p(c0154ei.g, c0154ei.h.floatValue(), (PointF) c0154ei.b, (PointF) c0154ei.c, d(), f2, this.d);
            if (pointF != null) {
                return pointF;
            }
        } else {
            f2 = f;
        }
        C0154ei c0154ei2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (c0154ei2 != c0154ei) {
            pathMeasure.setPath(path, false);
            this.m = c0154ei;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        PointF pointF2 = this.i;
        pointF2.set(fArr[0], fArr[1]);
        if (f3 < 0.0f) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f4 = f3 - length;
            pointF2.offset(fArr2[0] * f4, fArr2[1] * f4);
        }
        return pointF2;
    }
}
