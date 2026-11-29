package z5;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11070b;

    public a(float f2, float f10) {
        this.f11069a = f2;
        this.f11070b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f11069a, aVar.f11069a) == 0 && Float.compare(this.f11070b, aVar.f11070b) == 0 && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + okio.a.d(Float.hashCode(this.f11069a) * 31, 31, this.f11070b);
    }

    public final String toString() {
        return "SpringData(bounce=" + this.f11069a + ", response=" + this.f11070b + ", velocity=0.0)";
    }
}
