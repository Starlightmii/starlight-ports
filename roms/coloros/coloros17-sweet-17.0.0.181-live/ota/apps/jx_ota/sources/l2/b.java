package l2;

import android.graphics.Interpolator;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[] f11311h = {255.0f};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[] f11312i = {0.0f};
    public float[] c;
    public final View d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11316f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f11315e = new Interpolator(1, 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11317g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11313a = ViewConfiguration.getScrollDefaultDelay();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11314b = ViewConfiguration.getScrollBarFadeDuration();

    public b(View view) {
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j2 = this.f11316f;
        View view = this.d;
        if (jCurrentAnimationTimeMillis < j2) {
            if (Math.abs(jCurrentAnimationTimeMillis - j2) >= 50 || view == null) {
                return;
            }
            view.post(this);
            return;
        }
        int i9 = (int) jCurrentAnimationTimeMillis;
        Interpolator interpolator = this.f11315e;
        interpolator.setKeyFrame(0, i9, f11311h);
        interpolator.setKeyFrame(1, i9 + this.f11314b, f11312i);
        this.f11317g = 2;
        view.invalidate();
    }
}
