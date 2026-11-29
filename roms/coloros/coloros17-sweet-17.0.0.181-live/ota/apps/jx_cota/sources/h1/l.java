package h1;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class l extends r1.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f6142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final r1.a f6143r;

    public l(com.airbnb.lottie.j jVar, r1.a aVar) {
        super(jVar, (PointF) aVar.f8478b, (PointF) aVar.f8479c, aVar.d, aVar.f8480e, aVar.f8481f, aVar.f8482g, aVar.f8483h);
        this.f6143r = aVar;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.f8479c;
        Object obj3 = this.f8478b;
        boolean z10 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.f8479c) == null || z10) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        r1.a aVar = this.f6143r;
        PointF pointF3 = aVar.f8489o;
        PointF pointF4 = aVar.f8490p;
        na.b bVar = q1.g.f8410a;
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
        this.f6142q = path;
    }
}
