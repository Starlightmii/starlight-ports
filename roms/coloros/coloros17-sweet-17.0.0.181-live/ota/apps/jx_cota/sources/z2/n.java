package z2;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f10981h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r7.b f10982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x6.a f10983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3.e f10984c;
    public final m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0.g f10985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.material.slider.a f10986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t8.a f10987g;

    public n(b3.e eVar, r7.c cVar, c3.e eVar2, c3.e eVar3, c3.e eVar4, c3.e eVar5) throws Throwable {
        this.f10984c = eVar;
        a.a aVar = new a.a(cVar);
        t8.a aVar2 = new t8.a();
        this.f10987g = aVar2;
        synchronized (this) {
            try {
                synchronized (aVar2) {
                    try {
                        try {
                            aVar2.d = this;
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                }
                this.f10983b = new x6.a();
                this.f10982a = new r7.b(13);
                this.d = new m(eVar2, eVar3, eVar4, eVar5, this, this);
                this.f10986f = new com.google.android.material.slider.a(aVar);
                this.f10985e = new g0.g();
                eVar.d = this;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static void c(String str, long j, s sVar) {
        StringBuilder sbB = n.f.b(str, " in ");
        sbB.append(s3.i.a(j));
        sbB.append("ms, key: ");
        sbB.append(sVar);
        Log.v("Engine", sbB.toString());
    }

    public static void f(z zVar) {
        if (!(zVar instanceof t)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((t) zVar).b();
    }

    public final t8.a a(com.bumptech.glide.e eVar, Object obj, x2.f fVar, int i7, int i10, Class cls, Class cls2, com.bumptech.glide.f fVar2, l lVar, s3.c cVar, boolean z10, boolean z11, x2.i iVar, boolean z12, boolean z13, o3.f fVar3, s3.f fVar4) {
        long jElapsedRealtimeNanos;
        if (f10981h) {
            int i11 = s3.i.f8868b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.f10983b.getClass();
        s sVar = new s(obj, fVar, i7, i10, cVar, cls, cls2, iVar);
        synchronized (this) {
            try {
                t tVarB = b(sVar, z12, jElapsedRealtimeNanos);
                if (tVarB == null) {
                    return g(eVar, obj, fVar, i7, i10, cls, cls2, fVar2, lVar, cVar, z10, z11, iVar, z12, z13, fVar3, fVar4, sVar, jElapsedRealtimeNanos);
                }
                fVar3.j(tVarB, 5, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t b(s sVar, boolean z10, long j) {
        t tVar;
        Object obj;
        n nVar;
        s sVar2;
        t tVar2;
        if (z10) {
            t8.a aVar = this.f10987g;
            synchronized (aVar) {
                a aVar2 = (a) ((HashMap) aVar.f9424b).get(sVar);
                if (aVar2 == null) {
                    tVar = null;
                } else {
                    tVar = (t) aVar2.get();
                    if (tVar == null) {
                        aVar.f(aVar2);
                    }
                }
            }
            if (tVar != null) {
                tVar.a();
            }
            if (tVar != null) {
                if (f10981h) {
                    c("Loaded resource from active resources", j, sVar);
                }
                return tVar;
            }
            b3.e eVar = this.f10984c;
            synchronized (eVar) {
                s3.j jVar = (s3.j) eVar.f8871a.remove(sVar);
                if (jVar == null) {
                    obj = null;
                } else {
                    eVar.f8873c -= (long) jVar.f8870b;
                    obj = jVar.f8869a;
                }
            }
            z zVar = (z) obj;
            if (zVar == null) {
                nVar = this;
                sVar2 = sVar;
                tVar2 = null;
            } else if (zVar instanceof t) {
                tVar2 = (t) zVar;
                nVar = this;
                sVar2 = sVar;
            } else {
                nVar = this;
                sVar2 = sVar;
                tVar2 = new t(zVar, true, true, sVar2, nVar);
            }
            if (tVar2 != null) {
                tVar2.a();
                nVar.f10987g.d(sVar2, tVar2);
            }
            if (tVar2 != null) {
                if (f10981h) {
                    c("Loaded resource from cache", j, sVar2);
                }
                return tVar2;
            }
        }
        return null;
    }

    public final synchronized void d(r rVar, s sVar, t tVar) {
        if (tVar != null) {
            try {
                if (tVar.f11022a) {
                    this.f10987g.d(sVar, tVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r7.b bVar = this.f10982a;
        bVar.getClass();
        rVar.getClass();
        HashMap map = (HashMap) bVar.f8510a;
        if (rVar.equals(map.get(sVar))) {
            map.remove(sVar);
        }
    }

    public final void e(s sVar, t tVar) {
        t8.a aVar = this.f10987g;
        synchronized (aVar) {
            a aVar2 = (a) ((HashMap) aVar.f9424b).remove(sVar);
            if (aVar2 != null) {
                aVar2.f10893c = null;
                aVar2.clear();
            }
        }
        if (tVar.f11022a) {
        } else {
            this.f10985e.c(tVar, false);
        }
    }

    public final t8.a g(com.bumptech.glide.e eVar, Object obj, x2.f fVar, int i7, int i10, Class cls, Class cls2, com.bumptech.glide.f fVar2, l lVar, s3.c cVar, boolean z10, boolean z11, x2.i iVar, boolean z12, boolean z13, o3.f fVar3, s3.f fVar4, s sVar, long j) {
        c3.e eVar2;
        r rVar = (r) ((HashMap) this.f10982a.f8510a).get(sVar);
        if (rVar != null) {
            rVar.a(fVar3, fVar4);
            if (f10981h) {
                c("Added to existing load", j, sVar);
            }
            return new t8.a(this, fVar3, rVar);
        }
        r rVar2 = (r) this.d.f10980g.c();
        synchronized (rVar2) {
            rVar2.f11003k = sVar;
            rVar2.f11004l = z12;
            rVar2.f11005m = z13;
        }
        com.google.android.material.slider.a aVar = this.f10986f;
        j jVar = (j) ((t8.a) aVar.f4670c).c();
        int i11 = aVar.f4668a;
        aVar.f4668a = i11 + 1;
        g gVar = jVar.f10944a;
        gVar.f10927c = eVar;
        gVar.d = obj;
        gVar.f10936n = fVar;
        gVar.f10928e = i7;
        gVar.f10929f = i10;
        gVar.f10938p = lVar;
        gVar.f10930g = cls;
        gVar.f10931h = jVar.d;
        gVar.f10933k = cls2;
        gVar.f10937o = fVar2;
        gVar.f10932i = iVar;
        gVar.j = cVar;
        gVar.f10939q = z10;
        gVar.f10940r = z11;
        jVar.f10950h = eVar;
        jVar.f10951i = fVar;
        jVar.j = fVar2;
        jVar.f10952k = sVar;
        jVar.f10953l = i7;
        jVar.f10954m = i10;
        jVar.f10955n = lVar;
        jVar.f10956o = iVar;
        jVar.f10957p = rVar2;
        jVar.f10958q = i11;
        jVar.D = 1;
        jVar.f10960s = obj;
        r7.b bVar = this.f10982a;
        bVar.getClass();
        ((HashMap) bVar.f8510a).put(sVar, rVar2);
        rVar2.a(fVar3, fVar4);
        synchronized (rVar2) {
            rVar2.f11012t = jVar;
            int iH = jVar.h(1);
            if (iH == 2 || iH == 3) {
                eVar2 = rVar2.f11000g;
            } else {
                eVar2 = rVar2.f11005m ? rVar2.f11002i : rVar2.f11001h;
            }
            eVar2.execute(jVar);
        }
        if (f10981h) {
            c("Started new load", j, sVar);
        }
        return new t8.a(this, fVar3, rVar2);
    }
}
