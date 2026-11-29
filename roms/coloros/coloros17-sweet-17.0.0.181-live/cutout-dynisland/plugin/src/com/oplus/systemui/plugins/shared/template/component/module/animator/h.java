package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ k b;
    public final /* synthetic */ int c;
    public final /* synthetic */ L d;
    public final /* synthetic */ String e;
    public final /* synthetic */ com.oplus.systemui.livealert.seedling.source.g f;

    public /* synthetic */ h(int i, com.oplus.systemui.livealert.seedling.source.g gVar, L l, k kVar, String str) {
        this.b = kVar;
        this.c = i;
        this.d = l;
        this.e = str;
        this.f = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k kVar = this.b;
        kVar.c();
        CustomLottieView customLottieView = kVar.a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(customLottieView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, customLottieView.getScaleX(), 0.88f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, customLottieView.getScaleY(), 0.88f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, customLottieView.getAlpha(), 0.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(k.j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
        objectAnimatorOfPropertyValuesHolder.addListener(new j(this.c, this.f, this.d, kVar, this.e));
        kVar.d = objectAnimatorOfPropertyValuesHolder;
        objectAnimatorOfPropertyValuesHolder.start();
        return Unit.a;
    }
}
