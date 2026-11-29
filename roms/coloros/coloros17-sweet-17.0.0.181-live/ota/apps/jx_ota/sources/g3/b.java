package g3;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9081b;

    public b(float f3, float f10) {
        this.f9080a = f3;
        this.f9081b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f9080a, bVar.f9080a) == 0 && Float.compare(this.f9081b, bVar.f9081b) == 0 && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + e.b(Float.hashCode(this.f9080a) * 31, 31, this.f9081b);
    }

    public final String toString() {
        return "SpringData(bounce=" + this.f9080a + ", response=" + this.f9081b + ", velocity=0.0)";
    }
}
