package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class B extends Q {
    public final C e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C data) {
        super("EVENT_INSTANT_CARD_CLICK");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && Intrinsics.areEqual(this.e, ((B) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "InstantCardClickEvent(data=" + this.e + ")";
    }
}
