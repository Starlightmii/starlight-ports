package n2;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11810b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11813g;

    @Override // n2.g
    public final float a() {
        return this.d;
    }

    @Override // n2.g
    public final float b() {
        return this.c;
    }

    @Override // n2.g
    public final float c() {
        return this.f11809a;
    }

    @Override // n2.g
    public final float d() {
        return this.f11811e;
    }

    @Override // n2.g
    public final float e() {
        return this.f11813g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f11809a, hVar.f11809a) == 0 && Float.compare(this.f11810b, hVar.f11810b) == 0 && Float.compare(this.c, hVar.c) == 0 && Float.compare(this.d, hVar.d) == 0 && Float.compare(this.f11811e, hVar.f11811e) == 0 && Float.compare(this.f11812f, hVar.f11812f) == 0 && Float.compare(this.f11813g, hVar.f11813g) == 0;
    }

    @Override // n2.g
    public final float f() {
        return this.f11810b;
    }

    @Override // n2.g
    public final float g() {
        return 0.5f;
    }

    @Override // n2.g
    public final float h() {
        return 0.25f;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11813g) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11809a) * 31, 31, this.f11810b), 31, this.c), 31, this.d), 31, this.f11811e), 31, this.f11812f);
    }

    @Override // n2.g
    public final float i() {
        return 0.5f;
    }

    @Override // n2.g
    public final float j() {
        return 0.25f;
    }

    @Override // n2.g
    public final float k() {
        return this.f11812f;
    }

    public final String toString() {
        return "StateChangedToEditParamsHigh(mFunctionalButtonInitScale=" + this.f11809a + ", mOuterButtonEndScale=" + this.f11810b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mStateSpringMinimumVisibleChange=" + this.f11811e + ", mFunBtnMinimumVisibleChange=" + this.f11812f + ", mOuterBtnMinimumVisibleChange=" + this.f11813g + ')';
    }
}
