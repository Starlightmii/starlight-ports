package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f712b;

    public /* synthetic */ e(ActionBarOverlayLayout actionBarOverlayLayout, int i7) {
        this.f711a = i7;
        this.f712b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f711a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f712b;
                actionBarOverlayLayout.e();
                actionBarOverlayLayout.f508w = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f509x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f712b;
                actionBarOverlayLayout2.e();
                actionBarOverlayLayout2.f508w = actionBarOverlayLayout2.d.animate().translationY(-actionBarOverlayLayout2.d.getHeight()).setListener(actionBarOverlayLayout2.f509x);
                break;
        }
    }
}
