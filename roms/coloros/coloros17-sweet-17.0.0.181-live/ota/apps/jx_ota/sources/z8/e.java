package z8;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o7.b("lowBatteryBlockPercent")
    private int f13800a = 20;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o7.b("osenseCpuBlockLevel")
    private int f13801b = 3;

    @o7.b("osenseThermalBlockLevel")
    private int c = 3;

    @o7.b("maxStorageMB")
    private final int d = 350;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o7.b("quotaPerAppMB")
    private final int f13802e = 12;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o7.b("quotaGlobalMB")
    private final int f13803f = 150;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o7.b("drsUploadPeriodMinutes")
    private int f13804g = 120;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o7.b("obusUploadPeriodMinutes")
    private int f13805h = 15;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o7.b("hashFromMinutes")
    private final int f13806i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o7.b("hashUntilMinutes")
    private final int f13807j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o7.b("pseudoPeriodMinutes")
    private final int f13808k = 5;

    public final int a() {
        return this.f13806i;
    }

    public final int b() {
        return this.f13807j;
    }

    public final int c() {
        int i9 = this.f13800a;
        if (i9 <= 0 || i9 > 100) {
            return 20;
        }
        return i9;
    }

    public final int d() {
        int i9 = this.d;
        if (i9 > 0) {
            return i9;
        }
        return 350;
    }

    public final int e() {
        int i9 = this.f13801b;
        if (i9 > 0) {
            return i9;
        }
        return 3;
    }

    public final int f() {
        int i9 = this.c;
        if (i9 > 0) {
            return i9;
        }
        return 3;
    }

    public final int g() {
        int i9 = this.f13803f;
        if (i9 > 0) {
            return i9;
        }
        return 150;
    }

    public final int h() {
        int i9 = this.f13802e;
        if (i9 > 0) {
            return i9;
        }
        return 12;
    }
}
