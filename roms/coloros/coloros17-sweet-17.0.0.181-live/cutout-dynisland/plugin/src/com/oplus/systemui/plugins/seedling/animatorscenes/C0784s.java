package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0784s extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0784s(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b = true;
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.card.window.i iVar = ((C0760f0) this.c).j;
                iVar.h();
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                if (fVar != null) {
                    InstantContainer instantContainer = fVar.r;
                    instantContainer.setAlpha(0.0f);
                    instantContainer.j();
                }
                iVar.j(false);
                this.b = true;
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((com.oplus.systemui.plugins.seedling.capsule.animation.H) this.c).b.setIsAnimatorRunning(false);
                this.b = true;
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "onAnimationCancel with translationY=" + ((com.oplus.systemui.plugins.seedling.card.ui.view.e) this.c).getTranslationY(), null, 8);
                this.b = true;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        InstantContainer instantContainer;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToCardSceneBuilder", AbstractC0517rj.j(" onAnimationEnd card appear ", this.b), null, 8);
                if (!this.b) {
                    for (CardView cardView : (List) this.c) {
                        cardView.setScaleX(1.0f);
                        cardView.setScaleY(1.0f);
                        cardView.setAlpha(1.0f);
                    }
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.b) {
                    com.oplus.systemui.plugins.seedling.card.window.i iVar = ((C0760f0) this.c).j;
                    iVar.h();
                    com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                    if (fVar != null) {
                        InstantContainer instantContainer2 = fVar.r;
                        instantContainer2.setAlpha(0.0f);
                        instantContainer2.j();
                    }
                    iVar.j(false);
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.capsule.animation.H h = (com.oplus.systemui.plugins.seedling.capsule.animation.H) this.c;
                h.b.setIsAnimatorRunning(false);
                if (!this.b) {
                    com.oplus.systemui.plugins.seedling.capsule.animation.v vVarH = com.heytap.log.core.bean.c.h(4, h.e ? 1.0f : 0.0f, 0.0f, 0.0f);
                    CapsuleContainer capsuleContainer = h.b;
                    vVarH.a(capsuleContainer.getLeftMoon());
                    vVarH.a(capsuleContainer.getRightMoon());
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.b) {
                    com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = (com.oplus.systemui.plugins.seedling.card.ui.view.e) this.c;
                    eVar.setTranslationY(0.0f);
                    eVar.f();
                    if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE") && (instantContainer = eVar.d) != null) {
                        instantContainer.s();
                    }
                    eVar.d();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToCardSceneBuilder", " onAnimationStart card appear", null, 8);
                break;
            case 1:
            default:
                super.onAnimationStart(animation);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((com.oplus.systemui.plugins.seedling.capsule.animation.H) this.c).b.setIsAnimatorRunning(true);
                break;
        }
    }
}
