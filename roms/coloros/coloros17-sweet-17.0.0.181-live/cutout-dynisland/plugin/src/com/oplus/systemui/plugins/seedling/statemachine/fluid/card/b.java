package com.oplus.systemui.plugins.seedling.statemachine.fluid.card;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.taskengine.g;
import com.oplus.systemui.plugins.seedling.engine.taskengine.h;
import com.oplus.systemui.plugins.seedling.engine.taskengine.q;
import com.oplus.systemui.plugins.seedling.statemachine.d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0827a;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC0825d {
    public final d j;

    public b() {
        super("INSTANT_CARD_STATE", "FLOW_WINDOW_STATE");
        this.j = new d(9);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final h h() {
        h hVarA;
        q qVar = new q("INSTANT_STATE_DOO_SEQUENCE_TASK", null, 6);
        qVar.t(new g("INSTANT_STATE_DOO"));
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = this.e;
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = qVar2 != null ? qVar2.a : null;
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = bVar != null ? bVar : null;
        if (bVar2 != null && (hVarA = com.oplus.systemui.plugins.seedling.statemachine.animation.d.a("INSTANT_STATE_DOO", bVar2)) != null) {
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
