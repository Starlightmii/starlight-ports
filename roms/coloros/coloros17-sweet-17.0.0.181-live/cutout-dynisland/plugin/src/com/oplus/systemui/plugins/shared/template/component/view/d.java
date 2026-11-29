package com.oplus.systemui.plugins.shared.template.component.view;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.shared.template.component.module.s;
import com.oplus.systemui.plugins.shared.template.component.module.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d(int i, int i2, CustomProgressBarView customProgressBarView, s sVar) {
        this.b = i;
        this.c = i2;
        this.d = customProgressBarView;
        this.e = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Object obj = this.e;
        LinearLayout linearLayout = this.d;
        int i = this.c;
        int i2 = this.b;
        switch (this.a) {
            case 0:
                int i3 = CustomProgressBarView.m;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                int iE = AbstractC0594uc.e(AbstractC0594uc.z(((i - i2) * ((Float) animatedValue).floatValue()) + i2), i2, i);
                CustomProgressBarView customProgressBarView = (CustomProgressBarView) linearLayout;
                customProgressBarView.g = iE;
                int i4 = ProgressBarSubView.Q;
                s sVar = (s) obj;
                customProgressBarView.h = com.heytap.log.strategy.f.F(iE, sVar.c);
                customProgressBarView.d(CustomProgressBarView.b(sVar, iE), false);
                break;
            default:
                int i5 = NotificationProgressBarView.l;
                Intrinsics.checkNotNullParameter(animation, "animation");
                int animatedFraction = (int) ((animation.getAnimatedFraction() * i) + ((1 - animation.getAnimatedFraction()) * i2));
                NotificationProgressBarView notificationProgressBarView = (NotificationProgressBarView) linearLayout;
                notificationProgressBarView.g = animatedFraction;
                z zVar = (z) obj;
                notificationProgressBarView.setProgressFromModel(new z(zVar.a, animatedFraction, zVar.c, zVar.d, zVar.e, zVar.f, zVar.g, zVar.h, zVar.i));
                break;
        }
    }

    public /* synthetic */ d(NotificationProgressBarView notificationProgressBarView, int i, int i2, z zVar) {
        this.d = notificationProgressBarView;
        this.b = i;
        this.c = i2;
        this.e = zVar;
    }
}
