package c4;

/* JADX INFO: loaded from: classes.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2686a = 0.15f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2687b;

    public l(float f2) {
        this.f2687b = f2;
    }

    @Override // c4.h
    public final float a() {
        return 0.5f;
    }

    @Override // c4.h
    public final void b(float f2) {
        this.f2686a = f2;
    }

    @Override // c4.h
    public final float c() {
        return 0.15f;
    }

    @Override // c4.h
    public final void d() {
        this.f2687b = 0.0f;
    }

    @Override // c4.h
    public final float e() {
        return 0.4f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f2686a, lVar.f2686a) == 0 && Float.compare(0.15f, 0.15f) == 0 && Float.compare(0.15f, 0.15f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.6f, 0.6f) == 0 && Float.compare(0.45f, 0.45f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(this.f2687b, lVar.f2687b) == 0;
    }

    @Override // c4.h
    public final float f() {
        return 0.6f;
    }

    @Override // c4.h
    public final float g() {
        return 0.15f;
    }

    @Override // c4.h
    public final float h() {
        return 0.2f;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2687b) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.f2686a) * 31, 31, 0.15f), 31, 0.15f), 31, 0.5f), 31, 0.4f), 31, 0.6f), 31, 0.45f), 31, 0.5f), 31, 0.2f);
    }

    @Override // c4.h
    public final float i() {
        return this.f2686a;
    }

    @Override // c4.h
    public final float j() {
        return this.f2687b;
    }

    public final String toString() {
        return "RubberParamsMax(mMovementStrength=" + this.f2686a + ", mDragOffsetBounce=0.15, mDragOffsetResponse=0.15, mHandUpOffsetResponse=0.5, mHandUpOffsetBounceMin=0.4, mHandUpOffsetBounceMax=0.6, mHandUpOffsetBounce=0.45, mHandUpOffsetSpringResponse=0.5, mRubberBandCurveRatio=0.2, mRubberBandMaxDistance=" + this.f2687b + ')';
    }
}
