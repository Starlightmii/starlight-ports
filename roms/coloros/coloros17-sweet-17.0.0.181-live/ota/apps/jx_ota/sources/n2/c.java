package n2;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11789b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11794i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f11788a, cVar.f11788a) == 0 && Float.compare(this.f11789b, cVar.f11789b) == 0 && Float.compare(this.c, cVar.c) == 0 && Float.compare(this.d, cVar.d) == 0 && Float.compare(this.f11790e, cVar.f11790e) == 0 && Float.compare(this.f11791f, cVar.f11791f) == 0 && Float.compare(this.f11792g, cVar.f11792g) == 0 && Float.compare(this.f11793h, cVar.f11793h) == 0 && Float.compare(this.f11794i, cVar.f11794i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11794i) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11788a) * 31, 31, this.f11789b), 31, this.c), 31, this.d), 31, this.f11790e), 31, this.f11791f), 31, this.f11792g), 31, this.f11793h);
    }

    public final String toString() {
        return "IconCollapseToNormalParamsLow(mToolbarInitScale=" + this.f11788a + ", mFunctionalButtonEndScale=" + this.f11789b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mToolbarIconSpringBounce=" + this.f11790e + ", mToolbarIconSpringResponse=" + this.f11791f + ", mToolbarIconMinimumVisibleChange=" + this.f11792g + ", mIconExpandSpringMinimumVisibleChange=" + this.f11793h + ", mFadeSpringMinimumVisibleChange=" + this.f11794i + ')';
    }
}
