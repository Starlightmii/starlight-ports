package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.seedling.engine.taskengine.e, com.oplus.systemui.plugins.seedling.engine.utils.b {
    public final /* synthetic */ d b;
    public final /* synthetic */ com.heytap.log.appender.a c;

    public c(com.heytap.log.appender.a aVar, d dVar) {
        this.b = dVar;
        this.c = aVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.utils.b
    public final int a() {
        return 99;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.e
    public final void b(com.oplus.systemui.plugins.seedling.engine.taskengine.h action, ActionStatus source, ActionStatus target) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        ActionStatus actionStatus = ActionStatus.d;
        com.heytap.log.appender.a aVar = this.c;
        d dVar = this.b;
        if (target == actionStatus) {
            ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) action).n(this);
            System.currentTimeMillis();
            dVar.getClass();
            com.heytap.log.appender.a.g(aVar, dVar);
            return;
        }
        if (target == ActionStatus.e) {
            ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) action).n(this);
            dVar.a.getClass();
            System.currentTimeMillis();
            com.heytap.log.appender.a.g(aVar, dVar);
        }
    }
}
