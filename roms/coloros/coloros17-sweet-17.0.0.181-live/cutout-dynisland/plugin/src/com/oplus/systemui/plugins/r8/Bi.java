package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public final class Bi {
    public static final C0730z8 h = new C0730z8(15);
    public C0493qm a;
    public C0493qm b;
    public C0493qm c;
    public C0493qm d;
    public C0493qm e;
    public C0493qm f;
    public C0195g3 g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bi)) {
            return false;
        }
        Bi bi = (Bi) obj;
        return Intrinsics.areEqual(this.a, bi.a) && Intrinsics.areEqual(this.b, bi.b) && Intrinsics.areEqual(this.c, bi.c) && Intrinsics.areEqual(this.d, bi.d) && Intrinsics.areEqual(this.e, bi.e) && Intrinsics.areEqual(this.f, bi.f) && Float.compare(1.17f, 1.17f) == 0 && Float.compare(1.2f, 1.2f) == 0 && Float.compare(2.0f, 2.0f) == 0 && Float.compare(0.85f, 0.85f) == 0 && Float.compare(0.97f, 0.97f) == 0 && Float.compare(15.0f, 15.0f) == 0 && Float.compare(0.85f, 0.85f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Intrinsics.areEqual(this.g, bi.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + com.heytap.log.a.b(1.0f, com.heytap.log.a.b(0.85f, com.heytap.log.a.b(15.0f, com.heytap.log.a.b(0.97f, com.heytap.log.a.b(0.85f, com.heytap.log.a.c(EntranceTypeKt.ENTRANCE_HOST_ID_POI, com.heytap.log.a.c(20, com.heytap.log.a.b(2.0f, com.heytap.log.a.b(1.2f, com.heytap.log.a.b(1.17f, (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "PressParams(jellyPressSpring=" + this.a + ", jellyHandupSpring=" + this.b + ", candyPressSpring=" + this.c + ", candyHandUpSpring=" + this.d + ", enlargePressSpring=" + this.e + ", enlargeHandUpSpring=" + this.f + ", enlargeScaleRangeMin=1.17, enlargeScaleRangeMax=1.2, aspectActivationThreshold=2.0, minAreaWidthDp=20, maxAreaWidthDp=150, scaleRangeMin=0.85, scaleRangeMax=0.97, aspectExtremeRatio=15.0, aspectBaseScale=0.85, aspectExtremeScale=1.0, bezier=" + this.g + ')';
    }
}
