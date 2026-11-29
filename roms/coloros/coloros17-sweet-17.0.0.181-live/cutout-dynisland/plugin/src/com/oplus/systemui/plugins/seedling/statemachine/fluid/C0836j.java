package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0836j extends Q {
    public final InterfaceC0839m e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0836j(InterfaceC0839m data) {
        super("EVENT_CARD_BOTTOM_SWIPE");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0836j) && Intrinsics.areEqual(this.e, ((C0836j) obj).e);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.Q
    public final x h() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "CardBottomSwipeEvent(data=" + this.e + ")";
    }
}
