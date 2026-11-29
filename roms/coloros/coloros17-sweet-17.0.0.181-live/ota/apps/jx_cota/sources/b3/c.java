package b3;

import android.util.Log;
import com.bumptech.glide.manager.n;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import r8.y;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f2526b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v2.c f2528e;
    public final y d = new y(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2527c = 262144000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2525a = new i(2);

    public c(File file) {
        this.f2526b = file;
    }

    public final synchronized v2.c a() {
        try {
            if (this.f2528e == null) {
                this.f2528e = v2.c.G(this.f2526b, this.f2527c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2528e;
    }

    @Override // b3.a
    public final File j(x2.f fVar) {
        String strF = this.f2525a.f(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strF + " for for Key: " + fVar);
        }
        try {
            y8.c cVarE = a().E(strF);
            if (cVarE != null) {
                return ((File[]) cVarE.f10811b)[0];
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // b3.a
    public final void n(x2.f fVar, t8.a aVar) {
        b bVar;
        String strF = this.f2525a.f(fVar);
        y yVar = this.d;
        synchronized (yVar) {
            bVar = (b) ((HashMap) yVar.f8691b).get(strF);
            if (bVar == null) {
                n1.d dVar = (n1.d) yVar.f8692c;
                synchronized (((ArrayDeque) dVar.f7224b)) {
                    bVar = (b) ((ArrayDeque) dVar.f7224b).poll();
                }
                if (bVar == null) {
                    bVar = new b();
                }
                ((HashMap) yVar.f8691b).put(strF, bVar);
            }
            bVar.f2524b++;
        }
        bVar.f2523a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strF + " for for Key: " + fVar);
            }
            try {
                v2.c cVarA = a();
                if (cVarA.E(strF) != null) {
                    this.d.n(strF);
                    return;
                }
                n nVarO = cVarA.o(strF);
                if (nVarO == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(strF));
                }
                try {
                    if (((x2.b) aVar.f9424b).a(aVar.f9425c, nVarO.b(), (x2.i) aVar.d)) {
                        v2.c.b((v2.c) nVarO.d, nVarO, true);
                        nVarO.f2987a = true;
                    }
                    if (!nVarO.f2987a) {
                        try {
                            nVarO.a();
                        } catch (IOException unused) {
                        }
                    }
                    this.d.n(strF);
                } catch (Throwable th) {
                    if (!nVarO.f2987a) {
                        try {
                            nVarO.a();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
        } catch (Throwable th2) {
            this.d.n(strF);
            throw th2;
        }
    }
}
