package com.oplus.systemui.plugins.seedling.capsule.animation;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0794c {
    public float a;
    public float b;
    public float c = 0.0f;
    public float d = 0.0f;

    public C0794c(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0794c)) {
            return false;
        }
        C0794c c0794c = (C0794c) obj;
        return Float.compare(this.a, c0794c.a) == 0 && Float.compare(this.b, c0794c.b) == 0 && Float.compare(this.c, c0794c.c) == 0 && Float.compare(this.d, c0794c.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimatorState(width=" + this.a + ", height=" + this.b + ", shadowAlpha=" + this.c + ", blurRadius=" + this.d + ")";
    }
}
