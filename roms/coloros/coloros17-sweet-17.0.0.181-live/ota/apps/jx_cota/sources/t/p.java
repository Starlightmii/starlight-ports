package t;

import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f9255b;

    public /* synthetic */ p(ViewGroup viewGroup, int i7) {
        this.f9254a = i7;
        this.f9255b = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9254a) {
            case 0:
                ((MotionLayout) this.f9255b).f971e0.a();
                break;
            case 1:
                ((MotionLayout) this.f9255b).f971e0.a();
                break;
            default:
                this.f9255b.setNestedScrollingEnabled(true);
                break;
        }
    }
}
