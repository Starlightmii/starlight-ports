package j1;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10337b;
    public final float c;
    public final float d;

    public r(float f3, float f10, float f11, boolean z10) {
        this.f10336a = f3;
        this.f10337b = z10;
        this.c = f10;
        this.d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f10336a, rVar.f10336a) == 0 && this.f10337b == rVar.f10337b && Float.compare(this.c, rVar.c) == 0 && Float.compare(this.d, rVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + androidx.view.e.b((Boolean.hashCode(this.f10337b) + (Float.hashCode(this.f10336a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "UniformScaleBreakdown(areaScale=" + this.f10336a + ", arChannelActive=" + this.f10337b + ", arScale=" + this.c + ", blendedScale=" + this.d + ')';
    }
}
