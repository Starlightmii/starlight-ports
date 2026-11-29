package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dg.c f12183b;
    public final dg.b c;
    public final ConcurrentLinkedQueue d;

    public l(dg.d taskRunner, TimeUnit timeUnit) {
        kotlin.jvm.internal.j.g(taskRunner, "taskRunner");
        this.f12182a = timeUnit.toNanos(5L);
        this.f12183b = taskRunner.e();
        this.c = new dg.b(this, androidx.view.e.p(new StringBuilder(), cg.b.f2951g, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    public final boolean a(okhttp3.a aVar, i call, ArrayList arrayList, boolean z10) {
        kotlin.jvm.internal.j.g(call, "call");
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            k connection = (k) it.next();
            kotlin.jvm.internal.j.f(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    if (!(connection.f12171g != null)) {
                        continue;
                    }
                }
                if (connection.h(aVar, arrayList)) {
                    call.c(connection);
                    return true;
                }
            }
        }
    }

    public final int b(k kVar, long j2) {
        byte[] bArr = cg.b.f2947a;
        ArrayList arrayList = kVar.f12180p;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i9);
            if (reference.get() != null) {
                i9++;
            } else {
                String message = "A connection to " + kVar.f12168b.f12236a.f12075i + " was leaked. Did you forget to close a response body?";
                hg.m mVar = hg.m.f9729a;
                hg.m mVar2 = hg.m.f9729a;
                Throwable th = ((g) reference).f12151a;
                mVar2.getClass();
                kotlin.jvm.internal.j.g(message, "message");
                if (th == null) {
                    message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
                }
                hg.m.f(5, message, th);
                arrayList.remove(i9);
                kVar.f12174j = true;
                if (arrayList.isEmpty()) {
                    kVar.f12181q = j2 - this.f12182a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
