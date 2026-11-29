package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Di {
    public final float a;
    public final float b;
    public final C0195g3 c;

    public Di(float f, float f2, C0195g3 bezier) {
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        this.a = f;
        this.b = f2;
        this.c = bezier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Di)) {
            return false;
        }
        Di di = (Di) obj;
        return Float.compare(this.a, di.a) == 0 && Float.compare(this.b, di.b) == 0 && Float.compare(2.0f, 2.0f) == 0 && Float.compare(15.0f, 15.0f) == 0 && Float.compare(0.85f, 0.85f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Intrinsics.areEqual(this.c, di.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + com.heytap.log.a.b(1.0f, com.heytap.log.a.b(0.85f, com.heytap.log.a.b(15.0f, com.heytap.log.a.b(2.0f, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "PressScaleTuning(mappingMinArea=" + this.a + ", mappingMaxArea=" + this.b + ", aspectActivationThreshold=2.0, aspectExtremeRatio=15.0, aspectBaseScale=0.85, aspectExtremeScale=1.0, bezier=" + this.c + ')';
    }
}
