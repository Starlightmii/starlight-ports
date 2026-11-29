package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Ai {
    public final float a;
    public final boolean b;
    public final float c;
    public final float d;

    public Ai(float f, float f2, float f3, boolean z) {
        this.a = f;
        this.b = z;
        this.c = f2;
        this.d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ai)) {
            return false;
        }
        Ai ai = (Ai) obj;
        return Float.compare(this.a, ai.a) == 0 && this.b == ai.b && Float.compare(this.c, ai.c) == 0 && Float.compare(this.d, ai.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + com.heytap.log.a.b(this.c, com.heytap.log.a.d(Float.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "UniformScaleBreakdown(areaScale=" + this.a + ", arChannelActive=" + this.b + ", arScale=" + this.c + ", blendedScale=" + this.d + ')';
    }
}
