package e6;

import android.os.SystemClock;
import com.google.android.material.progressindicator.BaseProgressIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProgressIndicator f8635b;

    public /* synthetic */ b(BaseProgressIndicator baseProgressIndicator, int i9) {
        this.f8634a = i9;
        this.f8635b = baseProgressIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseProgressIndicator baseProgressIndicator = this.f8635b;
        switch (this.f8634a) {
            case 0:
                int i9 = BaseProgressIndicator.f5666r;
                if (baseProgressIndicator.d > 0) {
                    SystemClock.uptimeMillis();
                }
                baseProgressIndicator.setVisibility(0);
                break;
            default:
                int i10 = BaseProgressIndicator.f5666r;
                ((k) baseProgressIndicator.getCurrentDrawable()).e(false, false, true);
                if ((baseProgressIndicator.getProgressDrawable() == null || !baseProgressIndicator.getProgressDrawable().isVisible()) && (baseProgressIndicator.getIndeterminateDrawable() == null || !baseProgressIndicator.getIndeterminateDrawable().isVisible())) {
                    baseProgressIndicator.setVisibility(4);
                }
                baseProgressIndicator.getClass();
                break;
        }
    }
}
