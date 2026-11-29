package y8;

import com.oplus.epona.Response;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a9.a f10812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8.a f10813b;

    public d(t8.a aVar, a9.a aVar2) {
        this.f10813b = aVar;
        this.f10812a = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a9.a aVar = this.f10812a;
        t8.a aVar2 = this.f10813b;
        t8.a aVar3 = (t8.a) aVar2.f9424b;
        boolean z10 = false;
        try {
            aVar2.B(aVar, true);
        } catch (Exception e10) {
            r9.a.b("Epona->RealCall", "AsyncCall run failed and exception is %s", e10.toString());
            aVar.onReceive(Response.a());
        } finally {
            aVar3.j(this, z10);
        }
    }
}
