package n2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11782b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11787i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f11781a, bVar.f11781a) == 0 && Float.compare(this.f11782b, bVar.f11782b) == 0 && Float.compare(this.c, bVar.c) == 0 && Float.compare(this.d, bVar.d) == 0 && Float.compare(this.f11783e, bVar.f11783e) == 0 && Float.compare(this.f11784f, bVar.f11784f) == 0 && Float.compare(this.f11785g, bVar.f11785g) == 0 && Float.compare(this.f11786h, bVar.f11786h) == 0 && Float.compare(this.f11787i, bVar.f11787i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11787i) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11781a) * 31, 31, this.f11782b), 31, this.c), 31, this.d), 31, this.f11783e), 31, this.f11784f), 31, this.f11785g), 31, this.f11786h);
    }

    public final String toString() {
        return "IconCollapseToNormalParamsHigh(mToolbarInitScale=" + this.f11781a + ", mFunctionalButtonEndScale=" + this.f11782b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mToolbarIconSpringBounce=" + this.f11783e + ", mToolbarIconSpringResponse=" + this.f11784f + ", mToolbarIconMinimumVisibleChange=" + this.f11785g + ", mIconExpandSpringMinimumVisibleChange=" + this.f11786h + ", mFadeSpringMinimumVisibleChange=" + this.f11787i + ')';
    }
}
