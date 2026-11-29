package l7;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class j extends v7.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f7023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final v7.a f7024r;

    public j(com.oplus.anim.a aVar, v7.a aVar2) {
        super(aVar, (PointF) aVar2.f9858b, (PointF) aVar2.f9859c, aVar2.d, aVar2.f9860e, aVar2.f9861f, aVar2.f9862g, aVar2.f9863h);
        this.f7024r = aVar2;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.f9859c;
        Object obj3 = this.f9858b;
        boolean z10 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.f9859c) == null || z10) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        v7.a aVar = this.f7024r;
        PointF pointF3 = aVar.f9869o;
        PointF pointF4 = aVar.f9870p;
        na.b bVar = u7.f.f9683a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f2 = pointF3.x + pointF.x;
            float f10 = pointF.y + pointF3.y;
            float f11 = pointF2.x;
            float f12 = f11 + pointF4.x;
            float f13 = pointF2.y;
            path.cubicTo(f2, f10, f12, f13 + pointF4.y, f11, f13);
        }
        this.f7023q = path;
    }
}
