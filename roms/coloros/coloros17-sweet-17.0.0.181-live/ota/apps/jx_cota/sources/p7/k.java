package p7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f8263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8264c;

    public k(PointF pointF, boolean z10, List list) {
        this.f8263b = pointF;
        this.f8264c = z10;
        this.f8262a = new ArrayList(list);
    }

    public final void a(float f2, float f10) {
        if (this.f8263b == null) {
            this.f8263b = new PointF();
        }
        this.f8263b.set(f2, f10);
    }

    public final String toString() {
        return "ShapeData{numCurves=" + this.f8262a.size() + "closed=" + this.f8264c + '}';
    }

    public k() {
        this.f8262a = new ArrayList();
    }
}
