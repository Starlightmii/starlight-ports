package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G extends Q {
    public final C e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(C data) {
        super("EVENT_INSTANT_CARD_NOTIFICATION_ON");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G) && Intrinsics.areEqual(this.e, ((G) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "InstantCardNotificationOnEvent(data=" + this.e + ")";
    }
}
