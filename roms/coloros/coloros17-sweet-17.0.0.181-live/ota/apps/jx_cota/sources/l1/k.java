package l1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f6921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6922c;

    public k(PointF pointF, boolean z10, List list) {
        this.f6921b = pointF;
        this.f6922c = z10;
        this.f6920a = new ArrayList(list);
    }

    public final void a(float f2, float f10) {
        if (this.f6921b == null) {
            this.f6921b = new PointF();
        }
        this.f6921b.set(f2, f10);
    }

    public final String toString() {
        return "ShapeData{numCurves=" + this.f6920a.size() + "closed=" + this.f6922c + '}';
    }

    public k() {
        this.f6920a = new ArrayList();
    }
}
