package c4;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f2678c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2679e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f2676a, aVar.f2676a) == 0 && Float.compare(this.f2677b, aVar.f2677b) == 0 && this.f2678c == aVar.f2678c && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f2679e, aVar.f2679e) == 0 && Float.compare(0.1f, 0.1f) == 0 && Float.compare(1.1f, 1.1f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.1f, 0.1f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d((Integer.hashCode(40) + ((Integer.hashCode(180000) + okio.a.d(okio.a.d(okio.a.d(okio.a.d((this.f2678c.hashCode() + okio.a.d(Float.hashCode(this.f2676a) * 31, 31, this.f2677b)) * 31, 31, this.d), 31, this.f2679e), 31, 0.1f), 31, 1.1f)) * 31)) * 31, 31, 0.001f), 31, 0.1f);
    }

    public final String toString() {
        return "CommonParams(mDeadZoneX=" + this.f2676a + ", mDeadZoneY=" + this.f2677b + ", mDragDirection=" + this.f2678c + ", mPivotX=" + this.d + ", mPivotY=" + this.f2679e + ", mHandUpMaxVelocity=0.1, mMaxScale=1.1, mK1=180000, mK2=40, mPressMinimumVisibleChange=0.001, mRubberMinimumVisibleChange=0.1, mDeformMinimumVisibleChange=0.001)";
    }
}
