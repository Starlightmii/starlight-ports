package com.oplus.systemui.plugins.r8;

import android.graphics.BlendMode;

/* JADX INFO: loaded from: classes.dex */
public final class Z4 {
    public final BlendMode a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public Z4(BlendMode blendMode, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.a = blendMode;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = f7;
        this.i = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z4)) {
            return false;
        }
        Z4 z4 = (Z4) obj;
        return this.a == z4.a && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.b, z4.b) == 0 && Float.compare(this.c, z4.c) == 0 && Float.compare(this.d, z4.d) == 0 && Float.compare(this.e, z4.e) == 0 && Float.compare(this.f, z4.f) == 0 && Float.compare(this.g, z4.g) == 0 && Float.compare(this.h, z4.h) == 0 && Float.compare(this.i, z4.i) == 0;
    }

    public final int hashCode() {
        BlendMode blendMode = this.a;
        return Float.hashCode(this.i) + com.heytap.log.a.b(this.h, com.heytap.log.a.b(this.g, com.heytap.log.a.b(this.f, com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, com.heytap.log.a.b(0.0f, (blendMode == null ? 0 : blendMode.hashCode()) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "SpotLightParams(mBlendMode=" + this.a + ", mStartIntensity=0.0, mEndIntensity=" + this.b + ", mStartRadius=" + this.c + ", mEndRadius=" + this.d + ", mLightHeight=" + this.e + ", mAmbientStrength=" + this.f + ", mDiffuseStrength=" + this.g + ", mDitherN=" + this.h + ", mNoise=" + this.i + ')';
    }
}
