package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0828b extends Q {
    public final com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.n e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0828b(com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.n data) {
        super("EVENT_BUBBLE_CHANGE");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0828b) && Intrinsics.areEqual(this.e, ((C0828b) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "BubbleChangeEvent(data=" + this.e + ")";
    }
}
