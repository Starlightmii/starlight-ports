package s6;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.f3;
import com.google.android.material.R$animator;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class q extends l.k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f9032l = {533, 567, 850, 750};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f9033m = {1267, TarArchiveEntry.MILLIS_PER_SECOND, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final f3 f9034n = new f3(Float.class, "animationFraction", 16);
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f9035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator[] f9036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f9037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9039i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f9040k;

    public q(Context context, r rVar) {
        super(2);
        this.f9038h = 0;
        this.f9040k = null;
        this.f9037g = rVar;
        this.f9036f = new Interpolator[]{AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // l.k
    public final void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // l.k
    public final void l() {
        this.f9038h = 0;
        int iC = pa.e.c(this.f9037g.f8980c[0], ((m) this.f6864a).j);
        int[] iArr = (int[]) this.f6866c;
        iArr[0] = iC;
        iArr[1] = iC;
    }

    @Override // l.k
    public final void m(c cVar) {
        this.f9040k = cVar;
    }

    @Override // l.k
    public final void n() {
        ObjectAnimator objectAnimator = this.f9035e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (((m) this.f6864a).isVisible()) {
            this.f9035e.setFloatValues(this.j, 1.0f);
            this.f9035e.setDuration((long) ((1.0f - this.j) * 1800.0f));
            this.f9035e.start();
        }
    }

    @Override // l.k
    public final void p() {
        ObjectAnimator objectAnimator = this.d;
        f3 f3Var = f9034n;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f3Var, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new p(this, 0));
        }
        if (this.f9035e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f3Var, 1.0f);
            this.f9035e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f9035e.setInterpolator(null);
            this.f9035e.addListener(new p(this, 1));
        }
        this.f9038h = 0;
        int iC = pa.e.c(this.f9037g.f8980c[0], ((m) this.f6864a).j);
        int[] iArr = (int[]) this.f6866c;
        iArr[0] = iC;
        iArr[1] = iC;
        this.d.start();
    }

    @Override // l.k
    public final void r() {
        this.f9040k = null;
    }
}
