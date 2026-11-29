package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes.dex */
public class r extends ta.a implements ca.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ca.i f6780c;

    public r(aa.k kVar, ca.i iVar) {
        super(kVar, true);
        this.f6780c = iVar;
    }

    @Override // ta.u0
    public void a(Object obj) {
        a.b(x1.j.i(this.f6780c), ta.t.j(obj));
    }

    @Override // ta.u0
    public void d(Object obj) {
        this.f6780c.resumeWith(ta.t.j(obj));
    }

    @Override // ca.d
    public final ca.d getCallerFrame() {
        ca.i iVar = this.f6780c;
        if (iVar != null) {
            return iVar;
        }
        return null;
    }

    @Override // ta.u0
    public final boolean y() {
        return true;
    }
}
