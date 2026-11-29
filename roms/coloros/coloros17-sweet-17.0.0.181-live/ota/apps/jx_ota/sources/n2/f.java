package n2;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11803b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11808i;

    @Override // n2.d
    public final float a() {
        return this.d;
    }

    @Override // n2.d
    public final float b() {
        return this.c;
    }

    @Override // n2.d
    public final float c() {
        return this.f11803b;
    }

    @Override // n2.d
    public final float d() {
        return this.f11802a;
    }

    @Override // n2.d
    public final float e() {
        return this.f11805f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f11802a, fVar.f11802a) == 0 && Float.compare(this.f11803b, fVar.f11803b) == 0 && Float.compare(this.c, fVar.c) == 0 && Float.compare(this.d, fVar.d) == 0 && Float.compare(this.f11804e, fVar.f11804e) == 0 && Float.compare(this.f11805f, fVar.f11805f) == 0 && Float.compare(this.f11806g, fVar.f11806g) == 0 && Float.compare(this.f11807h, fVar.f11807h) == 0 && Float.compare(this.f11808i, fVar.f11808i) == 0;
    }

    @Override // n2.d
    public final float f() {
        return this.f11806g;
    }

    @Override // n2.d
    public final float g() {
        return this.f11808i;
    }

    @Override // n2.d
    public final float h() {
        return this.f11804e;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11808i) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11802a) * 31, 31, this.f11803b), 31, this.c), 31, this.d), 31, this.f11804e), 31, this.f11805f), 31, this.f11806g), 31, this.f11807h);
    }

    @Override // n2.d
    public final float i() {
        return this.f11807h;
    }

    public final String toString() {
        return "IconExpandToEditParamsLow(mToolbarEndScale=" + this.f11802a + ", mFunctionalButtonInitScale=" + this.f11803b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mToolbarIconSpringBounce=" + this.f11804e + ", mToolbarIconSpringResponse=" + this.f11805f + ", mToolbarIconMinimumVisibleChange=" + this.f11806g + ", mIconExpandSpringMinimumVisibleChange=" + this.f11807h + ", mFadeSpringMinimumVisibleChange=" + this.f11808i + ')';
    }
}
