package g4;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9143b;
    public final a5.c c;
    public final i6.e d;

    public x(int i9, j jVar, a5.c cVar, i6.e eVar) {
        super(i9);
        this.c = cVar;
        this.f9143b = jVar;
        this.d = eVar;
        if (i9 == 2 && jVar.f9106b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // g4.z
    public final void a(Status status) {
        this.d.getClass();
        this.c.c(status.c != null ? new ResolvableApiException(status) : new ApiException(status));
    }

    @Override // g4.z
    public final void b(RuntimeException runtimeException) {
        this.c.c(runtimeException);
    }

    @Override // g4.z
    public final void c(n nVar) throws DeadObjectException {
        a5.c cVar = this.c;
        try {
            j jVar = this.f9143b;
            ((i) ((j) jVar.d).d).accept(nVar.f9112b, cVar);
        } catch (DeadObjectException e3) {
            throw e3;
        } catch (RemoteException e10) {
            a(z.e(e10));
        } catch (RuntimeException e11) {
            cVar.c(e11);
        }
    }

    @Override // g4.z
    public final void d(aa.g gVar, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = (Map) gVar.c;
        a5.c cVar = this.c;
        map.put(cVar, boolValueOf);
        a5.i iVar = cVar.f142a;
        a8.d dVar = new a8.d(gVar, 9, cVar, false);
        iVar.getClass();
        iVar.f153b.f(new a5.f(a5.d.f143a, dVar));
        synchronized (iVar.f152a) {
            try {
                if (iVar.c) {
                    iVar.f153b.g(iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g4.r
    public final boolean f(n nVar) {
        return this.f9143b.f9106b;
    }

    @Override // g4.r
    public final Feature[] g(n nVar) {
        return (Feature[]) this.f9143b.f9105a;
    }
}
