package retrofit2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.MediaType;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f12899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f12900b;
    public final okhttp3.e c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f12901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public okhttp3.f f12902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f12903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12904h;

    public s(j0 j0Var, Object[] objArr, okhttp3.e eVar, j jVar) {
        this.f12899a = j0Var;
        this.f12900b = objArr;
        this.c = eVar;
        this.d = jVar;
    }

    @Override // retrofit2.c
    public final c a() {
        return new s(this.f12899a, this.f12900b, this.c, this.d);
    }

    public final okhttp3.f b() {
        okhttp3.x xVarA;
        j0 j0Var = this.f12899a;
        Object[] objArr = this.f12900b;
        int length = objArr.length;
        o[] oVarArr = j0Var.f12870j;
        if (length != oVarArr.length) {
            throw new IllegalArgumentException(dc.a.h(androidx.view.e.r(length, "Argument count (", ") doesn't match expected count ("), oVarArr.length, ")"));
        }
        h0 h0Var = new h0(j0Var.c, j0Var.f12864b, j0Var.d, j0Var.f12865e, j0Var.f12866f, j0Var.f12867g, j0Var.f12868h, j0Var.f12869i);
        if (j0Var.f12871k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i9 = 0; i9 < length; i9++) {
            arrayList.add(objArr[i9]);
            oVarArr[i9].a(h0Var, objArr[i9]);
        }
        okhttp3.w wVar = h0Var.d;
        if (wVar != null) {
            xVarA = wVar.a();
        } else {
            String link = h0Var.c;
            okhttp3.x xVar = h0Var.f12833b;
            xVar.getClass();
            kotlin.jvm.internal.j.g(link, "link");
            okhttp3.w wVarG = xVar.g(link);
            xVarA = wVarG != null ? wVarG.a() : null;
            if (xVarA == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + xVar + ", Relative: " + h0Var.c);
            }
        }
        okhttp3.i0 g0Var = h0Var.f12840k;
        if (g0Var == null) {
            aa.g gVar = h0Var.f12839j;
            if (gVar != null) {
                g0Var = new okhttp3.s((ArrayList) gVar.f195b, (ArrayList) gVar.c);
            } else {
                okhttp3.b0 b0Var = h0Var.f12838i;
                if (b0Var != null) {
                    ArrayList arrayList2 = b0Var.c;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    g0Var = new okhttp3.d0(b0Var.f12079a, b0Var.f12080b, cg.b.z(arrayList2));
                } else if (h0Var.f12837h) {
                    g0Var = okhttp3.i0.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = h0Var.f12836g;
        sc.c cVar = h0Var.f12835f;
        if (mediaType != null) {
            if (g0Var != null) {
                g0Var = new okhttp3.g0(g0Var, mediaType);
            } else {
                cVar.b("Content-Type", mediaType.getMediaType());
            }
        }
        com.oplus.ota.enterprise.download.b bVar = h0Var.f12834e;
        bVar.getClass();
        bVar.f8018b = xVarA;
        bVar.d = cVar.e().i();
        bVar.d(h0Var.f12832a, g0Var);
        bVar.i(n.class, new n(j0Var.f12863a, arrayList));
        okhttp3.f fVarNewCall = this.c.newCall(bVar.b());
        if (fVarNewCall != null) {
            return fVarNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    public final k0 c(okhttp3.k0 k0Var) throws IOException {
        okhttp3.m0 m0Var = k0Var.f12211g;
        okhttp3.j0 j0VarE = k0Var.e();
        j0VarE.f12196g = new r(m0Var.b(), m0Var.a());
        okhttp3.k0 k0VarA = j0VarE.a();
        int iB = k0VarA.b();
        if (iB < 200 || iB >= 300) {
            try {
                Buffer buffer = new Buffer();
                m0Var.d().readAll(buffer);
                eg.g gVar = new eg.g(m0Var.b(), m0Var.a(), buffer);
                if (k0VarA.d()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                k0 k0Var2 = new k0(k0VarA, null, gVar);
                m0Var.close();
                return k0Var2;
            } catch (Throwable th) {
                m0Var.close();
                throw th;
            }
        }
        if (iB == 204 || iB == 205) {
            m0Var.close();
            if (k0VarA.d()) {
                return new k0(k0VarA, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        q qVar = new q(m0Var);
        try {
            Object objConvert = this.d.convert(qVar);
            if (k0VarA.d()) {
                return new k0(k0VarA, objConvert, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e3) {
            IOException iOException = qVar.d;
            if (iOException == null) {
                throw e3;
            }
            throw iOException;
        }
    }

    @Override // retrofit2.c
    public final void cancel() {
        okhttp3.f fVar;
        this.f12901e = true;
        synchronized (this) {
            fVar = this.f12902f;
        }
        if (fVar != null) {
            ((okhttp3.internal.connection.i) fVar).cancel();
        }
    }

    public final Object clone() {
        return new s(this.f12899a, this.f12900b, this.c, this.d);
    }

    @Override // retrofit2.c
    public final k0 execute() {
        okhttp3.f fVarB;
        synchronized (this) {
            try {
                if (this.f12904h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f12904h = true;
                Throwable th = this.f12903g;
                if (th != null) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    throw ((Error) th);
                }
                fVarB = this.f12902f;
                if (fVarB == null) {
                    try {
                        fVarB = b();
                        this.f12902f = fVarB;
                    } catch (IOException | Error | RuntimeException e3) {
                        o.o(e3);
                        this.f12903g = e3;
                        throw e3;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f12901e) {
            ((okhttp3.internal.connection.i) fVarB).cancel();
        }
        return c(((okhttp3.internal.connection.i) fVarB).f());
    }

    @Override // retrofit2.c
    public final void k(f fVar) {
        okhttp3.f fVar2;
        Throwable th;
        okhttp3.internal.connection.f fVar3;
        synchronized (this) {
            try {
                if (this.f12904h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f12904h = true;
                fVar2 = this.f12902f;
                th = this.f12903g;
                if (fVar2 == null && th == null) {
                    try {
                        okhttp3.f fVarB = b();
                        this.f12902f = fVarB;
                        fVar2 = fVarB;
                    } catch (Throwable th2) {
                        th = th2;
                        o.o(th);
                        this.f12903g = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            fVar.onFailure(this, th);
            return;
        }
        if (this.f12901e) {
            ((okhttp3.internal.connection.i) fVar2).cancel();
        }
        aa.g gVar = new aa.g(16, this, fVar);
        okhttp3.internal.connection.i iVar = (okhttp3.internal.connection.i) fVar2;
        if (!iVar.f12157g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        iVar.e();
        okhttp3.n nVarDispatcher = iVar.f12153a.dispatcher();
        okhttp3.internal.connection.f fVar4 = new okhttp3.internal.connection.f(iVar, gVar);
        nVarDispatcher.getClass();
        synchronized (nVarDispatcher) {
            nVarDispatcher.f12235b.add(fVar4);
            if (!iVar.c) {
                String str = iVar.f12154b.d().d;
                Iterator it = nVarDispatcher.c.iterator();
                do {
                    if (!it.hasNext()) {
                        Iterator it2 = nVarDispatcher.f12235b.iterator();
                        do {
                            if (!it2.hasNext()) {
                                fVar3 = null;
                                break;
                            }
                            fVar3 = (okhttp3.internal.connection.f) it2.next();
                        } while (!kotlin.jvm.internal.j.b(fVar3.c.f12154b.d().d, str));
                    } else {
                        fVar3 = (okhttp3.internal.connection.f) it.next();
                    }
                } while (!kotlin.jvm.internal.j.b(fVar3.c.f12154b.d().d, str));
                if (fVar3 != null) {
                    fVar4.f12150b = fVar3.f12150b;
                }
            }
        }
        nVarDispatcher.c();
    }

    @Override // retrofit2.c
    public final boolean m() {
        boolean z10 = true;
        if (this.f12901e) {
            return true;
        }
        synchronized (this) {
            okhttp3.f fVar = this.f12902f;
            if (fVar == null || !((okhttp3.internal.connection.i) fVar).f12165u) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // retrofit2.c
    public final synchronized okhttp3.f0 request() {
        try {
            okhttp3.f fVar = this.f12902f;
            if (fVar != null) {
                return ((okhttp3.internal.connection.i) fVar).f12154b;
            }
            Throwable th = this.f12903g;
            if (th != null) {
                if (th instanceof IOException) {
                    throw new RuntimeException("Unable to create request.", this.f12903g);
                }
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            try {
                okhttp3.f fVarB = b();
                this.f12902f = fVarB;
                return ((okhttp3.internal.connection.i) fVarB).f12154b;
            } catch (IOException e3) {
                this.f12903g = e3;
                throw new RuntimeException("Unable to create request.", e3);
            } catch (Error | RuntimeException e10) {
                o.o(e10);
                this.f12903g = e10;
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
