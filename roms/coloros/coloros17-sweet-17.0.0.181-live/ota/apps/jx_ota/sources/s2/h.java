package s2;

import android.animation.ArgbEvaluator;
import android.graphics.drawable.Drawable;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.progressbar.k;
import g1.j;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ArgbEvaluator f12959j = new ArgbEvaluator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.g f12960a;
    public int c;
    public int d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g1.i f12964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f12965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final COUISwitch f12966i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f12961b = new k(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12962e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12963f = Float.MAX_VALUE;

    public h(Drawable drawable, COUISwitch cOUISwitch, String str, int i9) {
        this.f12965h = drawable;
        this.f12966i = cOUISwitch;
        this.f12960a = new androidx.recyclerview.widget.g(str, 8);
        b();
        this.d = i9;
    }

    public final void a(float f3, boolean z10) {
        b();
        this.f12964g.f(this.f12961b);
        if (z10) {
            this.f12964g.j(this.f12962e);
            this.f12964g.k(f3);
        } else {
            g1.i iVar = this.f12964g;
            if (iVar.f9042i) {
                iVar.k(f3);
                this.f12964g.n();
            }
            c(f3);
        }
        this.f12963f = Float.MAX_VALUE;
    }

    public final void b() {
        if (this.f12964g != null) {
            return;
        }
        g1.i iVar = new g1.i(this, this.f12960a);
        this.f12964g = iVar;
        iVar.x = new j();
    }

    public final void c(float f3) {
        this.f12962e = f3;
        this.c = ((Integer) f12959j.evaluate(f3 / 10000.0f, 0, Integer.valueOf(this.d))).intValue();
        Drawable drawable = this.f12965h;
        if (drawable != null) {
            drawable.invalidateSelf();
        }
        COUISwitch cOUISwitch = this.f12966i;
        if (cOUISwitch != null) {
            cOUISwitch.invalidate();
        }
        float f10 = this.f12962e;
        if (f10 > this.f12963f) {
            this.f12963f = Float.MAX_VALUE;
            if (f10 >= 10000.0f) {
                this.f12964g.a(this.f12961b);
            } else {
                a(0.0f, true);
            }
        }
    }

    public final void d() {
        b();
        this.f12964g.x.a(0.0f);
    }

    public final void e() {
        b();
        this.f12964g.x.b(0.3f);
    }
}
