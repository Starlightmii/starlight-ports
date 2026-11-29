package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0835i extends Q {
    public final com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0835i(com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A data) {
        super("EVENT_CAPSULE_WIDTH_CHANGE");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0835i) && Intrinsics.areEqual(this.e, ((C0835i) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CapsuleWidthChangeEvent(data=" + this.e + ")";
    }
}
