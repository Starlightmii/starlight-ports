package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2032b;

    public /* synthetic */ q(int i7, Object obj) {
        this.f2031a = i7;
        this.f2032b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2032b;
        switch (this.f2031a) {
            case 0:
                t tVar = (t) obj;
                int i7 = tVar.A;
                ValueAnimator valueAnimator = tVar.f2064z;
                if (i7 == 1) {
                    valueAnimator.cancel();
                } else if (i7 != 2) {
                }
                tVar.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            default:
                ((StaggeredGridLayoutManager) obj).E0();
                break;
        }
    }
}
