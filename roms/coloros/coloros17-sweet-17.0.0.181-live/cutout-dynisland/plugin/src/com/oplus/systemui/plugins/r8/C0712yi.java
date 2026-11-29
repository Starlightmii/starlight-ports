package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0712yi {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C0712yi(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0712yi)) {
            return false;
        }
        C0712yi c0712yi = (C0712yi) obj;
        return Float.compare(this.a, c0712yi.a) == 0 && Float.compare(this.b, c0712yi.b) == 0 && Float.compare(this.c, c0712yi.c) == 0 && Float.compare(this.d, c0712yi.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AreaScaleConfig(minArea=" + this.a + ", maxArea=" + this.b + ", minScale=" + this.c + ", maxScale=" + this.d + ')';
    }
}
