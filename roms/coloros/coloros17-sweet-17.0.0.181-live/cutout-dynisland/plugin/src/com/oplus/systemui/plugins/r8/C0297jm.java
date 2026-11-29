package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0297jm extends V2 {
    public final PointF i;
    public final PointF j;
    public final Ma k;
    public final Ma l;
    public C0667x1 m;
    public C0667x1 n;

    public C0297jm(Ma ma, Ma ma2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = ma;
        this.l = ma2;
        i(this.d);
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object e() {
        return k(0.0f);
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final /* bridge */ /* synthetic */ Object f(Xd xd, float f) {
        return k(f);
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final void i(float f) {
        Ma ma = this.k;
        ma.i(f);
        Ma ma2 = this.l;
        ma2.i(f);
        this.i.set(((Float) ma.e()).floatValue(), ((Float) ma2.e()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((R2) arrayList.get(i)).b();
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public final PointF k(float f) {
        float f2;
        Float f3;
        Float f4 = null;
        if (this.m != null) {
            Ma ma = this.k;
            Xd xdI = ma.c.i();
            if (xdI != null) {
                float fC = ma.c();
                Float f5 = xdI.h;
                C0667x1 c0667x1 = this.m;
                float f6 = xdI.g;
                f2 = f;
                f3 = (Float) c0667x1.p(f6, f5 == null ? f6 : f5.floatValue(), (Float) xdI.b, (Float) xdI.c, f, f, fC);
            } else {
                f2 = f;
                f3 = null;
            }
        } else {
            f2 = f;
            f3 = null;
        }
        if (this.n != null) {
            Ma ma2 = this.l;
            Xd xdI2 = ma2.c.i();
            if (xdI2 != null) {
                float fC2 = ma2.c();
                Float f7 = xdI2.h;
                C0667x1 c0667x2 = this.n;
                float f8 = xdI2.g;
                f4 = (Float) c0667x2.p(f8, f7 == null ? f8 : f7.floatValue(), (Float) xdI2.b, (Float) xdI2.c, f2, f2, fC2);
            }
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f3 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f3.floatValue(), 0.0f);
        }
        if (f4 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f4.floatValue());
        return pointF2;
    }
}
