package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                com.heytap.log.collect.auto.d dVar = (com.heytap.log.collect.auto.d) this.b;
                com.heytap.log.collect.auto.d.h((ImageView) dVar.c, (v) this.c, (v) this.d, it.getAnimatedFraction());
                com.heytap.log.collect.auto.d.h((ImageView) dVar.d, (v) this.e, (v) this.f, it.getAnimatedFraction());
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                ((com.oplus.systemui.plugins.shared.template.page.entity.g) this.b).d().setAlpha(1.0f - it.getAnimatedFraction());
                ((com.oplus.systemui.plugins.shared.template.page.entity.g) this.c).d().setAlpha(it.getAnimatedFraction());
                Ref.IntRef intRef = (Ref.IntRef) this.d;
                int i = intRef.element;
                Ref.IntRef intRef2 = (Ref.IntRef) this.e;
                int iV = (int) com.oplus.systemui.plugins.common.util.o.v(i, intRef2.element, it.getAnimatedFraction());
                int i2 = intRef.element;
                int i3 = intRef2.element;
                com.oplus.systemui.plugins.shared.template.wrapper.impl.u uVar = (com.oplus.systemui.plugins.shared.template.wrapper.impl.u) this.f;
                if (i2 <= i3) {
                    FrameLayout frameLayout = uVar.j;
                    frameLayout.setLeftTopRightBottom(0, 0, frameLayout.getWidth(), iV);
                } else {
                    FrameLayout frameLayout2 = uVar.j;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    layoutParams.height = iV;
                    frameLayout2.setLayoutParams(layoutParams);
                }
                break;
        }
    }
}
