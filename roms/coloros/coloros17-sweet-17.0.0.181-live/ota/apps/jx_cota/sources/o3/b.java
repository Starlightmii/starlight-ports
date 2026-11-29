package o3;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c f7548c;
    public volatile c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7549e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7550f = 3;

    public b(Object obj, d dVar) {
        this.f7546a = obj;
        this.f7547b = dVar;
    }

    @Override // o3.d, o3.c
    public final boolean a() {
        boolean z10;
        synchronized (this.f7546a) {
            try {
                z10 = this.f7548c.a() || this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final void b(c cVar) {
        synchronized (this.f7546a) {
            try {
                if (cVar.equals(this.d)) {
                    this.f7550f = 5;
                    ?? r5 = this.f7547b;
                    if (r5 != 0) {
                        r5.b(this);
                    }
                    return;
                }
                this.f7549e = 5;
                if (this.f7550f != 1) {
                    this.f7550f = 1;
                    this.d.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final boolean c(c cVar) {
        boolean z10;
        synchronized (this.f7546a) {
            ?? r5 = this.f7547b;
            z10 = r5 == 0 || r5.c(this);
        }
        return z10;
    }

    @Override // o3.c
    public final void clear() {
        synchronized (this.f7546a) {
            try {
                this.f7549e = 3;
                this.f7548c.clear();
                if (this.f7550f != 3) {
                    this.f7550f = 3;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.c
    public final boolean d() {
        boolean z10;
        synchronized (this.f7546a) {
            try {
                z10 = this.f7549e == 3 && this.f7550f == 3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // o3.c
    public final boolean e(c cVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (this.f7548c.e(bVar.f7548c) && this.d.e(bVar.d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final boolean f(c cVar) {
        boolean z10;
        boolean zEquals;
        int i7;
        synchronized (this.f7546a) {
            ?? r5 = this.f7547b;
            z10 = false;
            if (r5 == 0 || r5.f(this)) {
                if (this.f7549e != 5) {
                    zEquals = cVar.equals(this.f7548c);
                } else {
                    zEquals = cVar.equals(this.d) && ((i7 = this.f7550f) == 4 || i7 == 5);
                }
                if (zEquals) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [o3.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // o3.d
    public final d g() {
        ?? G;
        synchronized (this.f7546a) {
            try {
                ?? r5 = this.f7547b;
                this = this;
                if (r5 != 0) {
                    G = r5.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return G;
    }

    @Override // o3.c
    public final void h() {
        synchronized (this.f7546a) {
            try {
                if (this.f7549e == 1) {
                    this.f7549e = 2;
                    this.f7548c.h();
                }
                if (this.f7550f == 1) {
                    this.f7550f = 2;
                    this.d.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.c
    public final void i() {
        synchronized (this.f7546a) {
            try {
                if (this.f7549e != 1) {
                    this.f7549e = 1;
                    this.f7548c.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.c
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f7546a) {
            try {
                z10 = true;
                if (this.f7549e != 1 && this.f7550f != 1) {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final boolean j(c cVar) {
        boolean z10;
        synchronized (this.f7546a) {
            ?? r5 = this.f7547b;
            z10 = (r5 == 0 || r5.j(this)) && cVar.equals(this.f7548c);
        }
        return z10;
    }

    @Override // o3.c
    public final boolean k() {
        boolean z10;
        synchronized (this.f7546a) {
            try {
                z10 = this.f7549e == 4 || this.f7550f == 4;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final void l(c cVar) {
        synchronized (this.f7546a) {
            try {
                if (cVar.equals(this.f7548c)) {
                    this.f7549e = 4;
                } else if (cVar.equals(this.d)) {
                    this.f7550f = 4;
                }
                ?? r5 = this.f7547b;
                if (r5 != 0) {
                    r5.l(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
