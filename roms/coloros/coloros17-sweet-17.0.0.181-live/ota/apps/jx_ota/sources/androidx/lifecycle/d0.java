package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1828b;

    public /* synthetic */ d0(Object obj, int i9) {
        this.f1827a = i9;
        this.f1828b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.f1827a) {
            case 0:
                synchronized (((g0) this.f1828b).mDataLock) {
                    obj = ((g0) this.f1828b).mPendingData;
                    ((g0) this.f1828b).mPendingData = g0.NOT_SET;
                    break;
                }
                ((g0) this.f1828b).setValue(obj);
                return;
            default:
                r0 r0Var = (r0) this.f1828b;
                int i9 = r0Var.f1847b;
                b0 b0Var = r0Var.f1849f;
                if (i9 == 0) {
                    r0Var.c = true;
                    b0Var.e(Lifecycle$Event.ON_PAUSE);
                }
                if (r0Var.f1846a == 0 && r0Var.c) {
                    b0Var.e(Lifecycle$Event.ON_STOP);
                    r0Var.d = true;
                    return;
                }
                return;
        }
    }
}
