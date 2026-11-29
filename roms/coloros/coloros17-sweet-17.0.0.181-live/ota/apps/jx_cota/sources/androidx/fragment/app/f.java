package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1511b;

    public /* synthetic */ f(int i7, Object obj) {
        this.f1510a = i7;
        this.f1511b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1510a) {
            case 0:
                g gVar = (g) this.f1511b;
                gVar.f1518b.endViewTransition(gVar.f1519c);
                gVar.d.a();
                break;
            case 1:
                z0.a((ArrayList) this.f1511b, 4);
                break;
            case 2:
                q qVar = (q) this.f1511b;
                qVar.mOnDismissListener.onDismiss(qVar.mDialog);
                break;
            case 3:
                ((m) this.f1511b).d();
                break;
            default:
                ((p0) this.f1511b).x(true);
                break;
        }
    }
}
