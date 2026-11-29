package z2;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements e, Runnable, Comparable, t3.b {
    public volatile boolean A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public final a.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t8.a f10947e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.e f10950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x2.f f10951i;
    public com.bumptech.glide.f j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f10952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f10955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x2.i f10956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f10957p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f10959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f10960s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Thread f10961t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x2.f f10962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public x2.f f10963v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f10964w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.bumptech.glide.load.data.e f10965x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile f f10966y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile boolean f10967z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f10944a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10945b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t3.d f10946c = new t3.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t8.a f10948f = new t8.a(25);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f10949g = new h();

    public j(a.a aVar, t8.a aVar2) {
        this.d = aVar;
        this.f10947e = aVar2;
    }

    @Override // z2.e
    public final void a(x2.f fVar, Object obj, com.bumptech.glide.load.data.e eVar, int i7, x2.f fVar2) {
        this.f10962u = fVar;
        this.f10964w = obj;
        this.f10965x = eVar;
        this.E = i7;
        this.f10963v = fVar2;
        this.B = fVar != this.f10944a.a().get(0);
        if (Thread.currentThread() != this.f10961t) {
            l(3);
        } else {
            f();
        }
    }

    @Override // t3.b
    public final t3.d b() {
        return this.f10946c;
    }

    @Override // z2.e
    public final void c(x2.f fVar, Exception exc, com.bumptech.glide.load.data.e eVar, int i7) {
        eVar.b();
        v vVar = new v("Fetching data failed", Collections.singletonList(exc));
        Class clsA = eVar.a();
        vVar.f11032b = fVar;
        vVar.f11033c = i7;
        vVar.d = clsA;
        this.f10945b.add(vVar);
        if (Thread.currentThread() != this.f10961t) {
            l(2);
        } else {
            m();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j jVar = (j) obj;
        int iOrdinal = this.j.ordinal() - jVar.j.ordinal();
        return iOrdinal == 0 ? this.f10958q - jVar.f10958q : iOrdinal;
    }

    public final z d(com.bumptech.glide.load.data.e eVar, Object obj, int i7) {
        if (obj == null) {
            eVar.b();
            return null;
        }
        try {
            int i10 = s3.i.f8868b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            z zVarE = e(i7, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                i("Decoded result " + zVarE, jElapsedRealtimeNanos, null);
            }
            return zVarE;
        } finally {
            eVar.b();
        }
    }

    public final z e(int i7, Object obj) {
        Class<?> cls = obj.getClass();
        g gVar = this.f10944a;
        x xVarC = gVar.c(cls);
        x2.i iVar = this.f10956o;
        boolean z10 = i7 == 4 || gVar.f10940r;
        x2.h hVar = g3.o.f6031i;
        Boolean bool = (Boolean) iVar.c(hVar);
        if (bool == null || (bool.booleanValue() && !z10)) {
            iVar = new x2.i();
            x2.i iVar2 = this.f10956o;
            s3.c cVar = iVar.f10413b;
            cVar.i(iVar2.f10413b);
            cVar.put(hVar, Boolean.valueOf(z10));
        }
        x2.i iVar3 = iVar;
        com.bumptech.glide.load.data.g gVarG = this.f10950h.a().g(obj);
        try {
            int i10 = this.f10953l;
            int i11 = this.f10954m;
            m0 m0Var = new m0();
            m0Var.f8581b = this;
            m0Var.f8580a = i7;
            return xVarC.a(i10, i11, gVarG, m0Var, iVar3);
        } finally {
            gVarG.b();
        }
    }

    public final void f() {
        z zVarD;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            i("Retrieved data", this.f10959r, "data: " + this.f10964w + ", cache key: " + this.f10962u + ", fetcher: " + this.f10965x);
        }
        y yVar = null;
        try {
            zVarD = d(this.f10965x, this.f10964w, this.E);
        } catch (v e10) {
            x2.f fVar = this.f10963v;
            int i7 = this.E;
            e10.f11032b = fVar;
            e10.f11033c = i7;
            e10.d = null;
            this.f10945b.add(e10);
            zVarD = null;
        }
        if (zVarD == null) {
            m();
            return;
        }
        int i10 = this.E;
        boolean z10 = this.B;
        if (zVarD instanceof w) {
            ((w) zVarD).a();
        }
        if (((y) this.f10948f.d) != null) {
            yVar = (y) y.f11038e.c();
            yVar.d = false;
            yVar.f11041c = true;
            yVar.f11040b = zVarD;
            zVarD = yVar;
        }
        o();
        r rVar = this.f10957p;
        synchronized (rVar) {
            rVar.f11006n = zVarD;
            rVar.f11007o = i10;
            rVar.f11014v = z10;
        }
        synchronized (rVar) {
            try {
                rVar.f10996b.a();
                if (rVar.f11013u) {
                    rVar.f11006n.d();
                    rVar.g();
                } else {
                    if (rVar.f10995a.f10993a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (rVar.f11008p) {
                        throw new IllegalStateException("Already have resource");
                    }
                    y0.b bVar = rVar.f10998e;
                    z zVar = rVar.f11006n;
                    boolean z11 = rVar.f11004l;
                    s sVar = rVar.f11003k;
                    n nVar = rVar.f10997c;
                    bVar.getClass();
                    rVar.f11011s = new t(zVar, z11, true, sVar, nVar);
                    rVar.f11008p = true;
                    q qVar = rVar.f10995a;
                    qVar.getClass();
                    ArrayList arrayList = new ArrayList(qVar.f10993a);
                    rVar.e(arrayList.size() + 1);
                    rVar.f10999f.d(rVar, rVar.f11003k, rVar.f11011s);
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        p pVar = (p) obj;
                        pVar.f10992b.execute(new o(rVar, pVar.f10991a, 1));
                    }
                    rVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.C = 5;
        try {
            t8.a aVar = this.f10948f;
            if (((y) aVar.d) != null) {
                a.a aVar2 = this.d;
                x2.i iVar = this.f10956o;
                aVar.getClass();
                try {
                    aVar2.a().n((x2.f) aVar.f9424b, new t8.a((x2.l) aVar.f9425c, (y) aVar.d, iVar, 24));
                    ((y) aVar.d).a();
                } catch (Throwable th2) {
                    ((y) aVar.d).a();
                    throw th2;
                }
            }
            if (yVar != null) {
                yVar.a();
            }
            h hVar = this.f10949g;
            synchronized (hVar) {
                hVar.f10942b = true;
                zA = hVar.a();
            }
            if (zA) {
                k();
            }
        } catch (Throwable th3) {
            if (yVar == null) {
                throw th3;
            }
            yVar.a();
            throw th3;
        }
    }

    public final f g() {
        int iC = n.f.c(this.C);
        g gVar = this.f10944a;
        if (iC == 1) {
            return new a0(gVar, this);
        }
        if (iC == 2) {
            return new c(gVar.a(), gVar, this);
        }
        if (iC == 3) {
            return new d0(gVar, this);
        }
        if (iC == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(i.b(this.C)));
    }

    public final int h(int i7) {
        boolean z10;
        boolean z11;
        int iC = n.f.c(i7);
        if (iC == 0) {
            switch (this.f10955n.f10974a) {
                case 0:
                case 1:
                    z10 = false;
                    break;
                default:
                    z10 = true;
                    break;
            }
            if (z10) {
                return 2;
            }
            return h(2);
        }
        if (iC != 1) {
            if (iC == 2) {
                return 4;
            }
            if (iC == 3 || iC == 5) {
                return 6;
            }
            throw new IllegalArgumentException("Unrecognized stage: ".concat(i.b(i7)));
        }
        switch (this.f10955n.f10974a) {
            case 0:
                z11 = false;
                break;
            case 1:
            default:
                z11 = true;
                break;
        }
        if (z11) {
            return 3;
        }
        return h(3);
    }

    public final void i(String str, long j, String str2) {
        StringBuilder sbB = n.f.b(str, " in ");
        sbB.append(s3.i.a(j));
        sbB.append(", load key: ");
        sbB.append(this.f10952k);
        sbB.append(str2 != null ? ", ".concat(str2) : "");
        sbB.append(", thread: ");
        sbB.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbB.toString());
    }

    public final void j() {
        boolean zA;
        o();
        v vVar = new v("Failed to load resource", new ArrayList(this.f10945b));
        r rVar = this.f10957p;
        synchronized (rVar) {
            rVar.f11009q = vVar;
        }
        synchronized (rVar) {
            try {
                rVar.f10996b.a();
                if (rVar.f11013u) {
                    rVar.g();
                } else {
                    if (rVar.f10995a.f10993a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (rVar.f11010r) {
                        throw new IllegalStateException("Already failed once");
                    }
                    rVar.f11010r = true;
                    s sVar = rVar.f11003k;
                    q qVar = rVar.f10995a;
                    qVar.getClass();
                    ArrayList arrayList = new ArrayList(qVar.f10993a);
                    rVar.e(arrayList.size() + 1);
                    rVar.f10999f.d(rVar, sVar, null);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        p pVar = (p) obj;
                        pVar.f10992b.execute(new o(rVar, pVar.f10991a, 0));
                    }
                    rVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h hVar = this.f10949g;
        synchronized (hVar) {
            hVar.f10943c = true;
            zA = hVar.a();
        }
        if (zA) {
            k();
        }
    }

    public final void k() {
        h hVar = this.f10949g;
        synchronized (hVar) {
            hVar.f10942b = false;
            hVar.f10941a = false;
            hVar.f10943c = false;
        }
        t8.a aVar = this.f10948f;
        aVar.f9424b = null;
        aVar.f9425c = null;
        aVar.d = null;
        g gVar = this.f10944a;
        gVar.f10927c = null;
        gVar.d = null;
        gVar.f10936n = null;
        gVar.f10930g = null;
        gVar.f10933k = null;
        gVar.f10932i = null;
        gVar.f10937o = null;
        gVar.j = null;
        gVar.f10938p = null;
        gVar.f10925a.clear();
        gVar.f10934l = false;
        gVar.f10926b.clear();
        gVar.f10935m = false;
        this.f10967z = false;
        this.f10950h = null;
        this.f10951i = null;
        this.f10956o = null;
        this.j = null;
        this.f10952k = null;
        this.f10957p = null;
        this.C = 0;
        this.f10966y = null;
        this.f10961t = null;
        this.f10962u = null;
        this.f10964w = null;
        this.E = 0;
        this.f10965x = null;
        this.f10959r = 0L;
        this.A = false;
        this.f10960s = null;
        this.f10945b.clear();
        this.f10947e.E(this);
    }

    public final void l(int i7) {
        this.D = i7;
        r rVar = this.f10957p;
        (rVar.f11005m ? rVar.f11002i : rVar.f11001h).execute(this);
    }

    public final void m() {
        this.f10961t = Thread.currentThread();
        int i7 = s3.i.f8868b;
        this.f10959r = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.A && this.f10966y != null && !(zB = this.f10966y.b())) {
            this.C = h(this.C);
            this.f10966y = g();
            if (this.C == 4) {
                l(2);
                return;
            }
        }
        if ((this.C == 6 || this.A) && !zB) {
            j();
        }
    }

    public final void n() {
        String str;
        int iC = n.f.c(this.D);
        if (iC == 0) {
            this.C = h(1);
            this.f10966y = g();
            m();
        } else {
            if (iC == 1) {
                m();
                return;
            }
            if (iC == 2) {
                f();
                return;
            }
            int i7 = this.D;
            if (i7 == 1) {
                str = "INITIALIZE";
            } else if (i7 != 2) {
                str = i7 != 3 ? "null" : "DECODE_DATA";
            } else {
                str = "SWITCH_TO_SOURCE_SERVICE";
            }
            throw new IllegalStateException("Unrecognized run reason: ".concat(str));
        }
    }

    public final void o() {
        Throwable th;
        this.f10946c.a();
        if (!this.f10967z) {
            this.f10967z = true;
            return;
        }
        if (this.f10945b.isEmpty()) {
            th = null;
        } else {
            ArrayList arrayList = this.f10945b;
            th = (Throwable) arrayList.get(arrayList.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.f10965x;
        try {
            try {
                if (this.A) {
                    j();
                    if (eVar != null) {
                        eVar.b();
                        return;
                    }
                    return;
                }
                n();
                if (eVar != null) {
                    eVar.b();
                }
            } catch (Throwable th) {
                if (eVar != null) {
                    eVar.b();
                }
                throw th;
            }
        } catch (b e10) {
            throw e10;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.A + ", stage: " + i.b(this.C), th2);
            }
            if (this.C != 5) {
                this.f10945b.add(th2);
                j();
            }
            if (!this.A) {
                throw th2;
            }
            throw th2;
        }
    }
}
