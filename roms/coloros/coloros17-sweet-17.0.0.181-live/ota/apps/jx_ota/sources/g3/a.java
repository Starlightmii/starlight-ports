package g3;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9079b;
    public final float c;

    public a(float f3, float f10, float f11) {
        this.f9078a = f3;
        this.f9079b = f10;
        this.c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f9078a, aVar.f9078a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f9079b, aVar.f9079b) == 0 && Float.compare(this.c, aVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + e.b(e.b(Float.hashCode(this.f9078a) * 31, 31, 0.0f), 31, this.f9079b);
    }

    public final String toString() {
        return "BezierData(x1=" + this.f9078a + ", y1=0.0, x2=" + this.f9079b + ", y2=" + this.c + ')';
    }
}
