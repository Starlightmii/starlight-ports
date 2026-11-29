package c4;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2681a;

    public c(float f2) {
        this.f2681a = f2;
    }

    @Override // c4.f
    public final float a() {
        return 0.01f;
    }

    @Override // c4.f
    public final float b() {
        return this.f2681a;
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
        this.f2681a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f2681a, ((c) obj).f2681a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.01f, 0.01f) == 0 && Float.compare(0.45f, 0.45f) == 0 && Float.compare(0.7f, 0.7f) == 0 && Float.compare(0.5f, 0.5f) == 0;
    }

    @Override // c4.f
    public final float f() {
        return 0.5f;
    }

    @Override // c4.f
    public final float g() {
        return 0.7f;
    }

    public final int hashCode() {
        return Float.hashCode(0.5f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.f2681a) * 31, 31, 0.0f), 31, 0.01f), 31, 0.45f), 31, 0.7f);
    }

    public final String toString() {
        return "DeformParamsMid(mMaxDragDistance=" + this.f2681a + ", mDragScaleBounce=0.0, mDragScaleResponse=0.01, mHandUpScaleBounceMin=0.45, mHandUpScaleBounceMax=0.7, mHandUpScaleResponse=0.5)";
    }
}
