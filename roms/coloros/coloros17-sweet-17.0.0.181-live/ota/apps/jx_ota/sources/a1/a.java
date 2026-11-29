package a1;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f36a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f37b;
    public final float c;
    public final long d;

    public a(float f3, float f10, float f11, long j2) {
        this.f36a = f3;
        this.f37b = f10;
        this.c = f11;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f36a, aVar.f36a) == 0 && Float.compare(this.f37b, aVar.f37b) == 0 && Float.compare(this.c, aVar.c) == 0 && this.d == aVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + e.b(e.b(Float.hashCode(this.f36a) * 31, 31, this.f37b), 31, this.c);
    }

    public final String toString() {
        return "Spring(response=" + this.f36a + ", bounce=" + this.f37b + ", minimumVisibleChange=" + this.c + ", blendDurationMs=" + this.d + ")";
    }
}
