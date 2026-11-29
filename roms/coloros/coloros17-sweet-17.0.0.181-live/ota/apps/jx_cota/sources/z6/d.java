package z6;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f11072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f11073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f11074c;

    public d(e eVar, View view, View view2) {
        this.f11074c = eVar;
        this.f11072a = view;
        this.f11073b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f11074c.c(this.f11072a, this.f11073b, valueAnimator.getAnimatedFraction());
    }
}
