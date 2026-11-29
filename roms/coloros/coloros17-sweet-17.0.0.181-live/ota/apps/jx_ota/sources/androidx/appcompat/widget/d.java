package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f724b;

    public /* synthetic */ d(ActionBarOverlayLayout actionBarOverlayLayout, int i9) {
        this.f723a = i9;
        this.f724b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f723a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f724b;
                actionBarOverlayLayout.e();
                actionBarOverlayLayout.C = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.D);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f724b;
                actionBarOverlayLayout2.e();
                actionBarOverlayLayout2.C = actionBarOverlayLayout2.d.animate().translationY(-actionBarOverlayLayout2.d.getHeight()).setListener(actionBarOverlayLayout2.D);
                break;
        }
    }
}
