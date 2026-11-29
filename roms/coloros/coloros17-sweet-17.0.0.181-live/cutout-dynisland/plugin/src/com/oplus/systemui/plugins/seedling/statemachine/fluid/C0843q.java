package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0843q extends Q {
    public final O e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0843q(O data) {
        super("EVENT_CARD_NOTIFICATION_ON");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0843q) && Intrinsics.areEqual(this.e, ((C0843q) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CardNotificationOnEvent(data=" + this.e + ")";
    }
}
