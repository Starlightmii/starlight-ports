package a2;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import com.coui.appcompat.edittext.COUICodeInputView;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.coui.appcompat.animation.b f59n = new com.coui.appcompat.animation.b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f60a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f61b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f62e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f63f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f64g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f65h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f66i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f67j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f68k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f69l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public COUICodeInputView.CodeItemView f70m;

    public final void a(String str, boolean z10) {
        ValueAnimator valueAnimator;
        this.f69l = str;
        this.f68k = z10;
        boolean z11 = this.f66i;
        if (z11 && (valueAnimator = this.f60a) != null && z11) {
            valueAnimator.cancel();
        }
        if (z10) {
            float f3 = this.f63f;
            if (f3 <= 0.0f || f3 >= 1.0f) {
                this.d = 0.0f;
            } else {
                this.d = f3;
            }
            this.f62e = 1.0f;
            this.c = 0.6f;
        } else {
            float f10 = this.f63f;
            if (f10 <= 0.0f || f10 >= 1.0f) {
                this.d = 1.0f;
            } else {
                this.d = f10;
            }
            this.f62e = 0.0f;
            this.c = 1.0f;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", this.c, 1.0f), PropertyValuesHolder.ofFloat("alphaHolder", this.d, this.f62e));
        this.f60a = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setDuration(100L);
        this.f60a.setStartDelay(z10 ? 0L : 33L);
        this.f60a.setInterpolator(f59n);
        this.f60a.addUpdateListener(new e(this, 0));
        this.f60a.addListener(new f(this, 0));
        this.f60a.start();
        this.f66i = true;
        this.f63f = this.d;
        this.f64g = this.c;
    }
}
