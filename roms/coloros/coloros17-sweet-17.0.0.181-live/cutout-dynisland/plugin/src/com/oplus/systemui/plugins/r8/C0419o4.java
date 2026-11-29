package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.o4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0419o4 {
    public static final P3 c = new P3(18);
    public C0493qm a;
    public C0493qm b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0419o4)) {
            return false;
        }
        C0419o4 c0419o4 = (C0419o4) obj;
        return Intrinsics.areEqual(this.a, c0419o4.a) && Intrinsics.areEqual(this.b, c0419o4.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "COUIIntentSeekBarParams(initialLoadingSpring=" + this.a + ", bufferingSpring=" + this.b + ')';
    }
}
