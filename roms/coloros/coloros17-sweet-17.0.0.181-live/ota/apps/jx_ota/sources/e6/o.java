package e6;

import a2.y;
import android.animation.ObjectAnimator;
import androidx.appcompat.widget.g3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o extends c7.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g3 f8683j = new g3(Float.class, "animationFraction", 11);
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0.a f8684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f8685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8688i;

    public o(r rVar) {
        super(3);
        this.f8686g = 1;
        this.f8685f = rVar;
        this.f8684e = new g0.a();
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
        this.f8687h = true;
        this.f8686g = 1;
        Arrays.fill((int[]) this.c, e9.a.g(this.f8685f.c[0], ((m) this.f2750a).f8677j));
    }

    @Override // c7.h
    public final void r(c cVar) {
    }

    @Override // c7.h
    public final void s() {
    }

    @Override // c7.h
    public final void t() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8683j, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new y(this, 6));
        }
        this.f8687h = true;
        this.f8686g = 1;
        Arrays.fill((int[]) this.c, e9.a.g(this.f8685f.c[0], ((m) this.f2750a).f8677j));
        this.d.start();
    }

    @Override // c7.h
    public final void v() {
    }
}
