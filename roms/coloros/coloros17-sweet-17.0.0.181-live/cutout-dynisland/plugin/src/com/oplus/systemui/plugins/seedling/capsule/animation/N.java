package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class N extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final View d;
    public final long e;
    public final K f;
    public final boolean g;
    public final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(View container, long j, K animatorProperties, boolean z, int i) {
        super("StatusBarAnimationFragment");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(animatorProperties, "animatorProperties");
        this.d = container;
        this.e = j;
        this.f = animatorProperties;
        this.g = z;
        this.h = i;
        AbstractC0594uc.D(container);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        int measuredWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        K k = this.f;
        StatusBarAnimationData statusBarAnimationData = new StatusBarAnimationData(this.e, this.g, k.a, k.b);
        ChangeListenerManager.Companion.getInstance().notifyAnimationPrepare(statusBarAnimationData);
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
        View view = this.d;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = cVar.u(context2).i(this.g);
        if (hVarI != null) {
            int i = L.a[k.a.ordinal()];
            int i2 = this.h;
            if (i == 1 && (measuredWidth = view.getMeasuredWidth()) > 0) {
                i2 = measuredWidth;
            }
            hVarI.B(i2, "status_bar_animation_fragment");
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(k.d);
        valueAnimatorOfFloat.setDuration(k.c);
        valueAnimatorOfFloat.addListener(new M(statusBarAnimationData));
        return valueAnimatorOfFloat;
    }
}
