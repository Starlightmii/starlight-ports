package c4;

/* JADX INFO: loaded from: classes.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2688a = 0.15f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2689b;

    public m(float f2) {
        this.f2689b = f2;
    }

    @Override // c4.h
    public final float a() {
        return 0.4f;
    }

    @Override // c4.h
    public final void b(float f2) {
        this.f2688a = f2;
    }

    @Override // c4.h
    public final float c() {
        return 0.15f;
    }

    @Override // c4.h
    public final void d() {
        this.f2689b = 0.0f;
    }

    @Override // c4.h
    public final float e() {
        return 0.45f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f2688a, mVar.f2688a) == 0 && Float.compare(0.15f, 0.15f) == 0 && Float.compare(0.15f, 0.15f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.45f, 0.45f) == 0 && Float.compare(0.7f, 0.7f) == 0 && Float.compare(0.45f, 0.45f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.1f, 0.1f) == 0 && Float.compare(this.f2689b, mVar.f2689b) == 0;
    }

    @Override // c4.h
    public final float f() {
        return 0.7f;
    }

    @Override // c4.h
    public final float g() {
        return 0.15f;
    }

    @Override // c4.h
    public final float h() {
        return 0.1f;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2689b) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.f2688a) * 31, 31, 0.15f), 31, 0.15f), 31, 0.5f), 31, 0.45f), 31, 0.7f), 31, 0.45f), 31, 0.4f), 31, 0.1f);
    }

    @Override // c4.h
    public final float i() {
        return this.f2688a;
    }

    @Override // c4.h
    public final float j() {
        return this.f2689b;
    }

    public final String toString() {
        return "RubberParamsMid(mMovementStrength=" + this.f2688a + ", mDragOffsetBounce=0.15, mDragOffsetResponse=0.15, mHandUpOffsetResponse=0.5, mHandUpOffsetBounceMin=0.45, mHandUpOffsetBounceMax=0.7, mHandUpOffsetBounce=0.45, mHandUpOffsetSpringResponse=0.4, mRubberBandCurveRatio=0.1, mRubberBandMaxDistance=" + this.f2689b + ')';
    }
}
