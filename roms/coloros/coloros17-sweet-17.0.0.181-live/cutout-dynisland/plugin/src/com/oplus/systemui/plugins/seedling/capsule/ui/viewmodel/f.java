package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "stateMachine stable branch", null, 8);
                ((e) this.b).invoke(Boolean.FALSE);
                break;
            case 1:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it2 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "CardContainerViewModel", "no dispatch: " + ((com.heytap.log.strategy.f) this.b) + ", not stable", 8);
                break;
            case 2:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it3 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "InstantViewModel", "no dispatch: " + ((com.heytap.log.core.bean.b) this.b) + ", not stable", 8);
                break;
            case 3:
                Consumer it4 = (Consumer) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                it4.accept(this.b);
                break;
            default:
                com.oplus.systemui.plugins.seedling.engine.taskengine.e it5 = (com.oplus.systemui.plugins.seedling.engine.taskengine.e) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                it5.b((com.oplus.systemui.plugins.seedling.engine.taskengine.c) this.b, ActionStatus.c, ActionStatus.d);
                break;
        }
    }

    public /* synthetic */ f(com.oplus.systemui.plugins.seedling.engine.taskengine.c cVar) {
        this.a = 4;
        ActionStatus actionStatus = ActionStatus.b;
        ActionStatus actionStatus2 = ActionStatus.b;
        this.b = cVar;
    }
}
