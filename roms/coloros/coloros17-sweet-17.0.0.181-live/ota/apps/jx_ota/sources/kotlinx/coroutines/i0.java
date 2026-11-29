package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11148f;

    public /* synthetic */ i0(Object obj, int i9) {
        this.f11147e = i9;
        this.f11148f = obj;
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        switch (this.f11147e) {
        }
        return false;
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        switch (this.f11147e) {
            case 0:
                ((h0) this.f11148f).dispose();
                break;
            default:
                ((sf.b) this.f11148f).invoke(th);
                break;
        }
    }
}
