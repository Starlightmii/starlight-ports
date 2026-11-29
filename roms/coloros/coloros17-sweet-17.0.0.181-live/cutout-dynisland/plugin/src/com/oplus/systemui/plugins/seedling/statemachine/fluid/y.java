package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y extends Q {
    public final com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q data) {
        super("EVENT_EXPAND");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && Intrinsics.areEqual(this.e, ((y) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "ExpandEvent(data=" + this.e + ")";
    }
}
