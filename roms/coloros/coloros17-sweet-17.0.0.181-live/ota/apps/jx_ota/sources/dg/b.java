package dg;

import gg.k;
import gg.q;
import java.io.IOException;
import java.net.Socket;
import kotlin.jvm.internal.j;
import okhttp3.internal.connection.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i9, String str, Object obj) {
        super(str, true);
        this.f8597e = i9;
        this.f8598f = obj;
    }

    @Override // dg.a
    public final long a() throws Throwable {
        switch (this.f8597e) {
            case 0:
                ((k) this.f8598f).mo43invoke();
                return -1L;
            case 1:
                q qVar = (q) this.f8598f;
                qVar.getClass();
                try {
                    qVar.D.f(2, 0, false);
                    return -1L;
                } catch (IOException e3) {
                    qVar.b(e3);
                    return -1L;
                }
            default:
                l lVar = (l) this.f8598f;
                long jNanoTime = System.nanoTime();
                int i9 = 0;
                long j2 = Long.MIN_VALUE;
                okhttp3.internal.connection.k kVar = null;
                int i10 = 0;
                for (okhttp3.internal.connection.k connection : lVar.d) {
                    j.f(connection, "connection");
                    synchronized (connection) {
                        if (lVar.b(connection, jNanoTime) > 0) {
                            i10++;
                        } else {
                            i9++;
                            long j3 = jNanoTime - connection.f12181q;
                            if (j3 > j2) {
                                kVar = connection;
                                j2 = j3;
                            }
                        }
                    }
                }
                long j4 = lVar.f12182a;
                if (j2 < j4 && i9 <= 5) {
                    if (i9 > 0) {
                        return j4 - j2;
                    }
                    if (i10 > 0) {
                        return j4;
                    }
                    return -1L;
                }
                j.d(kVar);
                synchronized (kVar) {
                    if (!kVar.f12180p.isEmpty()) {
                        return 0L;
                    }
                    if (kVar.f12181q + j2 != jNanoTime) {
                        return 0L;
                    }
                    kVar.f12174j = true;
                    lVar.d.remove(kVar);
                    Socket socket = kVar.d;
                    j.d(socket);
                    cg.b.e(socket);
                    if (!lVar.d.isEmpty()) {
                        return 0L;
                    }
                    c cVar = lVar.f12183b;
                    cVar.getClass();
                    synchronized (cVar.f8599a) {
                        if (cVar.a()) {
                            cVar.f8599a.d(cVar);
                        }
                        break;
                    }
                    return 0L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, String str) {
        super(str, true);
        this.f8597e = 2;
        this.f8598f = lVar;
    }
}
