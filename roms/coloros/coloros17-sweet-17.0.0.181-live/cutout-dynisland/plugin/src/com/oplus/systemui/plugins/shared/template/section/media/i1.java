package com.oplus.systemui.plugins.shared.template.section.media;

import android.animation.LayoutTransition;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i1 implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ s1 c;

    public /* synthetic */ i1(s1 s1Var, int i) {
        this.b = i;
        this.c = s1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.oplus.systemui.plugins.shared.data.media.model.o oVar;
        com.oplus.systemui.plugins.shared.data.media.model.q qVar;
        switch (this.b) {
            case 0:
                return Boolean.valueOf(this.c.K);
            case 1:
                s1 s1Var = this.c;
                com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) s1Var.k.y.b).getValue();
                if (oVar2 != null && (oVar = oVar2.i) != null) {
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "send-playToPause", null, 8);
                    s1Var.K((com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) s1Var.k.y.b).getValue(), false);
                    s1Var.E(oVar, null);
                }
                return Unit.a;
            case 2:
                s1 s1Var2 = this.c;
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) s1Var2.k.y.b).getValue();
                if (oVar3 != null) {
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "send-pauseToPlay", null, 8);
                    s1Var2.K(oVar3, true);
                    s1Var2.E(oVar3, null);
                }
                return Unit.a;
            case 3:
                s1 s1Var3 = this.c;
                s1Var3.H(s1Var3.z, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) s1Var3.k.y.b).getValue(), true);
                return Unit.a;
            case 4:
                s1 s1Var4 = this.c;
                OplusLottieAnimationView oplusLottieAnimationView = s1Var4.z;
                com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) s1Var4.k.y.b).getValue();
                s1Var4.H(oplusLottieAnimationView, oVar4 != null ? oVar4.i : null, true);
                return Unit.a;
            case 5:
                s1 s1Var5 = this.c;
                com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) s1Var5.k.y.b).getValue();
                if (oVar5 != null) {
                    String str = null;
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", s1Var5.K), null, 8);
                    if (s1Var5.K) {
                        oVar5 = oVar5.i;
                    }
                    OplusLottieAnimationView oplusLottieAnimationView2 = s1Var5.z;
                    String currentKey = oplusLottieAnimationView2.getCurrentKey();
                    if (oVar5 != null && (qVar = oVar5.b.b) != null) {
                        str = qVar.a;
                    }
                    if (!Intrinsics.areEqual(currentKey, str)) {
                        s1Var5.H(oplusLottieAnimationView2, oVar5, true);
                    }
                }
                return Unit.a;
            case 6:
                this.c.O(true);
                return Unit.a;
            case 7:
                this.c.O(true);
                return Unit.a;
            default:
                LayoutTransition layoutTransition = new LayoutTransition();
                layoutTransition.setAnimateParentHierarchy(false);
                layoutTransition.enableTransitionType(4);
                layoutTransition.setDuration(200L);
                layoutTransition.setInterpolator(4, new C0057b4(1));
                layoutTransition.addTransitionListener(new com.oplus.systemui.plugins.shared.template.page.entity.a(2, this.c));
                return layoutTransition;
        }
    }
}
