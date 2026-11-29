package androidx.fragment.app;

import androidx.window.layout.WindowLayoutInfo;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements h0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1653b;

    public /* synthetic */ z(int i7, Object obj) {
        this.f1652a = i7;
        this.f1653b = obj;
    }

    @Override // h0.a
    public final void accept(Object obj) {
        switch (this.f1652a) {
            case 0:
                ((FragmentActivity) this.f1653b).f1446s.a();
                return;
            case 1:
                ((FragmentActivity) this.f1653b).f1446s.a();
                return;
            default:
                WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
                ka.i.d(windowLayoutInfo, "info");
                va.f fVar = (va.f) this.f1653b;
                n1.c cVarB = fVar.b(windowLayoutInfo);
                if (cVarB == va.c.f9878b) {
                    return;
                }
                if (cVarB == va.c.f9879c) {
                    fVar.f9880a.j();
                    return;
                } else {
                    throw new IllegalStateException(("trySend returned " + cVarB).toString());
                }
        }
    }
}
