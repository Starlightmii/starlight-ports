package com.google.android.material.appbar.olivelink;

import androidx.view.e;
import dc.a;
import g3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u0000 K2\u00020\u0001:\u0001KBk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJt\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010(\u0012\u0004\b,\u0010-\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010(\u0012\u0004\b0\u0010-\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010+R(\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010(\u0012\u0004\b3\u0010-\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010+R(\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010(\u0012\u0004\b6\u0010-\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010+R(\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010(\u0012\u0004\b9\u0010-\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u0010+R(\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\b\u0010(\u0012\u0004\b<\u0010-\u001a\u0004\b:\u0010\u0011\"\u0004\b;\u0010+R(\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\t\u0010(\u0012\u0004\b?\u0010-\u001a\u0004\b=\u0010\u0011\"\u0004\b>\u0010+R(\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\n\u0010(\u0012\u0004\bB\u0010-\u001a\u0004\b@\u0010\u0011\"\u0004\bA\u0010+R(\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\f\u0010C\u0012\u0004\bG\u0010-\u001a\u0004\bD\u0010\u001a\"\u0004\bE\u0010FR(\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\r\u0010C\u0012\u0004\bJ\u0010-\u001a\u0004\bH\u0010\u001a\"\u0004\bI\u0010F¨\u0006L"}, d2 = {"Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;", "", "", "attachResponse", "attachBounce", "followResponse", "followBounce", "followListResponseUp", "followListResponseDown", "followHeaderResponse", "followHeaderBounce", "Lg3/b;", "alphaSpring", "titleAlphaSpring", "<init>", "(FFFFFFFFLg3/b;Lg3/b;)V", "component1", "()F", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Lg3/b;", "component10", "copy", "(FFFFFFFFLg3/b;Lg3/b;)Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getAttachResponse", "setAttachResponse", "(F)V", "getAttachResponse$annotations", "()V", "getAttachBounce", "setAttachBounce", "getAttachBounce$annotations", "getFollowResponse", "setFollowResponse", "getFollowResponse$annotations", "getFollowBounce", "setFollowBounce", "getFollowBounce$annotations", "getFollowListResponseUp", "setFollowListResponseUp", "getFollowListResponseUp$annotations", "getFollowListResponseDown", "setFollowListResponseDown", "getFollowListResponseDown$annotations", "getFollowHeaderResponse", "setFollowHeaderResponse", "getFollowHeaderResponse$annotations", "getFollowHeaderBounce", "setFollowHeaderBounce", "getFollowHeaderBounce$annotations", "Lg3/b;", "getAlphaSpring", "setAlphaSpring", "(Lg3/b;)V", "getAlphaSpring$annotations", "getTitleAlphaSpring", "setTitleAlphaSpring", "getTitleAlphaSpring$annotations", "Companion", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class COUICollapsableAppBarLayoutParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private b alphaSpring;
    private float attachBounce;
    private float attachResponse;
    private float followBounce;
    private float followHeaderBounce;
    private float followHeaderResponse;
    private float followListResponseDown;
    private float followListResponseUp;
    private float followResponse;
    private b titleAlphaSpring;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams$Companion;", "", "()V", "coui-support-toolbar_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAttachResponse() {
        return this.attachResponse;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final b getTitleAlphaSpring() {
        return this.titleAlphaSpring;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getAttachBounce() {
        return this.attachBounce;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getFollowResponse() {
        return this.followResponse;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getFollowBounce() {
        return this.followBounce;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getFollowListResponseUp() {
        return this.followListResponseUp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getFollowListResponseDown() {
        return this.followListResponseDown;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getFollowHeaderResponse() {
        return this.followHeaderResponse;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getFollowHeaderBounce() {
        return this.followHeaderBounce;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final b getAlphaSpring() {
        return this.alphaSpring;
    }

    public final COUICollapsableAppBarLayoutParams copy(float attachResponse, float attachBounce, float followResponse, float followBounce, float followListResponseUp, float followListResponseDown, float followHeaderResponse, float followHeaderBounce, b alphaSpring, b titleAlphaSpring) {
        j.g(alphaSpring, "alphaSpring");
        j.g(titleAlphaSpring, "titleAlphaSpring");
        return new COUICollapsableAppBarLayoutParams(attachResponse, attachBounce, followResponse, followBounce, followListResponseUp, followListResponseDown, followHeaderResponse, followHeaderBounce, alphaSpring, titleAlphaSpring);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof COUICollapsableAppBarLayoutParams)) {
            return false;
        }
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = (COUICollapsableAppBarLayoutParams) other;
        return Float.compare(this.attachResponse, cOUICollapsableAppBarLayoutParams.attachResponse) == 0 && Float.compare(this.attachBounce, cOUICollapsableAppBarLayoutParams.attachBounce) == 0 && Float.compare(this.followResponse, cOUICollapsableAppBarLayoutParams.followResponse) == 0 && Float.compare(this.followBounce, cOUICollapsableAppBarLayoutParams.followBounce) == 0 && Float.compare(this.followListResponseUp, cOUICollapsableAppBarLayoutParams.followListResponseUp) == 0 && Float.compare(this.followListResponseDown, cOUICollapsableAppBarLayoutParams.followListResponseDown) == 0 && Float.compare(this.followHeaderResponse, cOUICollapsableAppBarLayoutParams.followHeaderResponse) == 0 && Float.compare(this.followHeaderBounce, cOUICollapsableAppBarLayoutParams.followHeaderBounce) == 0 && j.b(this.alphaSpring, cOUICollapsableAppBarLayoutParams.alphaSpring) && j.b(this.titleAlphaSpring, cOUICollapsableAppBarLayoutParams.titleAlphaSpring);
    }

    public final b getAlphaSpring() {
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

    public final b getTitleAlphaSpring() {
        return this.titleAlphaSpring;
    }

    public int hashCode() {
        return this.titleAlphaSpring.hashCode() + a.c(this.alphaSpring, e.b(e.b(e.b(e.b(e.b(e.b(e.b(Float.hashCode(this.attachResponse) * 31, 31, this.attachBounce), 31, this.followResponse), 31, this.followBounce), 31, this.followListResponseUp), 31, this.followListResponseDown), 31, this.followHeaderResponse), 31, this.followHeaderBounce), 31);
    }

    public final void setAlphaSpring(b bVar) {
        j.g(bVar, "<set-?>");
        this.alphaSpring = bVar;
    }

    public final void setAttachBounce(float f3) {
        this.attachBounce = f3;
    }

    public final void setAttachResponse(float f3) {
        this.attachResponse = f3;
    }

    public final void setFollowBounce(float f3) {
        this.followBounce = f3;
    }

    public final void setFollowHeaderBounce(float f3) {
        this.followHeaderBounce = f3;
    }

    public final void setFollowHeaderResponse(float f3) {
        this.followHeaderResponse = f3;
    }

    public final void setFollowListResponseDown(float f3) {
        this.followListResponseDown = f3;
    }

    public final void setFollowListResponseUp(float f3) {
        this.followListResponseUp = f3;
    }

    public final void setFollowResponse(float f3) {
        this.followResponse = f3;
    }

    public final void setTitleAlphaSpring(b bVar) {
        j.g(bVar, "<set-?>");
        this.titleAlphaSpring = bVar;
    }

    public String toString() {
        return "COUICollapsableAppBarLayoutParams(attachResponse=" + this.attachResponse + ", attachBounce=" + this.attachBounce + ", followResponse=" + this.followResponse + ", followBounce=" + this.followBounce + ", followListResponseUp=" + this.followListResponseUp + ", followListResponseDown=" + this.followListResponseDown + ", followHeaderResponse=" + this.followHeaderResponse + ", followHeaderBounce=" + this.followHeaderBounce + ", alphaSpring=" + this.alphaSpring + ", titleAlphaSpring=" + this.titleAlphaSpring + ')';
    }

    public COUICollapsableAppBarLayoutParams(float f3, float f10, float f11, float f12, float f13, float f14, float f15, float f16, b alphaSpring, b titleAlphaSpring) {
        j.g(alphaSpring, "alphaSpring");
        j.g(titleAlphaSpring, "titleAlphaSpring");
        this.attachResponse = f3;
        this.attachBounce = f10;
        this.followResponse = f11;
        this.followBounce = f12;
        this.followListResponseUp = f13;
        this.followListResponseDown = f14;
        this.followHeaderResponse = f15;
        this.followHeaderBounce = f16;
        this.alphaSpring = alphaSpring;
        this.titleAlphaSpring = titleAlphaSpring;
    }

    public /* synthetic */ COUICollapsableAppBarLayoutParams(float f3, float f10, float f11, float f12, float f13, float f14, float f15, float f16, b bVar, b bVar2, int i9, f fVar) {
        this((i9 & 1) != 0 ? 0.25f : f3, (i9 & 2) != 0 ? 0.0f : f10, (i9 & 4) != 0 ? 0.3f : f11, (i9 & 8) != 0 ? 0.0f : f12, (i9 & 16) != 0 ? 0.2f : f13, (i9 & 32) != 0 ? 0.1f : f14, (i9 & 64) != 0 ? 0.15f : f15, (i9 & 128) != 0 ? 0.0f : f16, (i9 & 256) != 0 ? new b(0.0f, 0.3f) : bVar, (i9 & 512) != 0 ? new b(0.0f, 0.15f) : bVar2);
    }
}
