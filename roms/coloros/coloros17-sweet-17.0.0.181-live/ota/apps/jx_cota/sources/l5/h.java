package l5;

import android.animation.ArgbEvaluator;
import android.graphics.drawable.Drawable;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.progressbar.m;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final ArgbEvaluator j = new ArgbEvaluator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6995c;
    public int d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y3.h f6998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f6999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final COUISwitch f7000i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f6994b = new m(1, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6996e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6997f = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.f f6993a = new androidx.recyclerview.widget.f(5);

    public h(Drawable drawable, COUISwitch cOUISwitch, String str, int i7) {
        this.f6999h = drawable;
        this.f7000i = cOUISwitch;
        b();
        this.d = i7;
    }

    public final void a(float f2, boolean z10) {
        b();
        this.f6998g.f(this.f6994b);
        if (z10) {
            this.f6998g.j(this.f6996e);
            this.f6998g.k(f2);
        } else {
            y3.h hVar = this.f6998g;
            if (hVar.f10770h) {
                hVar.k(f2);
                this.f6998g.n();
            }
            c(f2);
        }
        this.f6997f = Float.MAX_VALUE;
    }

    public final void b() {
        if (this.f6998g != null) {
            return;
        }
        y3.h hVar = new y3.h(this, this.f6993a);
        this.f6998g = hVar;
        hVar.f10778y = new y3.i();
    }

    public final void c(float f2) {
        this.f6996e = f2;
        this.f6995c = ((Integer) j.evaluate(f2 / 10000.0f, 0, Integer.valueOf(this.d))).intValue();
        Drawable drawable = this.f6999h;
        if (drawable != null) {
            drawable.invalidateSelf();
        }
        COUISwitch cOUISwitch = this.f7000i;
        if (cOUISwitch != null) {
            cOUISwitch.invalidate();
        }
        float f10 = this.f6996e;
        if (f10 > this.f6997f) {
            this.f6997f = Float.MAX_VALUE;
            if (f10 >= 10000.0f) {
                this.f6998g.a(this.f6994b);
            } else {
                a(0.0f, true);
            }
        }
    }

    public final void d() {
        b();
        this.f6998g.f10778y.a(0.0f);
    }

    public final void e() {
        b();
        this.f6998g.f10778y.b(0.3f);
    }
}
