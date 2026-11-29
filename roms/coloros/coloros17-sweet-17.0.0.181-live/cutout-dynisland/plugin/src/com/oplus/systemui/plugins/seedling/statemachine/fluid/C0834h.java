package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0834h extends Q {
    public final InterfaceC0831e e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0834h(InterfaceC0831e data) {
        super("EVENT_CAPSULE_TIME_OUT");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0834h) && Intrinsics.areEqual(this.e, ((C0834h) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CapsuleTimeOutEvent(data=" + this.e + ")";
    }
}
