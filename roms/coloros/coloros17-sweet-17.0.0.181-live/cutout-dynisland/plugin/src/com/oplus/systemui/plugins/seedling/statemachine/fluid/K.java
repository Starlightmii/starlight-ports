package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends Q {
    public final C e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(C data) {
        super("EVENT_INSTANT_CARD_TOUCH_OUT");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K) && Intrinsics.areEqual(this.e, ((K) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "InstantCardTouchOutEvent(data=" + this.e + ")";
    }
}
