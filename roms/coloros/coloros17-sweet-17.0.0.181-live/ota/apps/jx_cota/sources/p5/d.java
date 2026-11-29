package p5;

import android.animation.ValueAnimator;
import com.coui.appcompat.tablayout.COUISlidingTabStrip;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8201c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ COUISlidingTabStrip f8202e;

    public d(COUISlidingTabStrip cOUISlidingTabStrip, int i7, int i10, int i11, int i12) {
        this.f8202e = cOUISlidingTabStrip;
        this.f8199a = i7;
        this.f8200b = i10;
        this.f8201c = i11;
        this.d = i12;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        v0.a aVar = a.f8185a;
        int i7 = this.f8200b;
        int i10 = this.f8199a;
        int iRound = Math.round((i7 - i10) * animatedFraction) + i10;
        int i11 = this.d;
        int i12 = this.f8201c;
        this.f8202e.e(iRound, Math.round(animatedFraction * (i11 - i12)) + i12);
    }
}
