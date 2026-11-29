package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0830d extends Q {
    public final InterfaceC0831e e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0830d(InterfaceC0831e data) {
        super("EVENT_DATA_CAPSULE");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0830d) && Intrinsics.areEqual(this.e, ((C0830d) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CapsuleDataEvent(data=" + this.e + ")";
    }
}
