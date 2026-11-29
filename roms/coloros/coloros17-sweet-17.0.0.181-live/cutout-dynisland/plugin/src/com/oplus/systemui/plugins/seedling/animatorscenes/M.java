package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Region;
import android.os.Bundle;
import android.view.AttachedSurfaceControl;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.r8.C0435ok;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class M extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ M(J j, CardContainer cardContainer, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, int i) {
        this.a = i;
        this.d = j;
        this.b = cardContainer;
        this.c = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppWithCapsuleSceneBuilder", " onAnimationEnd ");
                N n = (N) this.d;
                n.n = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (n.o) {
                    bVar.f(n.m);
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                P p = (P) this.d;
                p.o = true;
                p.x((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToCapsuleSceneBuilder", " onAnimationEnd ");
                Q q = (Q) this.d;
                q.o = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (q.n) {
                    bVar2.f(q.m);
                }
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                H0 h0 = (H0) this.b;
                h0.m = true;
                ((InstantContainer) this.d).setAlpha(0.0f);
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar3 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (h0.l && h0.m) {
                    bVar3.f(h0.j);
                    break;
                }
                break;
            case 4:
                Intrinsics.checkNotNullParameter(animation, "animation");
                I0 i0 = (I0) this.b;
                i0.m = true;
                ((InstantContainer) this.d).setAlpha(0.0f);
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar4 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c;
                if (i0.l && i0.m) {
                    bVar4.f(i0.j);
                    break;
                }
                break;
            case 5:
            default:
                super.onAnimationEnd(animation);
                break;
            case 6:
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout miniView = (FrameLayout) ((com.oplus.systemui.plugins.baseservice.common.d) this.d).c;
                Pa pa = (Pa) this.c;
                Intrinsics.checkNotNullParameter(miniView, "miniView");
                miniView.setAlpha(pa.a);
                break;
            case 7:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.heytap.log.log.h hVar = (com.heytap.log.log.h) this.b;
                C0435ok c0435ok = (C0435ok) hVar.f;
                Bundle bundle = new Bundle();
                com.oplus.systemui.plugins.shared.template.animator.page.a aVar = (com.oplus.systemui.plugins.shared.template.animator.page.a) L6.i0((List) hVar.e);
                if (aVar != null) {
                    bundle.putInt("width", aVar.b);
                }
                c0435ok.A((AnimatorSet) this.d, bundle);
                c0435ok.onStatusChanged("SizeChangeAnimationEnd", (Bundle) this.c);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((CardContainer) this.b).setOverScrollEnable(false);
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppWithCapsuleSceneBuilder", " onAnimationStart ");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                P p = (P) this.d;
                if (!p.n && (eVar = p.j.g) != null) {
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerRoot", "initTouchableRegion");
                    AttachedSurfaceControl rootSurfaceControl = eVar.getRootSurfaceControl();
                    if (rootSurfaceControl != null) {
                        rootSurfaceControl.setTouchableRegion(new Region(0, 0, 0, 0));
                    }
                }
                ((CardContainer) this.b).setOverScrollEnable(false);
                if (p.n) {
                    p.o = true;
                    p.x((com.oplus.systemui.plugins.seedling.statemachine.event.b) this.c);
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = ((Q) this.d).j.g;
                if (eVar2 != null) {
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerRoot", "initTouchableRegion");
                    AttachedSurfaceControl rootSurfaceControl2 = eVar2.getRootSurfaceControl();
                    if (rootSurfaceControl2 != null) {
                        rootSurfaceControl2.setTouchableRegion(new Region(0, 0, 0, 0));
                    }
                }
                ((CardContainer) this.b).setOverScrollEnable(false);
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToCapsuleSceneBuilder", " onAnimationStart ");
                break;
            case 3:
            case 4:
            default:
                super.onAnimationStart(animation);
                break;
            case 5:
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSceneType animatorSceneType = ((J0) this.b).j;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", animatorSceneType.name(), "onCapsuleAnimationStart: animatorSceneType: " + animatorSceneType);
                ((InstantContainer) this.d).setAlpha(0.0f);
                ((CapsuleContainer) this.c).setAlpha(1.0f);
                break;
            case 6:
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout miniView = (FrameLayout) ((com.oplus.systemui.plugins.baseservice.common.d) this.d).c;
                Pa pa = (Pa) this.b;
                Intrinsics.checkNotNullParameter(miniView, "miniView");
                miniView.setAlpha(pa.a);
                break;
            case 7:
                Intrinsics.checkNotNullParameter(animation, "animation");
                break;
        }
    }

    public /* synthetic */ M(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
