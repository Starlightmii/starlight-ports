package zb;

import ac.e;
import ac.f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f13812b;

    public final void a(a aVar) {
        long j2 = this.f13811a;
        f fVar = new f();
        fVar.f228a = j2;
        fVar.f229b = aVar;
        this.f13812b = fVar;
        e eVarA = e.a();
        synchronized (eVarA) {
            eVarA.c.add(this);
        }
    }
}
