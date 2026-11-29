package t;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f9159c;
    public final int d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0.c f9161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Interpolator f9162g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9164i;
    public float j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f9167m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o.e f9160e = new o.e(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9163h = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f9166l = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9165k = System.nanoTime();

    public c0(f0.c cVar, n nVar, int i7, int i10, int i11, Interpolator interpolator, int i12, int i13) {
        this.f9167m = false;
        this.f9161f = cVar;
        this.f9159c = nVar;
        this.d = i10;
        if (((ArrayList) cVar.f5640e) == null) {
            cVar.f5640e = new ArrayList();
        }
        ((ArrayList) cVar.f5640e).add(this);
        this.f9162g = interpolator;
        this.f9157a = i12;
        this.f9158b = i13;
        if (i11 == 3) {
            this.f9167m = true;
        }
        this.j = i7 == 0 ? Float.MAX_VALUE : 1.0f / i7;
        a();
    }

    public final void a() {
        boolean z10 = this.f9163h;
        f0.c cVar = this.f9161f;
        Interpolator interpolator = this.f9162g;
        n nVar = this.f9159c;
        int i7 = this.f9158b;
        int i10 = this.f9157a;
        if (!z10) {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.f9165k;
            this.f9165k = jNanoTime;
            float f2 = (((float) (j * 1.0E-6d)) * this.j) + this.f9164i;
            this.f9164i = f2;
            if (f2 >= 1.0f) {
                this.f9164i = 1.0f;
            }
            boolean zE = nVar.e(interpolator == null ? this.f9164i : interpolator.getInterpolation(this.f9164i), jNanoTime, nVar.f9231b, this.f9160e);
            if (this.f9164i >= 1.0f) {
                if (i10 != -1) {
                    nVar.f9231b.setTag(i10, Long.valueOf(System.nanoTime()));
                }
                if (i7 != -1) {
                    nVar.f9231b.setTag(i7, null);
                }
                if (!this.f9167m) {
                    ((ArrayList) cVar.f5641f).add(this);
                }
            }
            if (this.f9164i < 1.0f || zE) {
                ((MotionLayout) cVar.f5638b).invalidate();
                return;
            }
            return;
        }
        long jNanoTime2 = System.nanoTime();
        long j3 = jNanoTime2 - this.f9165k;
        this.f9165k = jNanoTime2;
        float f10 = this.f9164i - (((float) (j3 * 1.0E-6d)) * this.j);
        this.f9164i = f10;
        if (f10 < 0.0f) {
            this.f9164i = 0.0f;
        }
        float interpolation = this.f9164i;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        boolean zE2 = nVar.e(interpolation, jNanoTime2, nVar.f9231b, this.f9160e);
        if (this.f9164i <= 0.0f) {
            if (i10 != -1) {
                nVar.f9231b.setTag(i10, Long.valueOf(System.nanoTime()));
            }
            if (i7 != -1) {
                nVar.f9231b.setTag(i7, null);
            }
            ((ArrayList) cVar.f5641f).add(this);
        }
        if (this.f9164i > 0.0f || zE2) {
            ((MotionLayout) cVar.f5638b).invalidate();
        }
    }

    public final void b() {
        this.f9163h = true;
        int i7 = this.d;
        if (i7 != -1) {
            this.j = i7 == 0 ? Float.MAX_VALUE : 1.0f / i7;
        }
        ((MotionLayout) this.f9161f.f5638b).invalidate();
        this.f9165k = System.nanoTime();
    }
}
