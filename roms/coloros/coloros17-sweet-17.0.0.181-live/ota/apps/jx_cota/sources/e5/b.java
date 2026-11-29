package e5;

import android.graphics.Interpolator;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[] f5574h = {255.0f};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[] f5575i = {0.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f5578c;
    public final View d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5580f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f5579e = new Interpolator(1, 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5581g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5576a = ViewConfiguration.getScrollDefaultDelay();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5577b = ViewConfiguration.getScrollBarFadeDuration();

    public b(View view) {
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j = this.f5580f;
        View view = this.d;
        if (jCurrentAnimationTimeMillis < j) {
            if (Math.abs(jCurrentAnimationTimeMillis - j) >= 50 || view == null) {
                return;
            }
            view.post(this);
            return;
        }
        int i7 = (int) jCurrentAnimationTimeMillis;
        Interpolator interpolator = this.f5579e;
        interpolator.setKeyFrame(0, i7, f5574h);
        interpolator.setKeyFrame(1, i7 + this.f5577b, f5575i);
        this.f5581g = 2;
        view.invalidate();
    }
}
