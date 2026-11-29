package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;

/* JADX INFO: loaded from: classes.dex */
public final class w implements com.oplus.systemui.plugins.baseservice.a {
    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void b() {
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void c() {
        AnimatorSceneType animatorSceneType = com.oplus.systemui.plugins.seedling.statemachine.i.a.a.j;
        if (animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT) {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewModel", "onDensityOrFontScaleChanged: interruptCurEvent animationType=" + animatorSceneType + "!");
            com.oplus.systemui.plugins.seedling.statemachine.i.d();
        }
    }
}
