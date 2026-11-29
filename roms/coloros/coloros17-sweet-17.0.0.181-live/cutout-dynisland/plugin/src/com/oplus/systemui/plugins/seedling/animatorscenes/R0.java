package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.HiddenStatusIconManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final FrameLayout d;
    public final long e;
    public final P0 f;
    public final boolean g;
    public final int h;
    public final com.oplus.systemui.plugins.seedling.card.ui.model.n i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(FrameLayout container, long j, P0 animatorProperties, boolean z, int i, com.oplus.systemui.plugins.seedling.card.ui.model.n nVar) {
        super("InstantCardStatusBarAnimationFragment");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(animatorProperties, "animatorProperties");
        this.d = container;
        this.e = j;
        this.f = animatorProperties;
        this.g = z;
        this.h = i;
        this.i = nVar;
        AbstractC0594uc.D(container);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Context pluginCtx;
        Intrinsics.checkNotNullParameter(context, "context");
        P0 p0 = this.f;
        StatusBarAnimationData statusBarAnimationData = new StatusBarAnimationData(this.e, this.g, p0.a, p0.b);
        ChangeListenerManager.Companion companion = ChangeListenerManager.Companion;
        companion.getInstance().notifyAnimationPrepare(statusBarAnimationData);
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = this.i;
        int dimension = this.h;
        if (dimension != 0) {
            HiddenStatusIconManager.Companion.getInstance().notifyHideStatusBarIcon(true, nVar != null ? nVar.a : null);
            if ((this.d instanceof InstantContainer) && (pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx()) != null) {
                dimension += (int) pluginCtx.getResources().getDimension(R.dimen.offset_security_movement_distance);
            }
            companion.getInstance().notifyPlaceHolderWidth(3, dimension, "linkage_animation_set_placeholder");
        } else {
            companion.getInstance().notifyPlaceHolderWidth(3, dimension, "linkage_animation_clear_placeholder");
            HiddenStatusIconManager.Companion.getInstance().notifyHideStatusBarIcon(false, nVar != null ? nVar.a : null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setDuration(p0.c);
        valueAnimatorOfFloat.addListener(new Q0(statusBarAnimationData));
        return valueAnimatorOfFloat;
    }
}
