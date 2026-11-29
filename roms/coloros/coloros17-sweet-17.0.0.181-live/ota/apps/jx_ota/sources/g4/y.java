package g4;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class y extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a5.c f9144b;

    public y(a5.c cVar) {
        super(4);
        this.f9144b = cVar;
    }

    @Override // g4.z
    public final void a(Status status) {
        this.f9144b.c(new ApiException(status));
    }

    @Override // g4.z
    public final void b(RuntimeException runtimeException) {
        this.f9144b.c(runtimeException);
    }

    @Override // g4.z
    public final void c(n nVar) throws DeadObjectException {
        try {
            h(nVar);
        } catch (DeadObjectException e3) {
            a(z.e(e3));
            throw e3;
        } catch (RemoteException e10) {
            a(z.e(e10));
        } catch (RuntimeException e11) {
            this.f9144b.c(e11);
        }
    }

    @Override // g4.z
    public final /* bridge */ /* synthetic */ void d(aa.g gVar, boolean z10) {
    }

    @Override // g4.r
    public final boolean f(n nVar) {
        if (nVar.f9114f.get(null) == null) {
            return false;
        }
        throw new ClassCastException();
    }

    @Override // g4.r
    public final Feature[] g(n nVar) {
        if (nVar.f9114f.get(null) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    public final void h(n nVar) {
        if (nVar.f9114f.remove(null) != null) {
            throw new ClassCastException();
        }
        a5.c cVar = this.f9144b;
        Boolean bool = Boolean.FALSE;
        a5.i iVar = cVar.f142a;
        synchronized (iVar.f152a) {
            try {
                if (iVar.c) {
                    return;
                }
                iVar.c = true;
                iVar.d = bool;
                iVar.f153b.g(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
