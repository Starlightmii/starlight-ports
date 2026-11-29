package t1;

import android.util.Log;
import com.coui.appcompat.couiswitch.COUISwitch;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISwitch f13121b;

    public /* synthetic */ b(COUISwitch cOUISwitch, int i9) {
        this.f13120a = i9;
        this.f13121b = cOUISwitch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13120a) {
            case 0:
                try {
                    this.f13121b.performHapticFeedback(302);
                } catch (NullPointerException e3) {
                    Log.e("COUISwitch", "performHapticFeedback exception:" + e3.getMessage());
                    return;
                }
                break;
            default:
                this.f13121b.performHapticFeedback(302);
                break;
        }
    }
}
