package okhttp3.internal.connection;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa.g f12149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AtomicInteger f12150b = new AtomicInteger(0);
    public final /* synthetic */ i c;

    public f(i iVar, aa.g gVar) {
        this.c = iVar;
        this.f12149a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVarDispatcher;
        String strConcat = "OkHttp ".concat(this.c.f12154b.d().i());
        i iVar = this.c;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            iVar.f12156f.enter();
            boolean z10 = false;
            try {
                try {
                    try {
                        this.f12149a.p(iVar, iVar.h());
                        nVarDispatcher = iVar.f12153a.dispatcher();
                    } catch (IOException e3) {
                        e = e3;
                        z10 = true;
                        if (z10) {
                            hg.m mVar = hg.m.f9729a;
                            hg.m mVar2 = hg.m.f9729a;
                            String str = "Callback failure for " + i.b(iVar);
                            mVar2.getClass();
                            hg.m.f(4, str, e);
                        } else {
                            this.f12149a.m(iVar, e);
                        }
                        nVarDispatcher = iVar.f12153a.dispatcher();
                    } catch (Throwable th) {
                        th = th;
                        z10 = true;
                        iVar.cancel();
                        if (!z10) {
                            IOException iOException = new IOException("canceled due to " + th);
                            hg.c.a(iOException, th);
                            this.f12149a.m(iVar, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    iVar.f12153a.dispatcher().b(this);
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
            } catch (Throwable th3) {
                th = th3;
            }
            nVarDispatcher.b(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
