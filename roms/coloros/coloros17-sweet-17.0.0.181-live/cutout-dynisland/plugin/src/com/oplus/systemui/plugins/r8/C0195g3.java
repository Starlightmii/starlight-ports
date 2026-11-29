package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0195g3 {
    public final float a;
    public final float b;
    public final float c;

    public C0195g3(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0195g3)) {
            return false;
        }
        C0195g3 c0195g3 = (C0195g3) obj;
        return Float.compare(this.a, c0195g3.a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.b, c0195g3.b) == 0 && Float.compare(this.c, c0195g3.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + com.heytap.log.a.b(this.b, com.heytap.log.a.b(0.0f, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "BezierData(x1=" + this.a + ", y1=0.0, x2=" + this.b + ", y2=" + this.c + ')';
    }
}
