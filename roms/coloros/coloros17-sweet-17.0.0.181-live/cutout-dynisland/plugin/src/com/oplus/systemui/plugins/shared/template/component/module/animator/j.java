package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ k b;
    public final /* synthetic */ com.oplus.systemui.livealert.seedling.source.g c;
    public final /* synthetic */ L d;
    public final /* synthetic */ String e;

    public j(int i, com.oplus.systemui.livealert.seedling.source.g gVar, L l, k kVar, String str) {
        this.a = i;
        this.b = kVar;
        this.c = gVar;
        this.d = l;
        this.e = str;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        k kVar = this.b;
        int i = kVar.g;
        int i2 = this.a;
        if (i2 != i) {
            return;
        }
        com.oplus.systemui.livealert.seedling.source.g gVar = this.c;
        L l = this.d;
        gVar.invoke(l);
        kVar.e = true;
        kVar.e(l, this.e);
        kVar.c();
        CustomLottieView customLottieView = kVar.a;
        customLottieView.setScaleX(0.88f);
        customLottieView.setScaleY(0.88f);
        customLottieView.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(customLottieView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.88f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.88f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 0.0f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(k.j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
        objectAnimatorOfPropertyValuesHolder.addListener(new i(i2, kVar, gVar));
        kVar.d = objectAnimatorOfPropertyValuesHolder;
        objectAnimatorOfPropertyValuesHolder.start();
    }
}
