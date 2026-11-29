package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends Q {
    public final InterfaceC0839m e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(InterfaceC0839m data) {
        super("EVENT_CARD_TIME_OUT");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Intrinsics.areEqual(this.e, ((s) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CardTimeOutEvent(data=" + this.e + ")";
    }
}
