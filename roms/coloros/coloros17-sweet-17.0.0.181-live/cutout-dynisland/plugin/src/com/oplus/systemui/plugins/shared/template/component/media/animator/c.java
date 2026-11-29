package com.oplus.systemui.plugins.shared.template.component.media.animator;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ LinkedHashMap a;

    public c(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        float animatedFraction = 1.0f - animator.getAnimatedFraction();
        for (Map.Entry entry : this.a.entrySet()) {
            ((View) entry.getKey()).setTranslationX(((a) entry.getValue()).a * animatedFraction);
        }
    }
}
