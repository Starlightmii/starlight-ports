package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.q a;
    public final r b;

    public p(com.oplus.systemui.plugins.seedling.engine.taskengine.q action, r arg) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.a = action;
        this.b = arg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.a, pVar.a) && Intrinsics.areEqual(this.b, pVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TaskInfo(action=" + this.a + ", arg=" + this.b + ")";
    }
}
