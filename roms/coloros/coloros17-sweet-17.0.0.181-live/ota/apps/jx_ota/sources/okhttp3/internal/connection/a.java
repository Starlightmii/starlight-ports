package okhttp3.internal.connection;

import g4.p;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.k0;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12131a = new a();

    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws IOException {
        eg.f fVar = (eg.f) yVar;
        i iVar = fVar.f8758a;
        iVar.getClass();
        synchronized (iVar) {
            try {
                if (!iVar.f12164t) {
                    throw new IllegalStateException("released");
                }
                if (iVar.f12163s) {
                    throw new IllegalStateException("Check failed.");
                }
                if (iVar.f12162r) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e eVar = iVar.f12159i;
        kotlin.jvm.internal.j.d(eVar);
        OkHttpClient client = iVar.f12153a;
        kotlin.jvm.internal.j.g(client, "client");
        try {
            p pVar = new p(iVar, iVar.f12155e, eVar, eVar.a(fVar.f8761f, fVar.f8762g, fVar.f8763h, client.pingIntervalMillis(), client.retryOnConnectionFailure(), !kotlin.jvm.internal.j.b(fVar.f8760e.f12103b, "GET")).j(client, fVar));
            iVar.f12161p = pVar;
            iVar.f12166v = pVar;
            synchronized (iVar) {
                iVar.f12162r = true;
                iVar.f12163s = true;
            }
            if (iVar.f12165u) {
                throw new IOException("Canceled");
            }
            return eg.f.a(fVar, 0, pVar, null, 0, 0, 0, 61).b(fVar.f8760e);
        } catch (IOException e3) {
            eVar.c(e3);
            throw new RouteException(e3);
        } catch (RouteException e10) {
            eVar.c(e10.getLastConnectException());
            throw e10;
        }
    }
}
