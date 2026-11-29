package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2021c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2026i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2029m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2030n;

    public final void a(int i7) {
        if ((this.d & i7) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i7) + " but it is " + Integer.toBinaryString(this.d));
    }

    public final int b() {
        return this.f2024g ? this.f2020b - this.f2021c : this.f2022e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f2019a + ", mData=null, mItemCount=" + this.f2022e + ", mIsMeasuring=" + this.f2026i + ", mPreviousLayoutItemCount=" + this.f2020b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f2021c + ", mStructureChanged=" + this.f2023f + ", mInPreLayout=" + this.f2024g + ", mRunSimpleAnimations=" + this.j + ", mRunPredictiveAnimations=" + this.f2027k + '}';
    }
}
