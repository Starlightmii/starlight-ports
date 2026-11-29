package e6;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.g3;
import com.google.android.material.R$animator;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c7.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f8691l = {533, 567, 850, 750};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f8692m = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g3 f8693n = new g3(Float.class, "animationFraction", 12);
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f8694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator[] f8695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f8696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f8700k;

    public q(Context context, r rVar) {
        super(2);
        this.f8697h = 0;
        this.f8700k = null;
        this.f8696g = rVar;
        this.f8695f = new Interpolator[]{AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R$animator.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // c7.h
    public final void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // c7.h
    public final void n() {
        this.f8697h = 0;
        int iG = e9.a.g(this.f8696g.c[0], ((m) this.f2750a).f8677j);
        int[] iArr = (int[]) this.c;
        iArr[0] = iG;
        iArr[1] = iG;
    }

    @Override // c7.h
    public final void r(c cVar) {
        this.f8700k = cVar;
    }

    @Override // c7.h
    public final void s() {
        ObjectAnimator objectAnimator = this.f8694e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (((m) this.f2750a).isVisible()) {
            this.f8694e.setFloatValues(this.f8699j, 1.0f);
            this.f8694e.setDuration((long) ((1.0f - this.f8699j) * 1800.0f));
            this.f8694e.start();
        }
    }

    @Override // c7.h
    public final void t() {
        ObjectAnimator objectAnimator = this.d;
        g3 g3Var = f8693n;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, g3Var, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new p(this, 0));
        }
        if (this.f8694e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, g3Var, 1.0f);
            this.f8694e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f8694e.setInterpolator(null);
            this.f8694e.addListener(new p(this, 1));
        }
        this.f8697h = 0;
        int iG = e9.a.g(this.f8696g.c[0], ((m) this.f2750a).f8677j);
        int[] iArr = (int[]) this.c;
        iArr[0] = iG;
        iArr[1] = iG;
        this.d.start();
    }

    @Override // c7.h
    public final void v() {
        this.f8700k = null;
    }
}
