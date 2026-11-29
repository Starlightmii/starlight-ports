package com.oplus.systemui.plugins.seedling.statemachine.fluid.capsule;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.taskengine.g;
import com.oplus.systemui.plugins.seedling.engine.taskengine.h;
import com.oplus.systemui.plugins.seedling.engine.taskengine.q;
import com.oplus.systemui.plugins.seedling.statemachine.d;
import com.oplus.systemui.plugins.seedling.statemachine.event.b;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0827a;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC0825d {
    public final d j;

    public a() {
        super("CAPSULE_STATE");
        this.j = new d(7);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final h h() {
        h hVarA;
        q qVar = new q("CAPSULE_STATE_DOO_SEQUENCE_TASK", null, 6);
        qVar.t(new g("CAPSULE_STATE_DOO"));
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = this.e;
        b bVar = qVar2 != null ? qVar2.a : null;
        b bVar2 = bVar != null ? bVar : null;
        if (bVar2 != null && (hVarA = com.oplus.systemui.plugins.seedling.statemachine.animation.d.a("CAPSULE_STATE_DOO", bVar2)) != null) {
            qVar.t(hVarA);
        }
        return qVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final h i() {
        return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_ENTRY"));
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final h j() {
        return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_EXIT"));
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final Function k() {
        return this.j;
    }
}
