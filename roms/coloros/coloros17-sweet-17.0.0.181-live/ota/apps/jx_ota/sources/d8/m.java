package d8;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f8511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f8512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PathMeasure f8513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f8514l;

    public m(ArrayList arrayList) {
        super(arrayList);
        this.f8511i = new PointF();
        this.f8512j = new float[2];
        this.f8513k = new PathMeasure();
    }

    @Override // d8.e
    public final Object g(m8.b bVar, float f3) {
        l lVar = (l) bVar;
        Path path = lVar.f8509q;
        if (path == null) {
            return (PointF) bVar.f11545b;
        }
        com.oplus.drs.core.rt.c cVar = this.f8496e;
        if (cVar != null) {
            PointF pointF = (PointF) cVar.h(lVar.f11548g, lVar.f11549h.floatValue(), (PointF) lVar.f11545b, (PointF) lVar.c, e(), f3, this.d);
            if (pointF != null) {
                return pointF;
            }
        }
        l lVar2 = this.f8514l;
        PathMeasure pathMeasure = this.f8513k;
        if (lVar2 != lVar) {
            pathMeasure.setPath(path, false);
            this.f8514l = lVar;
        }
        float length = pathMeasure.getLength() * f3;
        float[] fArr = this.f8512j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f8511i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
