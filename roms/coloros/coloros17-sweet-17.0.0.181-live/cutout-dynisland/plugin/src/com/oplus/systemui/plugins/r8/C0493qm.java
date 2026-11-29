package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0493qm {
    public final float a;
    public final float b;

    public C0493qm(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0493qm)) {
            return false;
        }
        C0493qm c0493qm = (C0493qm) obj;
        return Float.compare(this.a, c0493qm.a) == 0 && Float.compare(this.b, c0493qm.b) == 0 && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "SpringData(bounce=" + this.a + ", response=" + this.b + ", velocity=0.0)";
    }
}
