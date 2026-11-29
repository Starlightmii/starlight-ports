package com.oplus.systemui.plugins.seedling.data.interactor;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final r b = new r(0);
    public static final r c = new r(1);
    public static final r d = new r(2);
    public static final r e = new r(4);
    public static final r f = new r(8);
    public static final r g = new r(16);
    public final int a;

    public r(int i) {
        this.a = i;
    }

    public final r a(r other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new r(this.a & other.a);
    }

    public final boolean b() {
        r rVar = c;
        return Intrinsics.areEqual(a(rVar), rVar);
    }

    public final r c(r other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new r(this.a | other.a);
    }

    public final r d(r other) {
        Intrinsics.checkNotNullParameter(other, "rmState");
        if (a(other).a == 0) {
            return this;
        }
        Intrinsics.checkNotNullParameter(other, "other");
        return new r(this.a ^ other.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(r.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.data.interactor.LiveAlertState");
        return this.a == ((r) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return com.heytap.log.a.i(new StringBuilder("SeedlingState("), this.a, ")");
    }
}
