package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import com.heytap.msp.okipc.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2232b;

    public /* synthetic */ u(Object obj, int i9) {
        this.f2231a = i9;
        this.f2232b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2232b;
        switch (this.f2231a) {
            case 0:
                x xVar = (x) obj;
                int i9 = xVar.A;
                ValueAnimator valueAnimator = xVar.f2262z;
                if (i9 == 1) {
                    valueAnimator.cancel();
                } else if (i9 != 2) {
                }
                xVar.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(Constants.STATUS_INTER_ERROR);
                valueAnimator.start();
                break;
            default:
                ((StaggeredGridLayoutManager) obj).F0();
                break;
        }
    }
}
