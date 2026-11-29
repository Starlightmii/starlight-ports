package c4;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2682a;

    public d(float f2) {
        this.f2682a = f2;
    }

    @Override // c4.f
    public final float a() {
        return 0.01f;
    }

    @Override // c4.f
    public final float b() {
        return this.f2682a;
    }

    @Override // c4.f
    public final float c() {
        return 0.45f;
    }

    @Override // c4.f
    public final float d() {
        return 0.0f;
    }

    @Override // c4.f
    public final void e(float f2) {
        this.f2682a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f2682a, ((d) obj).f2682a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.01f, 0.01f) == 0 && Float.compare(0.45f, 0.45f) == 0 && Float.compare(0.65f, 0.65f) == 0 && Float.compare(0.4f, 0.4f) == 0;
    }

    @Override // c4.f
    public final float f() {
        return 0.4f;
    }

    @Override // c4.f
    public final float g() {
        return 0.65f;
    }

    public final int hashCode() {
        return Float.hashCode(0.4f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.f2682a) * 31, 31, 0.0f), 31, 0.01f), 31, 0.45f), 31, 0.65f);
    }

    public final String toString() {
        return "DeformParamsMin(mMaxDragDistance=" + this.f2682a + ", mDragScaleBounce=0.0, mDragScaleResponse=0.01, mHandUpScaleBounceMin=0.45, mHandUpScaleBounceMax=0.65, mHandUpScaleResponse=0.4)";
    }
}
