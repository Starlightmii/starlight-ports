package s4;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import com.coui.appcompat.edittext.COUICodeInputView;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x3.b f8892n = new x3.b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f8893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f8894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8895c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8900i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f8902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public COUICodeInputView.CodeItemView f8903m;

    public final void a(String str, boolean z10) {
        ValueAnimator valueAnimator;
        this.f8902l = str;
        this.f8901k = z10;
        boolean z11 = this.f8900i;
        if (z11 && (valueAnimator = this.f8893a) != null && z11) {
            valueAnimator.cancel();
        }
        if (z10) {
            float f2 = this.f8897f;
            if (f2 <= 0.0f || f2 >= 1.0f) {
                this.d = 0.0f;
            } else {
                this.d = f2;
            }
            this.f8896e = 1.0f;
            this.f8895c = 0.6f;
        } else {
            float f10 = this.f8897f;
            if (f10 <= 0.0f || f10 >= 1.0f) {
                this.d = 1.0f;
            } else {
                this.d = f10;
            }
            this.f8896e = 0.0f;
            this.f8895c = 1.0f;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", this.f8895c, 1.0f), PropertyValuesHolder.ofFloat("alphaHolder", this.d, this.f8896e));
        this.f8893a = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setDuration(100L);
        this.f8893a.setStartDelay(z10 ? 0L : 33L);
        this.f8893a.setInterpolator(f8892n);
        this.f8893a.addUpdateListener(new d(this, 0));
        this.f8893a.addListener(new e(this, 0));
        this.f8893a.start();
        this.f8900i = true;
        this.f8897f = this.d;
        this.f8898g = this.f8895c;
    }
}
