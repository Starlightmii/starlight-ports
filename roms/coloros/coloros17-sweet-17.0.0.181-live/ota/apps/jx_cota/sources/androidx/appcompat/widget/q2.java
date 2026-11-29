package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class q2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f841b;

    public /* synthetic */ q2(SearchView searchView, int i7) {
        this.f840a = i7;
        this.f841b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f840a) {
            case 0:
                this.f841b.i();
                break;
            default:
                n0.b bVar = this.f841b.f605z;
                if (bVar instanceof e3) {
                    bVar.b(null);
                }
                break;
        }
    }
}
