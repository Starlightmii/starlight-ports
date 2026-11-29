package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11060b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f11059a = i9;
        this.f11060b = obj;
    }

    @Override // kotlinx.coroutines.f
    public final void d(Throwable th) {
        switch (this.f11059a) {
            case 0:
                ((sf.b) this.f11060b).invoke(th);
                break;
            default:
                ((h0) this.f11060b).dispose();
                break;
        }
    }

    public final String toString() {
        switch (this.f11059a) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((sf.b) this.f11060b).getClass().getSimpleName() + '@' + a0.j(this) + ']';
            default:
                return "DisposeOnCancel[" + ((h0) this.f11060b) + ']';
        }
    }
}
