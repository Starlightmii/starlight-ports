package com.oplus.systemui.plugins.seedling.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends AnimatorListenerAdapter {
    public final /* synthetic */ float a;
    public final /* synthetic */ View b;
    public final /* synthetic */ com.oplus.systemui.livealert.seedling.source.g c;

    public l(float f, View view, com.oplus.systemui.livealert.seedling.source.g gVar) {
        this.a = f;
        this.b = view;
        this.c = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float f = this.a;
        this.b.setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
        com.oplus.systemui.livealert.seedling.source.g gVar = this.c;
        if (gVar != null) {
            gVar.invoke(Float.valueOf(f));
        }
    }
}
