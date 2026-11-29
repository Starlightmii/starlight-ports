package f1;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8788b;
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8790f;

    public a(float f3, float f10, float f11, float f12, float f13, float f14) {
        this.f8787a = f3;
        this.f8788b = f10;
        this.c = f11;
        this.d = f12;
        this.f8789e = f13;
        this.f8790f = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f8787a, aVar.f8787a) == 0 && Float.compare(this.f8788b, aVar.f8788b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f8789e, aVar.f8789e) == 0 && Float.compare(this.f8790f, aVar.f8790f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + e.b(e.b(e.b(e.b(e.b(e.b(Float.hashCode(this.f8787a) * 31, 31, this.f8788b), 31, this.c), 31, this.d), 31, this.f8789e), 31, this.f8790f), 31, 0.0f);
    }

    public final String toString() {
        return "BezierGravityPathGeometry(ax=" + this.f8787a + ", ay=" + this.f8788b + ", p1x=" + this.c + ", p1y=" + this.d + ", p2x=" + this.f8789e + ", p2y=" + this.f8790f + ", bx=0.0, by=0.0)";
    }
}
