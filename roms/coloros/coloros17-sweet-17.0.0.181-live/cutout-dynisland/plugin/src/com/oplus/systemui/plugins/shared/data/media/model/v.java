package com.oplus.systemui.plugins.shared.data.media.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class v {
    public final int a;
    public final Long b;
    public final Long c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public v(int i, Long l, Long l2, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = l;
        this.c = l2;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.a == vVar.a && Intrinsics.areEqual(this.b, vVar.b) && Intrinsics.areEqual(this.c, vVar.c) && this.d == vVar.d && this.e == vVar.e && this.f == vVar.f;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return Boolean.hashCode(this.f) + com.heytap.log.a.d(com.heytap.log.a.d((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "MediaProgress(progress=" + this.a + ", duration=" + this.b + ", currentTime=" + this.c + ", isPlayingState=" + this.d + ", seekBarAvailable=" + this.e + ", seekBarEnable=" + this.f + ")";
    }
}
