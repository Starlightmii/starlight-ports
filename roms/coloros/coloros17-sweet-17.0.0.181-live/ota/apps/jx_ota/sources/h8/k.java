package h8;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f9549b;
    public boolean c;

    public k(PointF pointF, boolean z10, List list) {
        this.f9549b = pointF;
        this.c = z10;
        this.f9548a = new ArrayList(list);
    }

    public final void a(float f3, float f10) {
        if (this.f9549b == null) {
            this.f9549b = new PointF();
        }
        this.f9549b.set(f3, f10);
    }

    public final String toString() {
        return "ShapeData{numCurves=" + this.f9548a.size() + "closed=" + this.c + '}';
    }

    public k() {
        this.f9548a = new ArrayList();
    }
}
