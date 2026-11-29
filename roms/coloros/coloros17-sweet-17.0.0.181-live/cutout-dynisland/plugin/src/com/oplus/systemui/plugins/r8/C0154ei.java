package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0154ei extends Xd {
    public Path q;
    public final Xd r;

    public C0154ei(C0346lf c0346lf, Xd xd) {
        super(c0346lf, (PointF) xd.b, (PointF) xd.c, xd.d, xd.e, xd.f, xd.g, xd.h);
        this.r = xd;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.c;
        Object obj3 = this.b;
        boolean z = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.c) == null || z) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        Xd xd = this.r;
        PointF pointF3 = xd.o;
        PointF pointF4 = xd.p;
        com.heytap.log.core.a aVar = AbstractC0579tp.a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        }
        this.q = path;
    }
}
