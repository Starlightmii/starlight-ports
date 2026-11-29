package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0476q5 {
    public static final P3 b = new P3(19);
    public C0493qm a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0476q5) {
            return Intrinsics.areEqual(this.a, ((C0476q5) obj).a) && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(1000.0f, 1000.0f) == 0 && Float.compare(4.0f, 4.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(4.0f) + com.heytap.log.a.b(1000.0f, com.heytap.log.a.b(0.2f, com.heytap.log.a.b(0.4f, com.heytap.log.a.b(0.0f, com.heytap.log.a.b(0.3f, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "COUISwitchParams(toggleSpring=" + this.a + ", responseDrag=0.3, bounceDrag=0.0, responseAttach=0.4, bounceAttach=0.2, transformVelocity=1000.0, transformDistance=4.0)";
    }
}
