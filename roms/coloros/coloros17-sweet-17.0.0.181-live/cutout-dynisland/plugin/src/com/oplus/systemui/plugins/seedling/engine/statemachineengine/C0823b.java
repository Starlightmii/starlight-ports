package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0827a;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.engine.statemachineengine.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0823b extends AbstractC0825d {
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0823b(String name) {
        super(name, null);
        this.j = 0;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.h h() {
        switch (this.j) {
            case 0:
                return null;
            case 1:
                return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_DOO"));
            default:
                return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_DOO"));
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.h i() {
        switch (this.j) {
            case 0:
                return null;
            case 1:
                return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_ENTRY"));
            default:
                return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_ENTRY"));
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.h j() {
        switch (this.j) {
            case 0:
                return null;
            case 1:
                return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_EXIT"));
            default:
                return new C0827a(com.heytap.log.a.j(new StringBuilder(), this.i, "_EXIT"));
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d
    public final Function k() {
        switch (this.j) {
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0823b(String str, int i) {
        super(str);
        this.j = i;
    }
}
