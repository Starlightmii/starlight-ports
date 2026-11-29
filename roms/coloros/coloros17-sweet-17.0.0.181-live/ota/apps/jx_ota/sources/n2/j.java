package n2;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11820b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11823g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f11819a, jVar.f11819a) == 0 && Float.compare(this.f11820b, jVar.f11820b) == 0 && Float.compare(this.c, jVar.c) == 0 && Float.compare(this.d, jVar.d) == 0 && Float.compare(this.f11821e, jVar.f11821e) == 0 && Float.compare(this.f11822f, jVar.f11822f) == 0 && Float.compare(this.f11823g, jVar.f11823g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11823g) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11819a) * 31, 31, this.f11820b), 31, this.c), 31, this.d), 31, this.f11821e), 31, this.f11822f);
    }

    public final String toString() {
        return "StateChangedToNormalParamsHigh(mFunctionalButtonEndScale=" + this.f11819a + ", mOuterButtonInitScale=" + this.f11820b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mStateSpringMinimumVisibleChange=" + this.f11821e + ", mFunBtnMinimumVisibleChange=" + this.f11822f + ", mOuterBtnMinimumVisibleChange=" + this.f11823g + ')';
    }
}
