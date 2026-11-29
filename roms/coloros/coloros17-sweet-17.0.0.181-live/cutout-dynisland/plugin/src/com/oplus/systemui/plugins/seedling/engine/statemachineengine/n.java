package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final AbstractC0825d a;
    public final AbstractC0825d b;
    public final D c;

    public n(AbstractC0825d source, AbstractC0825d target, D transition) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(transition, "transition");
        this.a = source;
        this.b = target;
        this.c = transition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.a, nVar.a) && Intrinsics.areEqual(this.b, nVar.b) && Intrinsics.areEqual(this.c, nVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FlatTransition(source=" + this.a + ", target=" + this.b + ", transition=" + this.c + ")";
    }
}
