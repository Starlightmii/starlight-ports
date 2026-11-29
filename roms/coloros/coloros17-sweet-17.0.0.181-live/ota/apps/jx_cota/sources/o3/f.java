package o3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import s3.i;
import s3.o;
import z2.n;
import z2.r;
import z2.v;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c, p3.c {
    public static final boolean B = Log.isLoggable("GlideRequest", 2);
    public int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t3.d f7552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7553c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.e f7554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f7556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f7557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7558i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.bumptech.glide.f f7559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p3.d f7560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f7561m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q3.a f7562n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final s3.f f7563o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z f7564p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public t8.a f7565q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7566r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile n f7567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Drawable f7568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f7569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f7570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f7572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7573y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RuntimeException f7574z;

    public f(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class cls, a aVar, int i7, int i10, com.bumptech.glide.f fVar, p3.d dVar, ArrayList arrayList, d dVar2, n nVar, q3.a aVar2) {
        s3.f fVar2 = s3.g.f8865a;
        this.f7551a = B ? String.valueOf(hashCode()) : null;
        this.f7552b = new t3.d();
        this.f7553c = obj;
        this.f7554e = eVar;
        this.f7555f = obj2;
        this.f7556g = cls;
        this.f7557h = aVar;
        this.f7558i = i7;
        this.j = i10;
        this.f7559k = fVar;
        this.f7560l = dVar;
        this.f7561m = arrayList;
        this.d = dVar2;
        this.f7567s = nVar;
        this.f7562n = aVar2;
        this.f7563o = fVar2;
        this.A = 1;
        if (this.f7574z == null && ((Map) eVar.f2910h.f8510a).containsKey(com.bumptech.glide.d.class)) {
            this.f7574z = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // o3.c
    public final boolean a() {
        boolean z10;
        synchronized (this.f7553c) {
            z10 = this.A == 4;
        }
        return z10;
    }

    public final void b() {
        if (this.f7573y) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f7552b.a();
        this.f7560l.j(this);
        t8.a aVar = this.f7565q;
        if (aVar != null) {
            synchronized (((n) aVar.d)) {
                ((r) aVar.f9424b).h((f) aVar.f9425c);
            }
            this.f7565q = null;
        }
    }

    public final Drawable c() {
        if (this.f7569u == null) {
            this.f7557h.getClass();
            this.f7569u = null;
        }
        return this.f7569u;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, o3.d] */
    @Override // o3.c
    public final void clear() {
        synchronized (this.f7553c) {
            try {
                if (this.f7573y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f7552b.a();
                if (this.A == 6) {
                    return;
                }
                b();
                z zVar = this.f7564p;
                if (zVar != null) {
                    this.f7564p = null;
                } else {
                    zVar = null;
                }
                ?? r5 = this.d;
                if (r5 == 0 || r5.j(this)) {
                    this.f7560l.f(c());
                }
                this.A = 6;
                if (zVar != null) {
                    this.f7567s.getClass();
                    n.f(zVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.c
    public final boolean d() {
        boolean z10;
        synchronized (this.f7553c) {
            z10 = this.A == 6;
        }
        return z10;
    }

    @Override // o3.c
    public final boolean e(c cVar) {
        int i7;
        int i10;
        Object obj;
        Class cls;
        a aVar;
        com.bumptech.glide.f fVar;
        int size;
        int i11;
        int i12;
        Object obj2;
        Class cls2;
        a aVar2;
        com.bumptech.glide.f fVar2;
        int size2;
        boolean zEquals;
        boolean zE;
        if (cVar instanceof f) {
            synchronized (this.f7553c) {
                try {
                    i7 = this.f7558i;
                    i10 = this.j;
                    obj = this.f7555f;
                    cls = this.f7556g;
                    aVar = this.f7557h;
                    fVar = this.f7559k;
                    ArrayList arrayList = this.f7561m;
                    size = arrayList != null ? arrayList.size() : 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            f fVar3 = (f) cVar;
            synchronized (fVar3.f7553c) {
                try {
                    i11 = fVar3.f7558i;
                    i12 = fVar3.j;
                    obj2 = fVar3.f7555f;
                    cls2 = fVar3.f7556g;
                    aVar2 = fVar3.f7557h;
                    fVar2 = fVar3.f7559k;
                    ArrayList arrayList2 = fVar3.f7561m;
                    size2 = arrayList2 != null ? arrayList2.size() : 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (i7 == i11 && i10 == i12) {
                char[] cArr = o.f8879a;
                if (obj == null) {
                    zEquals = obj2 == null;
                } else {
                    zEquals = obj.equals(obj2);
                }
                if (zEquals && cls.equals(cls2)) {
                    if (aVar == null) {
                        zE = aVar2 == null;
                    } else {
                        zE = aVar.e(aVar2);
                    }
                    if (zE && fVar == fVar2 && size == size2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void f(String str) {
        StringBuilder sbB = n.f.b(str, " this: ");
        sbB.append(this.f7551a);
        Log.v("GlideRequest", sbB.toString());
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, o3.d] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Object, o3.d] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, o3.d] */
    public final void g(v vVar, int i7) {
        Drawable drawableC;
        this.f7552b.a();
        synchronized (this.f7553c) {
            try {
                vVar.getClass();
                int i10 = this.f7554e.f2911i;
                if (i10 <= i7) {
                    Log.w("Glide", "Load failed for [" + this.f7555f + "] with dimensions [" + this.f7571w + "x" + this.f7572x + "]", vVar);
                    if (i10 <= 4) {
                        vVar.d();
                    }
                }
                this.f7565q = null;
                this.A = 5;
                ?? r10 = this.d;
                if (r10 != 0) {
                    r10.b(this);
                }
                boolean z10 = true;
                this.f7573y = true;
                try {
                    ArrayList arrayList = this.f7561m;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            ?? r11 = this.d;
                            if (r11 == 0) {
                                throw null;
                            }
                            r11.g().a();
                            throw null;
                        }
                    }
                    ?? r5 = this.d;
                    if (r5 != 0 && !r5.f(this)) {
                        z10 = false;
                    }
                    if (z10) {
                        if (this.f7555f == null) {
                            if (this.f7570v == null) {
                                this.f7557h.getClass();
                                this.f7570v = null;
                            }
                            drawableC = this.f7570v;
                        } else {
                            drawableC = null;
                        }
                        if (drawableC == null) {
                            if (this.f7568t == null) {
                                this.f7557h.getClass();
                                this.f7568t = null;
                            }
                            drawableC = this.f7568t;
                        }
                        if (drawableC == null) {
                            drawableC = c();
                        }
                        this.f7560l.a(drawableC);
                    }
                    this.f7573y = false;
                } catch (Throwable th) {
                    this.f7573y = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // o3.c
    public final void h() {
        synchronized (this.f7553c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, o3.d] */
    @Override // o3.c
    public final void i() {
        boolean z10 = true;
        synchronized (this.f7553c) {
            try {
                if (this.f7573y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f7552b.a();
                int i7 = i.f8868b;
                this.f7566r = SystemClock.elapsedRealtimeNanos();
                if (this.f7555f == null) {
                    if (o.i(this.f7558i, this.j)) {
                        this.f7571w = this.f7558i;
                        this.f7572x = this.j;
                    }
                    if (this.f7570v == null) {
                        this.f7557h.getClass();
                        this.f7570v = null;
                    }
                    g(new v("Received null model"), this.f7570v == null ? 5 : 3);
                    return;
                }
                int i10 = this.A;
                if (i10 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i10 == 4) {
                    j(this.f7564p, 5, false);
                    return;
                }
                ArrayList arrayList = this.f7561m;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                    }
                }
                this.A = 3;
                if (o.i(this.f7558i, this.j)) {
                    m(this.f7558i, this.j);
                } else {
                    this.f7560l.k(this);
                }
                int i12 = this.A;
                if (i12 == 2 || i12 == 3) {
                    ?? r5 = this.d;
                    if (r5 != 0 && !r5.f(this)) {
                        z10 = false;
                    }
                    if (z10) {
                        this.f7560l.d(c());
                    }
                }
                if (B) {
                    f("finished run method in " + i.a(this.f7566r));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o3.c
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f7553c) {
            int i7 = this.A;
            z10 = i7 == 2 || i7 == 3;
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object, o3.d] */
    public final void j(z zVar, int i7, boolean z10) {
        this.f7552b.a();
        z zVar2 = null;
        try {
            synchronized (this.f7553c) {
                try {
                    this.f7565q = null;
                    if (zVar == null) {
                        g(new v("Expected to receive a Resource<R> with an object of " + this.f7556g + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = zVar.get();
                    try {
                        if (obj == null || !this.f7556g.isAssignableFrom(obj.getClass())) {
                            this.f7564p = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.f7556g);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(zVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            g(new v(sb.toString()), 5);
                        } else {
                            ?? r10 = this.d;
                            if (r10 == 0 || r10.c(this)) {
                                l(zVar, obj, i7);
                                return;
                            } else {
                                this.f7564p = null;
                                this.A = 4;
                            }
                        }
                        this.f7567s.getClass();
                        n.f(zVar);
                    } catch (Throwable th) {
                        zVar2 = zVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (zVar2 != null) {
                this.f7567s.getClass();
                n.f(zVar2);
            }
            throw th3;
        }
    }

    @Override // o3.c
    public final boolean k() {
        boolean z10;
        synchronized (this.f7553c) {
            z10 = this.A == 4;
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o3.d] */
    public final void l(z zVar, Object obj, int i7) {
        ?? r5 = this.d;
        if (r5 != 0) {
            r5.g().a();
        }
        this.A = 4;
        this.f7564p = zVar;
        if (this.f7554e.f2911i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + okio.a.y(i7) + " for " + this.f7555f + " with size [" + this.f7571w + "x" + this.f7572x + "] in " + i.a(this.f7566r) + " ms");
        }
        if (r5 != 0) {
            r5.l(this);
        }
        this.f7573y = true;
        try {
            ArrayList arrayList = this.f7561m;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            this.f7562n.getClass();
            this.f7560l.g(obj);
            this.f7573y = false;
        } catch (Throwable th) {
            this.f7573y = false;
            throw th;
        }
    }

    public final void m(int i7, int i10) throws Throwable {
        Object obj;
        int iRound = i7;
        this.f7552b.a();
        Object obj2 = this.f7553c;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = B;
                    if (z10) {
                        f("Got onSizeReady in " + i.a(this.f7566r));
                    }
                    if (this.A != 3) {
                        return;
                    }
                    this.A = 2;
                    this.f7557h.getClass();
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * 1.0f);
                    }
                    this.f7571w = iRound;
                    this.f7572x = i10 == Integer.MIN_VALUE ? i10 : Math.round(1.0f * i10);
                    if (z10) {
                        f("finished setup for calling load in " + i.a(this.f7566r));
                    }
                    n nVar = this.f7567s;
                    com.bumptech.glide.e eVar = this.f7554e;
                    Object obj3 = this.f7555f;
                    a aVar = this.f7557h;
                    try {
                        try {
                            try {
                                try {
                                    this.f7565q = nVar.a(eVar, obj3, aVar.f7538g, this.f7571w, this.f7572x, aVar.f7541k, this.f7556g, this.f7559k, aVar.f7534b, aVar.j, aVar.f7539h, aVar.f7544n, aVar.f7540i, aVar.d, aVar.f7545o, this, this.f7563o);
                                    if (this.A != 2) {
                                        this.f7565q = null;
                                    }
                                    if (z10) {
                                        f("finished onSizeReady in " + i.a(this.f7566r));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    obj = obj2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f7553c) {
            obj = this.f7555f;
            cls = this.f7556g;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
