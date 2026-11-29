package com.coui.appcompat.toolbar;

import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes.dex */
public final class AppBarBlurParams {
    public static final Companion Companion = new Companion(null);
    private float endBlurRadius;
    private float gradientAlpha0;
    private float gradientAlpha1;
    private float gradientAlpha2;
    private float gradientBlurSpeed;
    private float gradientPos0;
    private float gradientPos1;
    private float gradientPos2;
    private float startBlurRadius;

    public static final class Companion {
        public /* synthetic */ Companion(ka.f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public AppBarBlurParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, UnixStat.DEFAULT_LINK_PERM, null);
    }

    public static /* synthetic */ AppBarBlurParams copy$default(AppBarBlurParams appBarBlurParams, float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f2 = appBarBlurParams.startBlurRadius;
        }
        if ((i7 & 2) != 0) {
            f10 = appBarBlurParams.endBlurRadius;
        }
        if ((i7 & 4) != 0) {
            f11 = appBarBlurParams.gradientBlurSpeed;
        }
        if ((i7 & 8) != 0) {
            f12 = appBarBlurParams.gradientPos0;
        }
        if ((i7 & 16) != 0) {
            f13 = appBarBlurParams.gradientPos1;
        }
        if ((i7 & 32) != 0) {
            f14 = appBarBlurParams.gradientPos2;
        }
        if ((i7 & 64) != 0) {
            f15 = appBarBlurParams.gradientAlpha0;
        }
        if ((i7 & 128) != 0) {
            f16 = appBarBlurParams.gradientAlpha1;
        }
        if ((i7 & CpioConstants.C_IRUSR) != 0) {
            f17 = appBarBlurParams.gradientAlpha2;
        }
        float f18 = f16;
        float f19 = f17;
        float f20 = f14;
        float f21 = f15;
        float f22 = f13;
        float f23 = f11;
        return appBarBlurParams.copy(f2, f10, f23, f12, f22, f20, f21, f18, f19);
    }

    public static /* synthetic */ void getEndBlurRadius$annotations() {
    }

    public static /* synthetic */ void getGradientAlpha0$annotations() {
    }

    public static /* synthetic */ void getGradientAlpha1$annotations() {
    }

    public static /* synthetic */ void getGradientAlpha2$annotations() {
    }

    public static /* synthetic */ void getGradientBlurSpeed$annotations() {
    }

    public static /* synthetic */ void getGradientPos0$annotations() {
    }

    public static /* synthetic */ void getGradientPos1$annotations() {
    }

    public static /* synthetic */ void getGradientPos2$annotations() {
    }

    public static /* synthetic */ void getStartBlurRadius$annotations() {
    }

    public final float component1() {
        return this.startBlurRadius;
    }

    public final float component2() {
        return this.endBlurRadius;
    }

    public final float component3() {
        return this.gradientBlurSpeed;
    }

    public final float component4() {
        return this.gradientPos0;
    }

    public final float component5() {
        return this.gradientPos1;
    }

    public final float component6() {
        return this.gradientPos2;
    }

    public final float component7() {
        return this.gradientAlpha0;
    }

    public final float component8() {
        return this.gradientAlpha1;
    }

    public final float component9() {
        return this.gradientAlpha2;
    }

    public final AppBarBlurParams copy(float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return new AppBarBlurParams(f2, f10, f11, f12, f13, f14, f15, f16, f17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBarBlurParams)) {
            return false;
        }
        AppBarBlurParams appBarBlurParams = (AppBarBlurParams) obj;
        return Float.compare(this.startBlurRadius, appBarBlurParams.startBlurRadius) == 0 && Float.compare(this.endBlurRadius, appBarBlurParams.endBlurRadius) == 0 && Float.compare(this.gradientBlurSpeed, appBarBlurParams.gradientBlurSpeed) == 0 && Float.compare(this.gradientPos0, appBarBlurParams.gradientPos0) == 0 && Float.compare(this.gradientPos1, appBarBlurParams.gradientPos1) == 0 && Float.compare(this.gradientPos2, appBarBlurParams.gradientPos2) == 0 && Float.compare(this.gradientAlpha0, appBarBlurParams.gradientAlpha0) == 0 && Float.compare(this.gradientAlpha1, appBarBlurParams.gradientAlpha1) == 0 && Float.compare(this.gradientAlpha2, appBarBlurParams.gradientAlpha2) == 0;
    }

    public final float getEndBlurRadius() {
        return this.endBlurRadius;
    }

    public final float getGradientAlpha0() {
        return this.gradientAlpha0;
    }

    public final float getGradientAlpha1() {
        return this.gradientAlpha1;
    }

    public final float getGradientAlpha2() {
        return this.gradientAlpha2;
    }

    public final float getGradientBlurSpeed() {
        return this.gradientBlurSpeed;
    }

    public final float getGradientPos0() {
        return this.gradientPos0;
    }

    public final float getGradientPos1() {
        return this.gradientPos1;
    }

    public final float getGradientPos2() {
        return this.gradientPos2;
    }

    public final float getStartBlurRadius() {
        return this.startBlurRadius;
    }

    public int hashCode() {
        return Float.hashCode(this.gradientAlpha2) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.startBlurRadius) * 31, 31, this.endBlurRadius), 31, this.gradientBlurSpeed), 31, this.gradientPos0), 31, this.gradientPos1), 31, this.gradientPos2), 31, this.gradientAlpha0), 31, this.gradientAlpha1);
    }

    public final void setEndBlurRadius(float f2) {
        this.endBlurRadius = f2;
    }

    public final void setGradientAlpha0(float f2) {
        this.gradientAlpha0 = f2;
    }

    public final void setGradientAlpha1(float f2) {
        this.gradientAlpha1 = f2;
    }

    public final void setGradientAlpha2(float f2) {
        this.gradientAlpha2 = f2;
    }

    public final void setGradientBlurSpeed(float f2) {
        this.gradientBlurSpeed = f2;
    }

    public final void setGradientPos0(float f2) {
        this.gradientPos0 = f2;
    }

    public final void setGradientPos1(float f2) {
        this.gradientPos1 = f2;
    }

    public final void setGradientPos2(float f2) {
        this.gradientPos2 = f2;
    }

    public final void setStartBlurRadius(float f2) {
        this.startBlurRadius = f2;
    }

    public String toString() {
        return "AppBarBlurParams(startBlurRadius=" + this.startBlurRadius + ", endBlurRadius=" + this.endBlurRadius + ", gradientBlurSpeed=" + this.gradientBlurSpeed + ", gradientPos0=" + this.gradientPos0 + ", gradientPos1=" + this.gradientPos1 + ", gradientPos2=" + this.gradientPos2 + ", gradientAlpha0=" + this.gradientAlpha0 + ", gradientAlpha1=" + this.gradientAlpha1 + ", gradientAlpha2=" + this.gradientAlpha2 + ')';
    }

    public AppBarBlurParams(float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.startBlurRadius = f2;
        this.endBlurRadius = f10;
        this.gradientBlurSpeed = f11;
        this.gradientPos0 = f12;
        this.gradientPos1 = f13;
        this.gradientPos2 = f14;
        this.gradientAlpha0 = f15;
        this.gradientAlpha1 = f16;
        this.gradientAlpha2 = f17;
    }

    public /* synthetic */ AppBarBlurParams(float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i7, ka.f fVar) {
        this((i7 & 1) != 0 ? 25.0f : f2, (i7 & 2) != 0 ? 0.0f : f10, (i7 & 4) != 0 ? 3.0f : f11, (i7 & 8) != 0 ? 0.0f : f12, (i7 & 16) != 0 ? 0.3f : f13, (i7 & 32) != 0 ? 1.0f : f14, (i7 & 64) != 0 ? 0.0f : f15, (i7 & 128) != 0 ? 0.4f : f16, (i7 & CpioConstants.C_IRUSR) != 0 ? 1.0f : f17);
    }
}
