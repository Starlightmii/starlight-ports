package p5;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.coui.appcompat.tablayout.COUISlidingTabStrip;
import com.coui.appcompat.tablayout.COUITabView;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f8186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArgbEvaluator f8187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8188c;
    public final /* synthetic */ COUITabView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f8193i;
    public final /* synthetic */ int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ COUISlidingTabStrip f8195l;

    public b(COUISlidingTabStrip cOUISlidingTabStrip, TextView textView, ArgbEvaluator argbEvaluator, int i7, COUITabView cOUITabView, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f8195l = cOUISlidingTabStrip;
        this.f8186a = textView;
        this.f8187b = argbEvaluator;
        this.f8188c = i7;
        this.d = cOUITabView;
        this.f8189e = i10;
        this.f8190f = i11;
        this.f8191g = i12;
        this.f8192h = i13;
        this.f8193i = i14;
        this.j = i15;
        this.f8194k = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i7;
        int i10;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Integer numValueOf = Integer.valueOf(this.f8188c);
        COUISlidingTabStrip cOUISlidingTabStrip = this.f8195l;
        Integer numValueOf2 = Integer.valueOf(cOUISlidingTabStrip.f3983x.O);
        ArgbEvaluator argbEvaluator = this.f8187b;
        this.f8186a.setTextColor(((Integer) argbEvaluator.evaluate(animatedFraction, numValueOf, numValueOf2)).intValue());
        COUITabView cOUITabView = this.d;
        if (cOUITabView != null && cOUITabView.getTextView() != null) {
            cOUITabView.getTextView().setTextColor(((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.f8189e), Integer.valueOf(cOUISlidingTabStrip.f3983x.N))).intValue());
        }
        if (cOUISlidingTabStrip.f3972m == 0.0f) {
            cOUISlidingTabStrip.f3972m = animatedFraction;
        }
        float f2 = animatedFraction - cOUISlidingTabStrip.f3972m;
        int i11 = this.f8193i;
        int i12 = this.f8192h;
        if (f2 > 0.0f) {
            int i13 = this.f8190f;
            int i14 = this.f8191g;
            i7 = (int) ((i12 * animatedFraction) + (i13 - i14));
            i10 = (int) ((i11 * animatedFraction) + i14);
        } else {
            int i15 = this.j;
            int i16 = this.f8194k;
            float f10 = 1.0f - animatedFraction;
            i7 = (int) ((i15 - i16) - (i12 * f10));
            i10 = (int) (i16 - (i11 * f10));
        }
        cOUISlidingTabStrip.e(i10, i7 + i10);
    }
}
