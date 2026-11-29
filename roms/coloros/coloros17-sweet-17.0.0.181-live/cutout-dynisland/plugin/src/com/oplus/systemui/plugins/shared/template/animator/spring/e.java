package com.oplus.systemui.plugins.shared.template.animator.spring;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final f a;
    public final b b;
    public final f c;

    public e(f targetState, b propertyConfigs, f initialState) {
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(propertyConfigs, "propertyConfigs");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.a = targetState;
        this.b = propertyConfigs;
        this.c = initialState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.a, eVar.a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TransitionPath(targetState=" + this.a + ", propertyConfigs=" + this.b + ", initialState=" + this.c + ")";
    }
}
