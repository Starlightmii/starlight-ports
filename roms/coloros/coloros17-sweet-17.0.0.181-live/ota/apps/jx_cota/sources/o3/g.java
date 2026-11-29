package o3;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f f7577c;
    public volatile c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7578e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7579f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7580g;

    public g(Object obj, d dVar) {
        this.f7576b = obj;
        this.f7575a = dVar;
    }

    @Override // o3.d, o3.c
    public final boolean a() {
        boolean z10;
        synchronized (this.f7576b) {
            try {
                z10 = this.d.a() || this.f7577c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final void b(c cVar) {
        synchronized (this.f7576b) {
            try {
                if (!cVar.equals(this.f7577c)) {
                    this.f7579f = 5;
                    return;
                }
                this.f7578e = 5;
                ?? r5 = this.f7575a;
                if (r5 != 0) {
                    r5.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final boolean c(c cVar) {
        boolean z10;
        synchronized (this.f7576b) {
            try {
                ?? r5 = this.f7575a;
                z10 = (r5 == 0 || r5.c(this)) && (cVar.equals(this.f7577c) || this.f7578e != 4);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // o3.c
    public final void clear() {
        synchronized (this.f7576b) {
            this.f7580g = false;
            this.f7578e = 3;
            this.f7579f = 3;
            this.d.clear();
            this.f7577c.clear();
        }
    }

    @Override // o3.c
    public final boolean d() {
        boolean z10;
        synchronized (this.f7576b) {
            z10 = this.f7578e == 3;
        }
        return z10;
    }

    @Override // o3.c
    public final boolean e(c cVar) {
        if (!(cVar instanceof g)) {
            return false;
        }
        g gVar = (g) cVar;
        if (this.f7577c == null) {
            if (gVar.f7577c != null) {
                return false;
            }
        } else if (!this.f7577c.e(gVar.f7577c)) {
            return false;
        }
        if (this.d == null) {
            return gVar.d == null;
        }
        return this.d.e(gVar.d);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final boolean f(c cVar) {
        boolean z10;
        synchronized (this.f7576b) {
            try {
                ?? r5 = this.f7575a;
                z10 = (r5 == 0 || r5.f(this)) && cVar.equals(this.f7577c) && !a();
            } catch (Throwable th) {
                throw th;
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
        synchronized (this.f7576b) {
            try {
                ?? r5 = this.f7575a;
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
        synchronized (this.f7576b) {
            try {
                if (!a0.c.f(this.f7579f)) {
                    this.f7579f = 2;
                    this.d.h();
                }
                if (!a0.c.f(this.f7578e)) {
                    this.f7578e = 2;
                    this.f7577c.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.c
    public final void i() {
        synchronized (this.f7576b) {
            try {
                this.f7580g = true;
                try {
                    if (this.f7578e != 4 && this.f7579f != 1) {
                        this.f7579f = 1;
                        this.d.i();
                    }
                    if (this.f7580g && this.f7578e != 1) {
                        this.f7578e = 1;
                        this.f7577c.i();
                    }
                    this.f7580g = false;
                } catch (Throwable th) {
                    this.f7580g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // o3.c
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f7576b) {
            z10 = true;
            if (this.f7578e != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final boolean j(c cVar) {
        boolean z10;
        synchronized (this.f7576b) {
            try {
                ?? r5 = this.f7575a;
                z10 = (r5 == 0 || r5.j(this)) && cVar.equals(this.f7577c) && this.f7578e != 2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // o3.c
    public final boolean k() {
        boolean z10;
        synchronized (this.f7576b) {
            z10 = this.f7578e == 4;
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, o3.d] */
    @Override // o3.d
    public final void l(c cVar) {
        synchronized (this.f7576b) {
            try {
                if (cVar.equals(this.d)) {
                    this.f7579f = 4;
                    return;
                }
                this.f7578e = 4;
                ?? r5 = this.f7575a;
                if (r5 != 0) {
                    r5.l(this);
                }
                if (!a0.c.f(this.f7579f)) {
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
