package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0670x4 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C0670x4(int i, float f, float f2, float f3, float f4, float f5) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0670x4)) {
            return false;
        }
        C0670x4 c0670x4 = (C0670x4) obj;
        return this.a == c0670x4.a && Float.compare(this.b, c0670x4.b) == 0 && Float.compare(this.c, c0670x4.c) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.d, c0670x4.d) == 0 && Float.compare(this.e, c0670x4.e) == 0 && Float.compare(this.f, c0670x4.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.b(0.0f, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "StrokeEffectParams(strokeType=" + this.a + ", edgeAlpha=" + this.b + ", edgeWidthDp=" + this.c + ", edgeAngle=0.0, shadowFadeIn=" + this.d + ", shadowFadeOut=" + this.e + ", shadowFadeScale=" + this.f + ')';
    }
}
