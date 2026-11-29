package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC0813c {
    public final CardView d;
    public final float e;
    public final float f;
    public final long g;
    public final PathInterpolator h;
    public final Rect i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(CardView card, long j) {
        super("ScaleWithBlurFragment");
        PathInterpolator scaleInterpolator = com.oplus.systemui.plugins.seedling.util.g.d;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(scaleInterpolator, "scaleInterpolator");
        Intrinsics.checkNotNullParameter("ScaleWithBlurFragment", "fragmentName");
        this.d = card;
        this.e = 1.03f;
        this.f = 1.0f;
        this.g = j;
        this.h = scaleInterpolator;
        this.i = new Rect();
        new LinkedHashSet().add(card);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.g);
        valueAnimatorOfFloat.addUpdateListener(new C0709yf(5, this));
        return valueAnimatorOfFloat;
    }
}
