package androidx.core.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1439b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1444i;

    public final float a(long j2) {
        long j3 = this.f1440e;
        if (j2 < j3) {
            return 0.0f;
        }
        long j4 = this.f1442g;
        if (j4 < 0 || j2 < j4) {
            return h.b((j2 - j3) / this.f1438a, 0.0f, 1.0f) * 0.5f;
        }
        float f3 = this.f1443h;
        return (h.b((j2 - j4) / this.f1444i, 0.0f, 1.0f) * f3) + (1.0f - f3);
    }
}
