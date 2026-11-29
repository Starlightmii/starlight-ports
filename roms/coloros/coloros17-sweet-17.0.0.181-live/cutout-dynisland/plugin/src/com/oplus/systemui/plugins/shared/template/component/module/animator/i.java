package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ k b;
    public final /* synthetic */ com.oplus.systemui.livealert.seedling.source.g c;

    public i(int i, k kVar, com.oplus.systemui.livealert.seedling.source.g gVar) {
        this.a = i;
        this.b = kVar;
        this.c = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        k kVar = this.b;
        if (this.a != kVar.g) {
            return;
        }
        CustomLottieView customLottieView = kVar.a;
        customLottieView.setScaleX(1.0f);
        customLottieView.setScaleY(1.0f);
        customLottieView.setAlpha(1.0f);
        kVar.d = null;
        kVar.e = false;
        kVar.f = null;
        kVar.i = null;
        L l = kVar.h;
        if (l == null) {
            return;
        }
        kVar.h = null;
        kVar.a(l, this.c);
    }
}
