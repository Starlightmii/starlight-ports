package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Consumer {
    public final /* synthetic */ int a;

    public /* synthetic */ r(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "BaseCapsuleContainerViewModel", "bubbleChanged:stateMachine not stable", 8);
                break;
            case 1:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it2 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "BaseCapsuleContainerViewModel", "bubbleChanged:stateMachine not stable", 8);
                break;
            case 2:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it3 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                break;
            case 3:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it4 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                break;
            case 4:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it5 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerViewController", "WindowBlurEnabled : " + ((Boolean) obj));
                break;
        }
    }
}
