package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class r2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f870b;

    public /* synthetic */ r2(SearchView searchView, int i9) {
        this.f869a = i9;
        this.f870b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f869a) {
            case 0:
                this.f870b.i();
                break;
            default:
                c0.a aVar = this.f870b.F;
                if (aVar instanceof f3) {
                    aVar.b(null);
                }
                break;
        }
    }
}
