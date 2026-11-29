package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class X extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ X(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.x = null;
                actionBarOverlayLayout.l = false;
                break;
            case 2:
                ((InterfaceC0580tq) this.b).b();
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("Template", "LayoutTransitionHelper", "onAnimationCancel:tmpRect " + ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.b).f);
                super.onAnimationCancel(animation);
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((com.oplus.systemui.plugins.shared.template.component.module.animator.c) this.b).c.f = null;
                break;
            case 14:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.heytap.log.log.h hVar = (com.heytap.log.log.h) this.b;
                hVar.d = null;
                ((Function0) hVar.c).invoke();
                break;
            default:
                super.onAnimationCancel(animation);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cb, code lost:
    
        if (r7 > 0) goto L33;
     */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAnimationEnd(android.animation.Animator r8) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.X.onAnimationEnd(android.animation.Animator):void");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        Object obj = this.b;
        switch (this.a) {
            case 2:
                ((InterfaceC0580tq) obj).c();
                break;
            case 6:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "BlankShapeDisappearAnimatorScene", "onAnimationStart: notifiCardDisappearAnimationStart");
                com.heytap.log.collect.auto.d dVar = (com.heytap.log.collect.auto.d) obj;
                ((com.oplus.systemui.plugins.seedling.card.ui.model.n) dVar.c).e.e((View) dVar.d, ViewStatus.c);
                break;
            case 10:
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0555t1 c0555t1 = (C0555t1) obj;
                View view = (View) c0555t1.d;
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = (com.oplus.systemui.plugins.seedling.card.ui.model.n) c0555t1.c;
                if (view == null) {
                    view = nVar.c;
                }
                nVar.e.e(view, c0555t1.b == 2 ? ViewStatus.c : ViewStatus.b);
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = (com.oplus.systemui.plugins.shared.template.animator.transition.c) obj;
                com.oplus.systemui.plugins.common.util.o.t("Template", "LayoutTransitionHelper", "onAnimationStart:tmpRect " + cVar.f);
                com.oplus.systemui.plugins.shared.template.animator.transition.a aVar = cVar.c;
                if (aVar != null) {
                    aVar.b();
                }
                break;
            case 18:
                Intrinsics.checkNotNullParameter(animation, "p0");
                com.oplus.systemui.plugins.baseservice.common.d dVar2 = (com.oplus.systemui.plugins.baseservice.common.d) ((H4) obj).c;
                Bundle bundle = new Bundle();
                bundle.putString("reason", "MediaFullScreenView#SwitchBg");
                bundle.putFloat("targetFps", 82.5f);
                bundle.putFloat("prerequisiteFps", 165.0f);
                Unit unit = Unit.a;
                dVar2.C(bundle, "setProcessFps");
                break;
            default:
                super.onAnimationStart(animation);
                break;
        }
    }

    public X(InterfaceC0580tq interfaceC0580tq, View view) {
        this.a = 2;
        this.b = interfaceC0580tq;
    }
}
