package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f802b;

    public /* synthetic */ m3(Toolbar toolbar, int i7) {
        this.f801a = i7;
        this.f802b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f801a;
        Toolbar toolbar = this.f802b;
        switch (i7) {
            case 0:
                toolbar.collapseActionView();
                break;
            default:
                toolbar.invalidateMenu();
                break;
        }
    }
}
