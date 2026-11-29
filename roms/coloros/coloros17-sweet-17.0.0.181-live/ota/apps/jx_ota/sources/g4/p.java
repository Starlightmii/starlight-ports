package g4;

import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.j0;
import okhttp3.k0;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9125b;
    public final Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9127f;

    public p(e eVar, com.google.android.gms.common.api.c cVar, a aVar) {
        this.f9127f = eVar;
        this.d = null;
        this.f9126e = null;
        this.f9124a = false;
        this.f9125b = cVar;
        this.c = aVar;
    }

    @Override // i4.a
    public void a(ConnectionResult connectionResult) {
        ((e) this.f9127f).f9103m.post(new a5.e(18, this, connectionResult));
    }

    public IOException b(boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            e(iOException);
        }
        okhttp3.r rVar = (okhttp3.r) this.c;
        okhttp3.internal.connection.i call = (okhttp3.internal.connection.i) this.f9125b;
        if (z11) {
            if (iOException != null) {
                rVar.getClass();
                kotlin.jvm.internal.j.g(call, "call");
            } else {
                rVar.getClass();
                kotlin.jvm.internal.j.g(call, "call");
            }
        }
        if (z10) {
            if (iOException != null) {
                rVar.getClass();
                kotlin.jvm.internal.j.g(call, "call");
            } else {
                rVar.getClass();
                kotlin.jvm.internal.j.g(call, "call");
            }
        }
        return call.i(this, z11, z10, iOException);
    }

    public eg.g c(k0 k0Var) throws IOException {
        eg.d dVar = (eg.d) this.f9126e;
        try {
            String strC = k0.c("Content-Type", k0Var);
            long jD = dVar.d(k0Var);
            return new eg.g(strC, jD, Okio.buffer(new okhttp3.internal.connection.d(this, dVar.e(k0Var), jD)));
        } catch (IOException e3) {
            ((okhttp3.r) this.c).getClass();
            okhttp3.internal.connection.i call = (okhttp3.internal.connection.i) this.f9125b;
            kotlin.jvm.internal.j.g(call, "call");
            e(e3);
            throw e3;
        }
    }

    public j0 d(boolean z10) throws IOException {
        try {
            j0 j0VarG = ((eg.d) this.f9126e).g(z10);
            if (j0VarG != null) {
                j0VarG.f12202m = this;
            }
            return j0VarG;
        } catch (IOException e3) {
            ((okhttp3.r) this.c).getClass();
            okhttp3.internal.connection.i call = (okhttp3.internal.connection.i) this.f9125b;
            kotlin.jvm.internal.j.g(call, "call");
            e(e3);
            throw e3;
        }
    }

    public void e(IOException iOException) {
        this.f9124a = true;
        ((okhttp3.internal.connection.e) this.d).c(iOException);
        okhttp3.internal.connection.k kVarH = ((eg.d) this.f9126e).h();
        okhttp3.internal.connection.i call = (okhttp3.internal.connection.i) this.f9125b;
        synchronized (kVarH) {
            try {
                kotlin.jvm.internal.j.g(call, "call");
                if (!(iOException instanceof StreamResetException)) {
                    if (!(kVarH.f12171g != null) || (iOException instanceof ConnectionShutdownException)) {
                        kVarH.f12174j = true;
                        if (kVarH.f12177m == 0) {
                            okhttp3.internal.connection.k.d(call.f12153a, kVarH.f12168b, iOException);
                            kVarH.f12176l++;
                        }
                    }
                } else if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i9 = kVarH.f12178n + 1;
                    kVarH.f12178n = i9;
                    if (i9 > 1) {
                        kVarH.f12174j = true;
                        kVarH.f12176l++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.f12165u) {
                    kVarH.f12174j = true;
                    kVarH.f12176l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(ConnectionResult connectionResult) {
        n nVar = (n) ((e) this.f9127f).f9100j.get((a) this.c);
        if (nVar != null) {
            nVar.p(connectionResult);
        }
    }

    public p(okhttp3.internal.connection.i call, okhttp3.r eventListener, okhttp3.internal.connection.e finder, eg.d dVar) {
        kotlin.jvm.internal.j.g(call, "call");
        kotlin.jvm.internal.j.g(eventListener, "eventListener");
        kotlin.jvm.internal.j.g(finder, "finder");
        this.f9125b = call;
        this.c = eventListener;
        this.d = finder;
        this.f9126e = dVar;
        this.f9127f = dVar.h();
    }
}
