package g4;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f9142b;

    public w(c cVar) {
        super(1);
        this.f9142b = cVar;
    }

    @Override // g4.z
    public final void a(Status status) {
        try {
            this.f9142b.b0(status);
        } catch (IllegalStateException e3) {
            Log.w("ApiCallRunner", "Exception reporting failure", e3);
        }
    }

    @Override // g4.z
    public final void b(RuntimeException runtimeException) {
        try {
            this.f9142b.b0(new Status(10, dc.a.e(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e3) {
            Log.w("ApiCallRunner", "Exception reporting failure", e3);
        }
    }

    @Override // g4.z
    public final void c(n nVar) throws DeadObjectException {
        try {
            c cVar = this.f9142b;
            com.google.android.gms.common.api.c cVar2 = nVar.f9112b;
            cVar.getClass();
            try {
                cVar.a0(cVar2);
            } catch (DeadObjectException e3) {
                cVar.b0(new Status(8, e3.getLocalizedMessage(), null, null));
                throw e3;
            } catch (RemoteException e10) {
                cVar.b0(new Status(8, e10.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e11) {
            b(e11);
        }
    }

    @Override // g4.z
    public final void d(aa.g gVar, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = (Map) gVar.f195b;
        c cVar = this.f9142b;
        map.put(cVar, boolValueOf);
        cVar.V(new k(gVar, cVar));
    }
}
