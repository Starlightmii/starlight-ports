package i0;

import android.view.VelocityTracker;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static float a(VelocityTracker velocityTracker, int i7) {
        return velocityTracker.getAxisVelocity(i7);
    }

    public static float b(VelocityTracker velocityTracker, int i7, int i10) {
        return velocityTracker.getAxisVelocity(i7, i10);
    }

    public static boolean c(VelocityTracker velocityTracker, int i7) {
        return velocityTracker.isAxisSupported(i7);
    }
}
