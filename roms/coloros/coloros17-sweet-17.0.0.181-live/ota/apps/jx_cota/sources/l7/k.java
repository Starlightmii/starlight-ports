package l7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f7025i;
    public final float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PathMeasure f7026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f7027l;

    public k(ArrayList arrayList) {
        super(arrayList);
        this.f7025i = new PointF();
        this.j = new float[2];
        this.f7026k = new PathMeasure();
    }

    @Override // l7.c
    public final Object g(v7.a aVar, float f2) {
        float f10;
        j jVar = (j) aVar;
        Path path = jVar.f7023q;
        if (path == null) {
            return (PointF) aVar.f9858b;
        }
        q8.b bVar = this.f7010e;
        if (bVar != null) {
            f10 = f2;
            PointF pointF = (PointF) bVar.m(jVar.f9862g, jVar.f9863h.floatValue(), (PointF) jVar.f9858b, (PointF) jVar.f9859c, e(), f10, this.d);
            if (pointF != null) {
                return pointF;
            }
        } else {
            f10 = f2;
        }
        j jVar2 = this.f7027l;
        PathMeasure pathMeasure = this.f7026k;
        if (jVar2 != jVar) {
            pathMeasure.setPath(path, false);
            this.f7027l = jVar;
        }
        float length = pathMeasure.getLength() * f10;
        float[] fArr = this.j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f7025i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
