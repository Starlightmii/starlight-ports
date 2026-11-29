package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0838l extends Q {
    public final InterfaceC0839m e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0838l(InterfaceC0839m data) {
        super("EVENT_DATA_CARDS");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0838l) && Intrinsics.areEqual(this.e, ((C0838l) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CardDataEvent(data=" + this.e + ")";
    }
}
