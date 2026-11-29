package i4;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.google.android.gms.common.api.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4.c f9754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a5.c f9755b;
    public final /* synthetic */ b c;

    public h(g4.c cVar, a5.c cVar2, b bVar) {
        this.f9754a = cVar;
        this.f9755b = cVar2;
        this.c = bVar;
    }

    @Override // com.google.android.gms.common.api.k
    public final void a(Status status) {
        com.google.android.gms.common.api.l lVar;
        if (status.f5033a > 0) {
            this.f9755b.a(status.c != null ? new ResolvableApiException(status) : new ApiException(status));
            return;
        }
        g4.c cVar = this.f9754a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        l.f("Result has already been consumed.", !cVar.f5053v);
        try {
            if (!cVar.f5048q.await(0L, timeUnit)) {
                cVar.X(Status.f5031g);
            }
        } catch (InterruptedException unused) {
            cVar.X(Status.f5030f);
        }
        l.f("Result is not ready.", cVar.Y());
        synchronized (cVar.f5047p) {
            l.f("Result has already been consumed.", !cVar.f5053v);
            l.f("Result is not ready.", cVar.Y());
            lVar = cVar.f5051t;
            cVar.f5051t = null;
            cVar.f5053v = true;
        }
        if (cVar.f5050s.getAndSet(null) != null) {
            throw new ClassCastException();
        }
        l.d(lVar);
        this.f9755b.b(this.c.a(lVar));
    }
}
