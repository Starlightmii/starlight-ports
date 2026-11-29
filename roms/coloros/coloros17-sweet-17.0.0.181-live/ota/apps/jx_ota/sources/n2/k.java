package n2;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11825b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11828g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f11824a, kVar.f11824a) == 0 && Float.compare(this.f11825b, kVar.f11825b) == 0 && Float.compare(this.c, kVar.c) == 0 && Float.compare(this.d, kVar.d) == 0 && Float.compare(this.f11826e, kVar.f11826e) == 0 && Float.compare(this.f11827f, kVar.f11827f) == 0 && Float.compare(this.f11828g, kVar.f11828g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11828g) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11824a) * 31, 31, this.f11825b), 31, this.c), 31, this.d), 31, this.f11826e), 31, this.f11827f);
    }

    public final String toString() {
        return "StateChangedToNormalParamsLow(mFunctionalButtonEndScale=" + this.f11824a + ", mOuterButtonInitScale=" + this.f11825b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mStateSpringMinimumVisibleChange=" + this.f11826e + ", mFunBtnMinimumVisibleChange=" + this.f11827f + ", mOuterBtnMinimumVisibleChange=" + this.f11828g + ')';
    }
}
