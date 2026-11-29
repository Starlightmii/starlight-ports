package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.ValueAnimator;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0803l implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C0803l(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                C0806o c0806o = (C0806o) this.b;
                float f = c0806o.a;
                C0806o c0806o2 = (C0806o) this.c;
                float f2 = c0806o2.a;
                C0805n c0805n = (C0805n) this.d;
                if (f != f2) {
                    c0805n.a.setAlpha(com.oplus.systemui.plugins.common.util.o.v(f, f2, it.getAnimatedFraction()));
                }
                float f3 = c0806o.b;
                float f4 = c0806o2.b;
                if (f3 != f4) {
                    c0805n.a.setScaleX(com.oplus.systemui.plugins.common.util.o.v(f3, f4, it.getAnimatedFraction()));
                    View view = c0805n.a;
                    view.setScaleY(view.getScaleX());
                }
                float f5 = c0806o.c;
                float f6 = c0806o2.c;
                if (f5 != f6) {
                    c0805n.a.setTranslationX(com.oplus.systemui.plugins.common.util.o.v(f5, f6, it.getAnimatedFraction()));
                }
                float f7 = c0806o.d;
                float f8 = c0806o2.d;
                if (f7 != f8) {
                    c0805n.a.setTranslationY(com.oplus.systemui.plugins.common.util.o.v(f7, f8, it.getAnimatedFraction()));
                }
                if (com.oplus.systemui.plugins.common.util.a.a()) {
                    float f9 = c0806o.e;
                    float f10 = c0806o2.e;
                    if (f9 != f10) {
                        float fV = com.oplus.systemui.plugins.common.util.o.v(f9, f10, it.getAnimatedFraction());
                        c0805n.a.setRenderEffect(fV > 0.0f ? RenderEffect.createBlurEffect(fV, fV, Shader.TileMode.CLAMP) : null);
                        break;
                    }
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                q qVar = (q) this.b;
                float f11 = qVar.a;
                q qVar2 = (q) this.c;
                float f12 = qVar2.a;
                com.heytap.log.collect.auto.d dVar = (com.heytap.log.collect.auto.d) this.d;
                if (f11 != f12) {
                    ((CapsuleView) dVar.d).setAlpha(com.oplus.systemui.plugins.common.util.o.v(f11, f12, it.getAnimatedFraction()));
                }
                float f13 = qVar.b;
                float f14 = qVar2.b;
                if (f13 != f14) {
                    ((CapsuleView) dVar.d).setScaleX(com.oplus.systemui.plugins.common.util.o.v(f13, f14, it.getAnimatedFraction()));
                    CapsuleView capsuleView = (CapsuleView) dVar.d;
                    capsuleView.setScaleY(capsuleView.getScaleX());
                }
                float f15 = qVar.c;
                float f16 = qVar2.c;
                if (f15 != f16) {
                    ((CapsuleView) dVar.d).setTranslationX(com.oplus.systemui.plugins.common.util.o.v(f15, f16, it.getAnimatedFraction()));
                }
                float f17 = qVar.d;
                float f18 = qVar2.d;
                if (f17 != f18) {
                    ((CapsuleView) dVar.d).setTranslationY(com.oplus.systemui.plugins.common.util.o.v(f17, f18, it.getAnimatedFraction()));
                }
                if (!Intrinsics.areEqual(qVar, qVar2)) {
                    ((CapsuleView) dVar.d).setLeftTopRightBottom((int) com.oplus.systemui.plugins.common.util.o.v(qVar.e, qVar2.e, it.getAnimatedFraction()), (int) com.oplus.systemui.plugins.common.util.o.v(qVar.f, qVar2.f, it.getAnimatedFraction()), (int) com.oplus.systemui.plugins.common.util.o.v(qVar.g, qVar2.g, it.getAnimatedFraction()), (int) com.oplus.systemui.plugins.common.util.o.v(qVar.h, qVar2.h, it.getAnimatedFraction()));
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                FrameLayout frameLayout = (FrameLayout) ((com.oplus.systemui.plugins.baseservice.common.d) this.b).c;
                float animatedFraction = it.getAnimatedFraction();
                float f19 = ((Pa) this.c).a;
                float f20 = ((Pa) this.d).a;
                if (f19 != f20) {
                    frameLayout.setAlpha(com.oplus.systemui.plugins.common.util.o.v(f19, f20, animatedFraction));
                    break;
                }
                break;
        }
    }
}
