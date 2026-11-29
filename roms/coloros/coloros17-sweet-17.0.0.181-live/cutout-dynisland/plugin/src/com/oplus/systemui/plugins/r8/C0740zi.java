package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0740zi {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0740zi)) {
            return false;
        }
        ((C0740zi) obj).getClass();
        return Float.compare(2.0f, 2.0f) == 0 && Float.compare(15.0f, 15.0f) == 0 && Float.compare(0.85f, 0.85f) == 0 && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + com.heytap.log.a.b(0.85f, com.heytap.log.a.b(15.0f, Float.hashCode(2.0f) * 31, 31), 31);
    }

    public final String toString() {
        return "AspectRatioScaleConfig(activationThreshold=2.0, extremeAspectRatio=15.0, baseScale=0.85, extremeScale=1.0)";
    }
}
