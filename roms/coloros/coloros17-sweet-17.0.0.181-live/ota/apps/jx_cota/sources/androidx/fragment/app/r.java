package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f1591b;

    public /* synthetic */ r(Fragment fragment, int i7) {
        this.f1590a = i7;
        this.f1591b = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1590a) {
            case 0:
                this.f1591b.startPostponedEnterTransition();
                break;
            default:
                this.f1591b.callStartTransitionListener(false);
                break;
        }
    }
}
