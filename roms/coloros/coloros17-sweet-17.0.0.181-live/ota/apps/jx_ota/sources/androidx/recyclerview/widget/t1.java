package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2220b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2230n;

    public final void a(int i9) {
        if ((this.d & i9) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i9) + " but it is " + Integer.toBinaryString(this.d));
    }

    public final int b() {
        return this.f2223g ? this.f2220b - this.c : this.f2221e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f2219a + ", mData=null, mItemCount=" + this.f2221e + ", mIsMeasuring=" + this.f2225i + ", mPreviousLayoutItemCount=" + this.f2220b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.c + ", mStructureChanged=" + this.f2222f + ", mInPreLayout=" + this.f2223g + ", mRunSimpleAnimations=" + this.f2226j + ", mRunPredictiveAnimations=" + this.f2227k + '}';
    }
}
