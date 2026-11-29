package gg;

import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.internal.http2.ErrorCode;
import okio.AsyncTimeout;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AsyncTimeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f9322a;

    public x(y yVar) {
        this.f9322a = yVar;
    }

    public final void a() {
        if (exit()) {
            throw newTimeoutException(null);
        }
    }

    @Override // okio.AsyncTimeout
    public final IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.AsyncTimeout
    public final void timedOut() {
        this.f9322a.e(ErrorCode.CANCEL);
        q qVar = this.f9322a.f9324b;
        synchronized (qVar) {
            long j2 = qVar.f9299u;
            long j3 = qVar.f9298t;
            if (j2 < j3) {
                return;
            }
            qVar.f9298t = j3 + 1;
            qVar.f9300v = System.nanoTime() + ((long) 1000000000);
            qVar.f9292h.b(new dg.b(1, androidx.view.e.p(new StringBuilder(), qVar.c, " ping"), qVar), 0L);
        }
    }
}
