package com.oplus.systemui.plugins.seedling.util;

import android.animation.ValueAnimator;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.oplus.systemui.plugins.shared.template.component.media.view.LiveAlertTextView;
import com.oplus.systemui.plugins.shared.template.component.view.NotificationProgressSubView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(int i, View view, Object obj) {
        this.a = i;
        this.b = view;
        this.c = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        View view = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                Float f = (Float) animatedValue;
                float fFloatValue = f.floatValue();
                view.setRenderEffect(fFloatValue > 0.0f ? RenderEffect.createBlurEffect(fFloatValue, fFloatValue, Shader.TileMode.CLAMP) : null);
                com.oplus.systemui.livealert.seedling.source.g gVar = (com.oplus.systemui.livealert.seedling.source.g) obj;
                if (gVar != null) {
                    gVar.invoke(f);
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                float animatedFraction = animation.getAnimatedFraction();
                ((LiveAlertTextView) view).setAlpha(1.0f - animatedFraction);
                ((LiveAlertTextView) obj).setAlpha(animatedFraction);
                break;
            case 2:
                int i = NotificationProgressSubView.J;
                Intrinsics.checkNotNullParameter(animation, "animation");
                NotificationProgressSubView notificationProgressSubView = (NotificationProgressSubView) view;
                notificationProgressSubView.b = ((ValueAnimator) obj).getAnimatedFraction() * 2;
                notificationProgressSubView.invalidate();
                break;
            default:
                int i2 = ProgressBarSubView.Q;
                Intrinsics.checkNotNullParameter(animation, "animation");
                ProgressBarSubView progressBarSubView = (ProgressBarSubView) view;
                progressBarSubView.b = ((ValueAnimator) obj).getAnimatedFraction() * 2;
                progressBarSubView.invalidate();
                break;
        }
    }
}
