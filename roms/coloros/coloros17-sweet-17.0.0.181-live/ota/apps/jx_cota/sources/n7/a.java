package n7;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f7313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f7314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f7315c;

    public a() {
        this.f7313a = new PointF();
        this.f7314b = new PointF();
        this.f7315c = new PointF();
    }

    public final String toString() {
        PointF pointF = this.f7315c;
        Float fValueOf = Float.valueOf(pointF.x);
        Float fValueOf2 = Float.valueOf(pointF.y);
        PointF pointF2 = this.f7313a;
        Float fValueOf3 = Float.valueOf(pointF2.x);
        Float fValueOf4 = Float.valueOf(pointF2.y);
        PointF pointF3 = this.f7314b;
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", fValueOf, fValueOf2, fValueOf3, fValueOf4, Float.valueOf(pointF3.x), Float.valueOf(pointF3.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f7313a = pointF;
        this.f7314b = pointF2;
        this.f7315c = pointF3;
    }
}
