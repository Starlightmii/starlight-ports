package z2;

/* JADX INFO: loaded from: classes.dex */
public final class t implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f11024c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f11025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11027g;

    public t(z zVar, boolean z10, boolean z11, s sVar, n nVar) {
        s3.g.c(zVar, "Argument must not be null");
        this.f11024c = zVar;
        this.f11022a = z10;
        this.f11023b = z11;
        this.f11025e = sVar;
        s3.g.c(nVar, "Argument must not be null");
        this.d = nVar;
    }

    public final synchronized void a() {
        if (this.f11027g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f11026f++;
    }

    public final void b() {
        boolean z10;
        synchronized (this) {
            int i7 = this.f11026f;
            if (i7 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i10 = i7 - 1;
            this.f11026f = i10;
            if (i10 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.d.e(this.f11025e, this);
        }
    }

    @Override // z2.z
    public final Class c() {
        return this.f11024c.c();
    }

    @Override // z2.z
    public final synchronized void d() {
        if (this.f11026f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f11027g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f11027g = true;
        if (this.f11023b) {
            this.f11024c.d();
        }
    }

    @Override // z2.z
    public final Object get() {
        return this.f11024c.get();
    }

    @Override // z2.z
    public final int getSize() {
        return this.f11024c.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f11022a + ", listener=" + this.d + ", key=" + this.f11025e + ", acquired=" + this.f11026f + ", isRecycled=" + this.f11027g + ", resource=" + this.f11024c + '}';
    }
}
