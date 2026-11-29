package com.oplus.systemui.plugins.seedling.statemachine.animation;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.D;
import com.oplus.systemui.plugins.seedling.engine.taskengine.g;
import com.oplus.systemui.plugins.seedling.engine.taskengine.h;
import com.oplus.systemui.plugins.seedling.engine.taskengine.q;
import java.util.Set;
import java.util.function.Function;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends D {
    public final String l;
    public final Function m;
    public final Set n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, String name, String source, String target, String sceneName) {
        super(name, source, target);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.l = sceneName;
        EmptySet emptySet = EmptySet.b;
        this.m = fVar.e;
        this.n = fVar.f;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.D
    public final Function h() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.D
    public final h i() {
        h hVarA;
        StringBuilder sb = new StringBuilder();
        String str = this.l;
        q qVar = new q(com.heytap.log.a.j(sb, str, "_SEQUENCE_TASK"), null, 6);
        qVar.t(new g(str));
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = this.i;
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = qVar2 != null ? qVar2.a : null;
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = bVar != null ? bVar : null;
        if (bVar2 != null && (hVarA = d.a(str, bVar2)) != null) {
            qVar.t(hVarA);
        }
        return qVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.D
    public final Set j() {
        return this.n;
    }
}
