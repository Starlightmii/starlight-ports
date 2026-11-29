package n2;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11796b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11801i;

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
        return this.f11796b;
    }

    @Override // n2.d
    public final float d() {
        return this.f11795a;
    }

    @Override // n2.d
    public final float e() {
        return this.f11798f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f11795a, eVar.f11795a) == 0 && Float.compare(this.f11796b, eVar.f11796b) == 0 && Float.compare(this.c, eVar.c) == 0 && Float.compare(this.d, eVar.d) == 0 && Float.compare(this.f11797e, eVar.f11797e) == 0 && Float.compare(this.f11798f, eVar.f11798f) == 0 && Float.compare(this.f11799g, eVar.f11799g) == 0 && Float.compare(this.f11800h, eVar.f11800h) == 0 && Float.compare(this.f11801i, eVar.f11801i) == 0;
    }

    @Override // n2.d
    public final float f() {
        return this.f11799g;
    }

    @Override // n2.d
    public final float g() {
        return this.f11801i;
    }

    @Override // n2.d
    public final float h() {
        return this.f11797e;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11801i) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11795a) * 31, 31, this.f11796b), 31, this.c), 31, this.d), 31, this.f11797e), 31, this.f11798f), 31, this.f11799g), 31, this.f11800h);
    }

    @Override // n2.d
    public final float i() {
        return this.f11800h;
    }

    public final String toString() {
        return "IconExpandToEditParamsHigh(mToolbarEndScale=" + this.f11795a + ", mFunctionalButtonInitScale=" + this.f11796b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mToolbarIconSpringBounce=" + this.f11797e + ", mToolbarIconSpringResponse=" + this.f11798f + ", mToolbarIconMinimumVisibleChange=" + this.f11799g + ", mIconExpandSpringMinimumVisibleChange=" + this.f11800h + ", mFadeSpringMinimumVisibleChange=" + this.f11801i + ')';
    }
}
