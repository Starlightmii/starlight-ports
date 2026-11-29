package mc;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11564b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f11567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f11570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f11572l;

    public a(int i9, String str, String str2, long j2, long j3, int i10, long j4) {
        this(j2, str, j3, str2, str.hashCode() + i9, i9, 0L, j4, i10);
    }

    public final long a() {
        return this.f11566f;
    }

    public final long b() {
        return this.f11565e;
    }

    public final int c() {
        return this.f11564b;
    }

    public final void d(String str) {
        this.f11572l = str;
    }

    public a(long j2, String str, long j3, String str2, int i9, int i10, long j4, long j10, int i11) {
        this.f11563a = i9;
        this.f11564b = i10;
        this.c = str;
        this.d = str2;
        this.f11565e = j2;
        this.f11566f = j3;
        this.f11570j = j4;
        this.f11567g = (j3 - j2) + 1;
        this.f11568h = i11;
        this.f11569i = j10;
    }
}
