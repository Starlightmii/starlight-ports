package z2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class r implements t3.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final y0.b f10994w = new y0.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f10995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t3.d f10996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f10997c;
    public final t8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0.b f10998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f10999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3.e f11000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c3.e f11001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c3.e f11002i;
    public final AtomicInteger j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f11003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z f11006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v f11009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t f11011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f11012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f11013u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11014v;

    public r(c3.e eVar, c3.e eVar2, c3.e eVar3, c3.e eVar4, n nVar, n nVar2, t8.a aVar) {
        y0.b bVar = f10994w;
        this.f10995a = new q(new ArrayList(2));
        this.f10996b = new t3.d();
        this.j = new AtomicInteger();
        this.f11000g = eVar;
        this.f11001h = eVar2;
        this.f11002i = eVar4;
        this.f10999f = nVar;
        this.f10997c = nVar2;
        this.d = aVar;
        this.f10998e = bVar;
    }

    public final synchronized void a(o3.f fVar, s3.f fVar2) {
        try {
            this.f10996b.a();
            q qVar = this.f10995a;
            qVar.getClass();
            qVar.f10993a.add(new p(fVar, fVar2));
            if (this.f11008p) {
                e(1);
                o oVar = new o(this, fVar, 1);
                fVar2.getClass();
                s3.o.j(oVar);
            } else if (this.f11010r) {
                e(1);
                o oVar2 = new o(this, fVar, 0);
                fVar2.getClass();
                s3.o.j(oVar2);
            } else {
                s3.g.a("Cannot add callbacks to a cancelled EngineJob", !this.f11013u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // t3.b
    public final t3.d b() {
        return this.f10996b;
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.f11013u = true;
        j jVar = this.f11012t;
        jVar.A = true;
        f fVar = jVar.f10966y;
        if (fVar != null) {
            fVar.cancel();
        }
        n nVar = this.f10999f;
        s sVar = this.f11003k;
        synchronized (nVar) {
            r7.b bVar = nVar.f10982a;
            bVar.getClass();
            HashMap map = (HashMap) bVar.f8510a;
            if (equals(map.get(sVar))) {
                map.remove(sVar);
            }
        }
    }

    public final void d() {
        t tVar;
        synchronized (this) {
            try {
                this.f10996b.a();
                s3.g.a("Not yet complete!", f());
                int iDecrementAndGet = this.j.decrementAndGet();
                s3.g.a("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    tVar = this.f11011s;
                    g();
                } else {
                    tVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tVar != null) {
            tVar.b();
        }
    }

    public final synchronized void e(int i7) {
        t tVar;
        s3.g.a("Not yet complete!", f());
        if (this.j.getAndAdd(i7) == 0 && (tVar = this.f11011s) != null) {
            tVar.a();
        }
    }

    public final boolean f() {
        return this.f11010r || this.f11008p || this.f11013u;
    }

    public final synchronized void g() {
        boolean zA;
        if (this.f11003k == null) {
            throw new IllegalArgumentException();
        }
        this.f10995a.f10993a.clear();
        this.f11003k = null;
        this.f11011s = null;
        this.f11006n = null;
        this.f11010r = false;
        this.f11013u = false;
        this.f11008p = false;
        this.f11014v = false;
        j jVar = this.f11012t;
        h hVar = jVar.f10949g;
        synchronized (hVar) {
            hVar.f10941a = true;
            zA = hVar.a();
        }
        if (zA) {
            jVar.k();
        }
        this.f11012t = null;
        this.f11009q = null;
        this.f11007o = 0;
        this.d.E(this);
    }

    public final synchronized void h(o3.f fVar) {
        try {
            this.f10996b.a();
            q qVar = this.f10995a;
            qVar.f10993a.remove(new p(fVar, s3.g.f8866b));
            if (this.f10995a.f10993a.isEmpty()) {
                c();
                if (this.f11008p || this.f11010r) {
                    if (this.j.get() == 0) {
                        g();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
