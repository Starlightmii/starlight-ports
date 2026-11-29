package com.google.android.material.appbar.olivelink;

import ka.f;
import ka.i;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import z5.a;

/* JADX INFO: loaded from: classes.dex */
public final class COUICollapsableAppBarLayoutParams {
    public static final Companion Companion = new Companion(null);
    private a alphaSpring;
    private float attachBounce;
    private float attachResponse;
    private float followBounce;
    private float followHeaderBounce;
    private float followHeaderResponse;
    private float followListResponseDown;
    private float followListResponseUp;
    private float followResponse;
    private a titleAlphaSpring;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public COUICollapsableAppBarLayoutParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
    }

    public static /* synthetic */ COUICollapsableAppBarLayoutParams copy$default(COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams, float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, a aVar, a aVar2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f2 = cOUICollapsableAppBarLayoutParams.attachResponse;
        }
        if ((i7 & 2) != 0) {
            f10 = cOUICollapsableAppBarLayoutParams.attachBounce;
        }
        if ((i7 & 4) != 0) {
            f11 = cOUICollapsableAppBarLayoutParams.followResponse;
        }
        if ((i7 & 8) != 0) {
            f12 = cOUICollapsableAppBarLayoutParams.followBounce;
        }
        if ((i7 & 16) != 0) {
            f13 = cOUICollapsableAppBarLayoutParams.followListResponseUp;
        }
        if ((i7 & 32) != 0) {
            f14 = cOUICollapsableAppBarLayoutParams.followListResponseDown;
        }
        if ((i7 & 64) != 0) {
            f15 = cOUICollapsableAppBarLayoutParams.followHeaderResponse;
        }
        if ((i7 & 128) != 0) {
            f16 = cOUICollapsableAppBarLayoutParams.followHeaderBounce;
        }
        if ((i7 & CpioConstants.C_IRUSR) != 0) {
            aVar = cOUICollapsableAppBarLayoutParams.alphaSpring;
        }
        if ((i7 & 512) != 0) {
            aVar2 = cOUICollapsableAppBarLayoutParams.titleAlphaSpring;
        }
        a aVar3 = aVar;
        a aVar4 = aVar2;
        float f17 = f15;
        float f18 = f16;
        float f19 = f13;
        float f20 = f14;
        return cOUICollapsableAppBarLayoutParams.copy(f2, f10, f11, f12, f19, f20, f17, f18, aVar3, aVar4);
    }

    public static /* synthetic */ void getAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getAttachBounce$annotations() {
    }

    public static /* synthetic */ void getAttachResponse$annotations() {
    }

    public static /* synthetic */ void getFollowBounce$annotations() {
    }

    public static /* synthetic */ void getFollowHeaderBounce$annotations() {
    }

    public static /* synthetic */ void getFollowHeaderResponse$annotations() {
    }

    public static /* synthetic */ void getFollowListResponseDown$annotations() {
    }

    public static /* synthetic */ void getFollowListResponseUp$annotations() {
    }

    public static /* synthetic */ void getFollowResponse$annotations() {
    }

    public static /* synthetic */ void getTitleAlphaSpring$annotations() {
    }

    public final float component1() {
        return this.attachResponse;
    }

    public final a component10() {
        return this.titleAlphaSpring;
    }

    public final float component2() {
        return this.attachBounce;
    }

    public final float component3() {
        return this.followResponse;
    }

    public final float component4() {
        return this.followBounce;
    }

    public final float component5() {
        return this.followListResponseUp;
    }

    public final float component6() {
        return this.followListResponseDown;
    }

    public final float component7() {
        return this.followHeaderResponse;
    }

    public final float component8() {
        return this.followHeaderBounce;
    }

    public final a component9() {
        return this.alphaSpring;
    }

    public final COUICollapsableAppBarLayoutParams copy(float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, a aVar, a aVar2) {
        i.e(aVar, "alphaSpring");
        i.e(aVar2, "titleAlphaSpring");
        return new COUICollapsableAppBarLayoutParams(f2, f10, f11, f12, f13, f14, f15, f16, aVar, aVar2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof COUICollapsableAppBarLayoutParams)) {
            return false;
        }
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = (COUICollapsableAppBarLayoutParams) obj;
        return Float.compare(this.attachResponse, cOUICollapsableAppBarLayoutParams.attachResponse) == 0 && Float.compare(this.attachBounce, cOUICollapsableAppBarLayoutParams.attachBounce) == 0 && Float.compare(this.followResponse, cOUICollapsableAppBarLayoutParams.followResponse) == 0 && Float.compare(this.followBounce, cOUICollapsableAppBarLayoutParams.followBounce) == 0 && Float.compare(this.followListResponseUp, cOUICollapsableAppBarLayoutParams.followListResponseUp) == 0 && Float.compare(this.followListResponseDown, cOUICollapsableAppBarLayoutParams.followListResponseDown) == 0 && Float.compare(this.followHeaderResponse, cOUICollapsableAppBarLayoutParams.followHeaderResponse) == 0 && Float.compare(this.followHeaderBounce, cOUICollapsableAppBarLayoutParams.followHeaderBounce) == 0 && i.a(this.alphaSpring, cOUICollapsableAppBarLayoutParams.alphaSpring) && i.a(this.titleAlphaSpring, cOUICollapsableAppBarLayoutParams.titleAlphaSpring);
    }

    public final a getAlphaSpring() {
        return this.alphaSpring;
    }

    public final float getAttachBounce() {
        return this.attachBounce;
    }

    public final float getAttachResponse() {
        return this.attachResponse;
    }

    public final float getFollowBounce() {
        return this.followBounce;
    }

    public final float getFollowHeaderBounce() {
        return this.followHeaderBounce;
    }

    public final float getFollowHeaderResponse() {
        return this.followHeaderResponse;
    }

    public final float getFollowListResponseDown() {
        return this.followListResponseDown;
    }

    public final float getFollowListResponseUp() {
        return this.followListResponseUp;
    }

    public final float getFollowResponse() {
        return this.followResponse;
    }

    public final a getTitleAlphaSpring() {
        return this.titleAlphaSpring;
    }

    public int hashCode() {
        return this.titleAlphaSpring.hashCode() + ((this.alphaSpring.hashCode() + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(this.attachResponse) * 31, 31, this.attachBounce), 31, this.followResponse), 31, this.followBounce), 31, this.followListResponseUp), 31, this.followListResponseDown), 31, this.followHeaderResponse), 31, this.followHeaderBounce)) * 31);
    }

    public final void setAlphaSpring(a aVar) {
        i.e(aVar, "<set-?>");
        this.alphaSpring = aVar;
    }

    public final void setAttachBounce(float f2) {
        this.attachBounce = f2;
    }

    public final void setAttachResponse(float f2) {
        this.attachResponse = f2;
    }

    public final void setFollowBounce(float f2) {
        this.followBounce = f2;
    }

    public final void setFollowHeaderBounce(float f2) {
        this.followHeaderBounce = f2;
    }

    public final void setFollowHeaderResponse(float f2) {
        this.followHeaderResponse = f2;
    }

    public final void setFollowListResponseDown(float f2) {
        this.followListResponseDown = f2;
    }

    public final void setFollowListResponseUp(float f2) {
        this.followListResponseUp = f2;
    }

    public final void setFollowResponse(float f2) {
        this.followResponse = f2;
    }

    public final void setTitleAlphaSpring(a aVar) {
        i.e(aVar, "<set-?>");
        this.titleAlphaSpring = aVar;
    }

    public String toString() {
        return "COUICollapsableAppBarLayoutParams(attachResponse=" + this.attachResponse + ", attachBounce=" + this.attachBounce + ", followResponse=" + this.followResponse + ", followBounce=" + this.followBounce + ", followListResponseUp=" + this.followListResponseUp + ", followListResponseDown=" + this.followListResponseDown + ", followHeaderResponse=" + this.followHeaderResponse + ", followHeaderBounce=" + this.followHeaderBounce + ", alphaSpring=" + this.alphaSpring + ", titleAlphaSpring=" + this.titleAlphaSpring + ')';
    }

    public COUICollapsableAppBarLayoutParams(float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, a aVar, a aVar2) {
        i.e(aVar, "alphaSpring");
        i.e(aVar2, "titleAlphaSpring");
        this.attachResponse = f2;
        this.attachBounce = f10;
        this.followResponse = f11;
        this.followBounce = f12;
        this.followListResponseUp = f13;
        this.followListResponseDown = f14;
        this.followHeaderResponse = f15;
        this.followHeaderBounce = f16;
        this.alphaSpring = aVar;
        this.titleAlphaSpring = aVar2;
    }

    public /* synthetic */ COUICollapsableAppBarLayoutParams(float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16, a aVar, a aVar2, int i7, f fVar) {
        this((i7 & 1) != 0 ? 0.25f : f2, (i7 & 2) != 0 ? 0.0f : f10, (i7 & 4) != 0 ? 0.3f : f11, (i7 & 8) != 0 ? 0.0f : f12, (i7 & 16) != 0 ? 0.2f : f13, (i7 & 32) != 0 ? 0.1f : f14, (i7 & 64) != 0 ? 0.15f : f15, (i7 & 128) != 0 ? 0.0f : f16, (i7 & CpioConstants.C_IRUSR) != 0 ? new a(0.0f, 0.3f) : aVar, (i7 & 512) != 0 ? new a(0.0f, 0.15f) : aVar2);
    }
}
