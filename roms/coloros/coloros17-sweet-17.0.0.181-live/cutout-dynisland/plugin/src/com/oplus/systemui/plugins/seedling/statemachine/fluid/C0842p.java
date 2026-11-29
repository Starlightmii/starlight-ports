package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0842p extends Q {
    public final O e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0842p(O data) {
        super("EVENT_CARD_NOTIFICATION_OFF");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0842p) && Intrinsics.areEqual(this.e, ((C0842p) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CardNotificationOffEvent(data=" + this.e + ")";
    }
}
