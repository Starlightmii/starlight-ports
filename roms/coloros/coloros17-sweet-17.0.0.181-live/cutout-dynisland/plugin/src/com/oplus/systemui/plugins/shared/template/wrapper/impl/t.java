package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class t extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ Ref.IntRef b;
    public final /* synthetic */ com.oplus.systemui.plugins.shared.template.page.entity.g c;
    public final /* synthetic */ Ref.IntRef d;
    public final /* synthetic */ com.oplus.systemui.plugins.shared.template.page.entity.g e;
    public final /* synthetic */ u f;

    public t(Ref.IntRef intRef, com.oplus.systemui.plugins.shared.template.page.entity.g gVar, Ref.IntRef intRef2, com.oplus.systemui.plugins.shared.template.page.entity.g gVar2, u uVar) {
        this.b = intRef;
        this.c = gVar;
        this.d = intRef2;
        this.e = gVar2;
        this.f = uVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        u uVar = this.f;
        uVar.k = null;
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.e;
        gVar.d().setAlpha(1.0f);
        FrameLayout frameLayout = uVar.j;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = -2;
        frameLayout.setLayoutParams(layoutParams);
        if (this.a) {
            return;
        }
        uVar.c(gVar);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.b.element = this.c.d().getMeasuredHeight();
        this.d.element = this.e.d().getMeasuredHeight();
    }
}
