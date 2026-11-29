package androidx.core.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1309c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1314i;

    public final float a(long j) {
        long j3 = this.f1310e;
        if (j < j3) {
            return 0.0f;
        }
        long j4 = this.f1312g;
        if (j4 < 0 || j < j4) {
            return h.b((j - j3) / this.f1307a, 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.f1313h;
        return (h.b((j - j4) / this.f1314i, 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
