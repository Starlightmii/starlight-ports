package fg;

import java.io.IOException;
import kotlin.jvm.internal.j;
import okhttp3.internal.connection.k;
import okio.Buffer;
import okio.ForwardingTimeout;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ForwardingTimeout f8955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8956b;
    public final /* synthetic */ g c;

    public a(g gVar) {
        this.c = gVar;
        this.f8955a = new ForwardingTimeout(gVar.f8965a.timeout());
    }

    public final void a() {
        g gVar = this.c;
        int i9 = gVar.c;
        if (i9 == 6) {
            return;
        }
        if (i9 == 5) {
            g.i(gVar, this.f8955a);
            gVar.c = 6;
        } else {
            throw new IllegalStateException("state: " + gVar.c);
        }
    }

    @Override // okio.Source
    public long read(Buffer sink, long j2) throws IOException {
        g gVar = this.c;
        j.g(sink, "sink");
        try {
            return gVar.f8965a.read(sink, j2);
        } catch (IOException e3) {
            ((k) gVar.f8967e).k();
            a();
            throw e3;
        }
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.f8955a;
    }
}
