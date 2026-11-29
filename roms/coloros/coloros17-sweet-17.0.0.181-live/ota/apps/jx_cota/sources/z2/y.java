package z2;

/* JADX INFO: loaded from: classes.dex */
public final class y implements z, t3.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t8.a f11038e = t3.c.a(20, new y0.b());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t3.d f11039a = new t3.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f11040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11041c;
    public boolean d;

    public final synchronized void a() {
        this.f11039a.a();
        if (!this.f11041c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f11041c = false;
        if (this.d) {
            d();
        }
    }

    @Override // t3.b
    public final t3.d b() {
        return this.f11039a;
    }

    @Override // z2.z
    public final Class c() {
        return this.f11040b.c();
    }

    @Override // z2.z
    public final synchronized void d() {
        this.f11039a.a();
        this.d = true;
        if (!this.f11041c) {
            this.f11040b.d();
            this.f11040b = null;
            f11038e.E(this);
        }
    }

    @Override // z2.z
    public final Object get() {
        return this.f11040b.get();
    }

    @Override // z2.z
    public final int getSize() {
        return this.f11040b.getSize();
    }
}
