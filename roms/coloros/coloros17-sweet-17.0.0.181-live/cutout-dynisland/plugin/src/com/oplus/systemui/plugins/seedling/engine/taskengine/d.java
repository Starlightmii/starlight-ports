package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.r8.Q2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Q2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c action, Object obj) {
        super(action, obj);
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public synchronized void g(ActionStatus target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (target != ActionStatus.d) {
            ActionStatus actionStatus = ActionStatus.e;
        }
    }
}
