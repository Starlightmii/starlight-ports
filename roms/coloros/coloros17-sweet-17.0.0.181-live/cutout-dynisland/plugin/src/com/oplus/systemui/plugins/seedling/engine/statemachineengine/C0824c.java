package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.Set;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.engine.statemachineengine.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0824c extends D {
    public final Set l;
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.h m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0824c(Set triggers) {
        super("", "STATE-START", "START_STATE");
        Intrinsics.checkNotNullParameter("", "name");
        Intrinsics.checkNotNullParameter("STATE-START", "source");
        Intrinsics.checkNotNullParameter("START_STATE", "target");
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        this.l = triggers;
        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVar = this.m;
        this.m = hVar == null ? null : hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.D
    public final Function h() {
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.D
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.h i() {
        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVar = this.m;
        if (hVar == null) {
            return null;
        }
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.D
    public final Set j() {
        return this.l;
    }
}
