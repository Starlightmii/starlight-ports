package r8;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static t f8634o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8635a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8636b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8637c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8638e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8639f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8640g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8641h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8642i = false;
    public boolean j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8643k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8644l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f8.b f8645m = f8.b.TYPE_CARRIER;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f8.h f8646n = new f8.h();

    public static t b() {
        if (f8634o == null) {
            synchronized (t.class) {
                try {
                    if (f8634o == null) {
                        f8634o = new t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8634o;
    }

    public final long a() {
        return this.f8644l;
    }

    public final boolean c(f8.b bVar) {
        return this.f8645m == bVar;
    }

    public final void d(long j) {
        this.f8644l = j;
    }

    public final String toString() {
        return "CotaValueController{, isFromGuide=" + this.f8635a + ", isDownEnter=" + this.f8636b + ", isStartAtNight=" + this.f8637c + ", isGuideEnter=" + this.d + ", downLoadTimeTaken=" + this.f8644l + '}';
    }
}
