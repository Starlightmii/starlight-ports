package m4;

import com.coui.appcompat.couiswitch.COUISwitch;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISwitch f7156b;

    public /* synthetic */ b(COUISwitch cOUISwitch, int i7) {
        this.f7155a = i7;
        this.f7156b = cOUISwitch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7155a) {
            case 0:
                this.f7156b.performHapticFeedback(302);
                break;
            default:
                this.f7156b.performHapticFeedback(302);
                break;
        }
    }
}
