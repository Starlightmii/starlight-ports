package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class s implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f2040a;

    public s(t tVar) {
        this.f2040a = tVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        t tVar = this.f2040a;
        tVar.f2043c.setAlpha(iFloatValue);
        tVar.d.setAlpha(iFloatValue);
        tVar.f2057s.invalidate();
    }
}
