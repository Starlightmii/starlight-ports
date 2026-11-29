package c4;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2680a;

    public b(float f2) {
        this.f2680a = f2;
    }

    @Override // c4.f
    public final float a() {
        return 0.01f;
    }

    @Override // c4.f
    public final float b() {
        return this.f2680a;
    }

    @Override // c4.f
    public final float c() {
        return 0.4f;
    }

    @Override // c4.f
    public final float d() {
        return 0.0f;
    }

    @Override // c4.f
    public final void e(float f2) {
        this.f2680a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Float.compare(this.f2680a, ((b) obj).f2680a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.01f, 0.01f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.6f, 0.6f) == 0 && Float.compare(0.5f, 0.5f) == 0;
    }

    @Override // c4.f
    public final float f() {
        return 0.5f;
    }

    @Override // c4.f
    public final float g() {
        return 0.6f;
    }

    public final int hashCode() {
        return Float.hashCode(0.5f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.f2680a) * 31, 31, 0.0f), 31, 0.01f), 31, 0.4f), 31, 0.6f);
    }

    public final String toString() {
        return "DeformParamsMax(mMaxDragDistance=" + this.f2680a + ", mDragScaleBounce=0.0, mDragScaleResponse=0.01, mHandUpScaleBounceMin=0.4, mHandUpScaleBounceMax=0.6, mHandUpScaleResponse=0.5)";
    }
}
