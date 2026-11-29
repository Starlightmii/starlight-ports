package s6;

import android.animation.ObjectAnimator;
import androidx.appcompat.widget.f3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o extends l.k {
    public static final f3 j = new f3(Float.class, "animationFraction", 15);
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v0.a f9025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f9026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9029i;

    public o(r rVar) {
        super(3);
        this.f9027g = 1;
        this.f9026f = rVar;
        this.f9025e = new v0.a(1);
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
        this.f9028h = true;
        this.f9027g = 1;
        Arrays.fill((int[]) this.f6866c, pa.e.c(this.f9026f.f8980c[0], ((m) this.f6864a).j));
    }

    @Override // l.k
    public final void m(c cVar) {
    }

    @Override // l.k
    public final void n() {
    }

    @Override // l.k
    public final void p() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, j, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new androidx.appcompat.widget.d(12, this));
        }
        this.f9028h = true;
        this.f9027g = 1;
        Arrays.fill((int[]) this.f6866c, pa.e.c(this.f9026f.f8980c[0], ((m) this.f6864a).j));
        this.d.start();
    }

    @Override // l.k
    public final void r() {
    }
}
