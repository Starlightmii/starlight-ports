package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final com.oplus.systemui.plugins.seedling.statemachine.event.b a;
    public final C0822a b;

    public r(com.oplus.systemui.plugins.seedling.statemachine.event.b context, C0822a event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = context;
        this.b = event;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.areEqual(this.a, rVar.a) && Intrinsics.areEqual(this.b, rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StateMachineArg(context=" + this.a + ", event=" + this.b + ")";
    }
}
