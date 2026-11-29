package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f839b;

    public /* synthetic */ o3(Toolbar toolbar, int i9) {
        this.f838a = i9;
        this.f839b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f838a;
        Toolbar toolbar = this.f839b;
        switch (i9) {
            case 0:
                toolbar.collapseActionView();
                break;
            default:
                toolbar.invalidateMenu();
                break;
        }
    }
}
