package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0812b extends AbstractC0813c {
    public final /* synthetic */ int d;
    public final Object e;
    public final float f;
    public final float g;
    public final long h;
    public final PathInterpolator i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0812b(Drawable drawable, float f, float f2, long j) {
        super("DrawableAlphaFragment");
        this.d = 4;
        PathInterpolator alphaInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(alphaInterpolator, "alphaInterpolator");
        Intrinsics.checkNotNullParameter("DrawableAlphaFragment", "fragmentName");
        this.e = drawable;
        this.f = f;
        this.g = f2;
        this.h = j;
        this.i = alphaInterpolator;
        new LinkedHashSet();
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Object obj = this.e;
        long j = this.h;
        PathInterpolator pathInterpolator = this.i;
        int i = this.d;
        Intrinsics.checkNotNullParameter(context, "context");
        switch (i) {
            case 0:
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((View) obj, (Property<View, Float>) View.ALPHA, this.f, this.g);
                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat.setDuration(j);
                objectAnimatorOfFloat.addUpdateListener(new C0811a());
                return objectAnimatorOfFloat;
            case 1:
                if (com.oplus.systemui.plugins.common.util.a.a()) {
                    View view = (View) obj;
                    return com.heytap.log.strategy.f.a(view, this.f, this.g, this.h, this.i, view.getParent() instanceof InstantContainer, new com.oplus.systemui.livealert.seedling.source.g(5, this));
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(valueAnimatorOfFloat.getDuration());
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
                return valueAnimatorOfFloat;
            case 2:
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
                valueAnimatorOfFloat2.setDuration(j);
                valueAnimatorOfFloat2.addUpdateListener(new C0709yf(4, this));
                return valueAnimatorOfFloat2;
            case 3:
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setInterpolator(pathInterpolator);
                valueAnimatorOfFloat3.setDuration(j);
                valueAnimatorOfFloat3.addUpdateListener(new C0709yf(6, this));
                return valueAnimatorOfFloat3;
            default:
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.setInterpolator(pathInterpolator);
                valueAnimatorOfFloat4.setDuration(j);
                valueAnimatorOfFloat4.addUpdateListener(new C0709yf(3, this));
                return valueAnimatorOfFloat4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0812b(View view, float f, float f2, long j, int i) {
        super("ShadowFragment");
        this.d = 3;
        f = (i & 2) != 0 ? 0.0f : f;
        f2 = (i & 4) != 0 ? 0.8f : f2;
        j = (i & 8) != 0 ? 300L : j;
        PathInterpolator alphaInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(alphaInterpolator, "alphaInterpolator");
        Intrinsics.checkNotNullParameter("ShadowFragment", "fragmentName");
        this.e = view;
        this.f = f;
        this.g = f2;
        this.h = j;
        this.i = alphaInterpolator;
        new LinkedHashSet().add(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0812b(View view, float f, float f2, long j, int i, byte b) {
        super("AlphaFragment");
        this.d = i;
        switch (i) {
            case 1:
                PathInterpolator interpolator = com.oplus.systemui.plugins.seedling.util.g.b;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(interpolator, "interpolator");
                Intrinsics.checkNotNullParameter("BlurFragment", "fragmentName");
                super("BlurFragment");
                this.e = view;
                this.f = f;
                this.g = f2;
                this.h = j;
                this.i = interpolator;
                AbstractC0594uc.w(view);
                break;
            default:
                PathInterpolator alphaInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(alphaInterpolator, "alphaInterpolator");
                Intrinsics.checkNotNullParameter("AlphaFragment", "fragmentName");
                this.e = view;
                this.f = f;
                this.g = f2;
                this.h = j;
                this.i = alphaInterpolator;
                new LinkedHashSet().add(view);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0812b(View view, float f, float f2, long j, PathInterpolator scaleInterpolator, int i) {
        super("ScaleFragment");
        this.d = 2;
        scaleInterpolator = (i & 16) != 0 ? com.oplus.systemui.plugins.seedling.util.g.c : scaleInterpolator;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleInterpolator, "scaleInterpolator");
        Intrinsics.checkNotNullParameter("ScaleFragment", "fragmentName");
        this.e = view;
        this.f = f;
        this.g = f2;
        this.h = j;
        this.i = scaleInterpolator;
        new LinkedHashSet().add(view);
    }
}
