package i6;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v6.a f9828a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v6.a f9829b = new k();
    public v6.a c = new k();
    public v6.a d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f9830e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f9831f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f9832g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f9833h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f9834i = new e(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f9835j = new e(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f9836k = new e(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f9837l = new e(0);

    public static void b(v6.a aVar) {
        if (aVar instanceof k) {
            return;
        }
        boolean z10 = aVar instanceof d;
    }

    public final m a() {
        m mVar = new m();
        mVar.f9839a = this.f9828a;
        mVar.f9840b = this.f9829b;
        mVar.c = this.c;
        mVar.d = this.d;
        mVar.f9841e = this.f9830e;
        mVar.f9842f = this.f9831f;
        mVar.f9843g = this.f9832g;
        mVar.f9844h = this.f9833h;
        mVar.f9845i = this.f9834i;
        mVar.f9846j = this.f9835j;
        mVar.f9847k = this.f9836k;
        mVar.f9848l = this.f9837l;
        return mVar;
    }

    public final void c(float f3) {
        this.f9830e = new a(f3);
        this.f9831f = new a(f3);
        this.f9832g = new a(f3);
        this.f9833h = new a(f3);
    }
}
