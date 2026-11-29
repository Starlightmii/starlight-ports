package h1;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f6144i;
    public final float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PathMeasure f6145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f6146l;

    public m(ArrayList arrayList) {
        super(arrayList);
        this.f6144i = new PointF();
        this.j = new float[2];
        this.f6145k = new PathMeasure();
    }

    @Override // h1.d
    public final Object f(r1.a aVar, float f2) {
        float f10;
        l lVar = (l) aVar;
        Path path = lVar.f6142q;
        if (path == null) {
            return (PointF) aVar.f8478b;
        }
        q8.b bVar = this.f6126e;
        if (bVar != null) {
            f10 = f2;
            PointF pointF = (PointF) bVar.m(lVar.f8482g, lVar.f8483h.floatValue(), (PointF) lVar.f8478b, (PointF) lVar.f8479c, d(), f10, this.d);
            if (pointF != null) {
                return pointF;
            }
        } else {
            f10 = f2;
        }
        l lVar2 = this.f6146l;
        PathMeasure pathMeasure = this.f6145k;
        if (lVar2 != lVar) {
            pathMeasure.setPath(path, false);
            this.f6146l = lVar;
        }
        float length = pathMeasure.getLength() * f10;
        float[] fArr = this.j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f6144i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
