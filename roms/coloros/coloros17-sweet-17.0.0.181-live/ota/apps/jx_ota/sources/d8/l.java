package d8;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m8.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f8509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m8.b f8510r;

    public l(com.oplus.anim.a aVar, m8.b bVar) {
        super(aVar, (PointF) bVar.f11545b, (PointF) bVar.c, bVar.d, bVar.f11546e, bVar.f11547f, bVar.f11548g, bVar.f11549h);
        this.f8510r = bVar;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.c;
        Object obj3 = this.f11545b;
        boolean z10 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.c) == null || z10) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        m8.b bVar = this.f8510r;
        PointF pointF3 = bVar.f11556o;
        PointF pointF4 = bVar.f11557p;
        a8.b bVar2 = l8.f.f11410a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f3 = pointF3.x + pointF.x;
            float f10 = pointF.y + pointF3.y;
            float f11 = pointF2.x;
            float f12 = f11 + pointF4.x;
            float f13 = pointF2.y;
            path.cubicTo(f3, f10, f12, f13 + pointF4.y, f11, f13);
        }
        this.f8509q = path;
    }
}
