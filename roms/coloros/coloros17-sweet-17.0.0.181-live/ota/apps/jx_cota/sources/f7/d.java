package f7;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5716c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5720h;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((d) obj).f5718f;
        long j3 = this.f5718f;
        if (j < j3) {
            return 1;
        }
        return j == j3 ? 0 : -1;
    }
}
