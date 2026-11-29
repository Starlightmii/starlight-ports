package com.coui.appcompat.toolbar;

import okhttp3.internal.http2.Settings;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class ToolbarGroupTransitionParams {
    public static final Companion Companion = new Companion(null);
    private z5.a buttonEnterAlphaSpring;
    private z5.a buttonEnterBlurSpring;
    private float buttonEnterMaxBlurRadius;
    private float buttonEnterScaleFrom;
    private z5.a buttonEnterScaleSpring;
    private z5.a buttonExitAlphaSpring;
    private z5.a buttonExitBlurSpring;
    private float buttonExitMaxBlurRadius;
    private z5.a buttonExitScaleSpring;
    private float buttonExitScaleTo;
    private float buttonGroupExitAlphaMinimumVisibleChange;
    private float buttonGroupExitBlurMinimumVisibleChange;
    private float buttonGroupExitScaleMinimumVisibleChange;
    private z5.a textEnterAlphaSpring;
    private float textExitAlphaMinimumVisibleChange;
    private z5.a textExitAlphaSpring;

    public static final class Companion {
        public /* synthetic */ Companion(ka.f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public ToolbarGroupTransitionParams() {
        this(null, null, null, 0.0f, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    public static /* synthetic */ void getButtonEnterAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getButtonEnterBlurSpring$annotations() {
    }

    public static /* synthetic */ void getButtonEnterMaxBlurRadius$annotations() {
    }

    public static /* synthetic */ void getButtonEnterScaleFrom$annotations() {
    }

    public static /* synthetic */ void getButtonEnterScaleSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitBlurSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitMaxBlurRadius$annotations() {
    }

    public static /* synthetic */ void getButtonExitScaleSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitScaleTo$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitAlphaMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitBlurMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitScaleMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getTextEnterAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getTextExitAlphaMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getTextExitAlphaSpring$annotations() {
    }

    public final z5.a component1() {
        return this.buttonEnterAlphaSpring;
    }

    public final float component10() {
        return this.buttonExitMaxBlurRadius;
    }

    public final float component11() {
        return this.buttonGroupExitAlphaMinimumVisibleChange;
    }

    public final float component12() {
        return this.buttonGroupExitScaleMinimumVisibleChange;
    }

    public final float component13() {
        return this.buttonGroupExitBlurMinimumVisibleChange;
    }

    public final z5.a component14() {
        return this.textEnterAlphaSpring;
    }

    public final z5.a component15() {
        return this.textExitAlphaSpring;
    }

    public final float component16() {
        return this.textExitAlphaMinimumVisibleChange;
    }

    public final z5.a component2() {
        return this.buttonEnterScaleSpring;
    }

    public final z5.a component3() {
        return this.buttonEnterBlurSpring;
    }

    public final float component4() {
        return this.buttonEnterScaleFrom;
    }

    public final float component5() {
        return this.buttonEnterMaxBlurRadius;
    }

    public final z5.a component6() {
        return this.buttonExitAlphaSpring;
    }

    public final z5.a component7() {
        return this.buttonExitScaleSpring;
    }

    public final z5.a component8() {
        return this.buttonExitBlurSpring;
    }

    public final float component9() {
        return this.buttonExitScaleTo;
    }

    public final ToolbarGroupTransitionParams copy(z5.a aVar, z5.a aVar2, z5.a aVar3, float f2, float f10, z5.a aVar4, z5.a aVar5, z5.a aVar6, float f11, float f12, float f13, float f14, float f15, z5.a aVar7, z5.a aVar8, float f16) {
        ka.i.e(aVar, "buttonEnterAlphaSpring");
        ka.i.e(aVar2, "buttonEnterScaleSpring");
        ka.i.e(aVar3, "buttonEnterBlurSpring");
        ka.i.e(aVar4, "buttonExitAlphaSpring");
        ka.i.e(aVar5, "buttonExitScaleSpring");
        ka.i.e(aVar6, "buttonExitBlurSpring");
        ka.i.e(aVar7, "textEnterAlphaSpring");
        ka.i.e(aVar8, "textExitAlphaSpring");
        return new ToolbarGroupTransitionParams(aVar, aVar2, aVar3, f2, f10, aVar4, aVar5, aVar6, f11, f12, f13, f14, f15, aVar7, aVar8, f16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolbarGroupTransitionParams)) {
            return false;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParams = (ToolbarGroupTransitionParams) obj;
        return ka.i.a(this.buttonEnterAlphaSpring, toolbarGroupTransitionParams.buttonEnterAlphaSpring) && ka.i.a(this.buttonEnterScaleSpring, toolbarGroupTransitionParams.buttonEnterScaleSpring) && ka.i.a(this.buttonEnterBlurSpring, toolbarGroupTransitionParams.buttonEnterBlurSpring) && Float.compare(this.buttonEnterScaleFrom, toolbarGroupTransitionParams.buttonEnterScaleFrom) == 0 && Float.compare(this.buttonEnterMaxBlurRadius, toolbarGroupTransitionParams.buttonEnterMaxBlurRadius) == 0 && ka.i.a(this.buttonExitAlphaSpring, toolbarGroupTransitionParams.buttonExitAlphaSpring) && ka.i.a(this.buttonExitScaleSpring, toolbarGroupTransitionParams.buttonExitScaleSpring) && ka.i.a(this.buttonExitBlurSpring, toolbarGroupTransitionParams.buttonExitBlurSpring) && Float.compare(this.buttonExitScaleTo, toolbarGroupTransitionParams.buttonExitScaleTo) == 0 && Float.compare(this.buttonExitMaxBlurRadius, toolbarGroupTransitionParams.buttonExitMaxBlurRadius) == 0 && Float.compare(this.buttonGroupExitAlphaMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitAlphaMinimumVisibleChange) == 0 && Float.compare(this.buttonGroupExitScaleMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitScaleMinimumVisibleChange) == 0 && Float.compare(this.buttonGroupExitBlurMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitBlurMinimumVisibleChange) == 0 && ka.i.a(this.textEnterAlphaSpring, toolbarGroupTransitionParams.textEnterAlphaSpring) && ka.i.a(this.textExitAlphaSpring, toolbarGroupTransitionParams.textExitAlphaSpring) && Float.compare(this.textExitAlphaMinimumVisibleChange, toolbarGroupTransitionParams.textExitAlphaMinimumVisibleChange) == 0;
    }

    public final z5.a getButtonEnterAlphaSpring() {
        return this.buttonEnterAlphaSpring;
    }

    public final z5.a getButtonEnterBlurSpring() {
        return this.buttonEnterBlurSpring;
    }

    public final float getButtonEnterMaxBlurRadius() {
        return this.buttonEnterMaxBlurRadius;
    }

    public final float getButtonEnterScaleFrom() {
        return this.buttonEnterScaleFrom;
    }

    public final z5.a getButtonEnterScaleSpring() {
        return this.buttonEnterScaleSpring;
    }

    public final z5.a getButtonExitAlphaSpring() {
        return this.buttonExitAlphaSpring;
    }

    public final z5.a getButtonExitBlurSpring() {
        return this.buttonExitBlurSpring;
    }

    public final float getButtonExitMaxBlurRadius() {
        return this.buttonExitMaxBlurRadius;
    }

    public final z5.a getButtonExitScaleSpring() {
        return this.buttonExitScaleSpring;
    }

    public final float getButtonExitScaleTo() {
        return this.buttonExitScaleTo;
    }

    public final float getButtonGroupExitAlphaMinimumVisibleChange() {
        return this.buttonGroupExitAlphaMinimumVisibleChange;
    }

    public final float getButtonGroupExitBlurMinimumVisibleChange() {
        return this.buttonGroupExitBlurMinimumVisibleChange;
    }

    public final float getButtonGroupExitScaleMinimumVisibleChange() {
        return this.buttonGroupExitScaleMinimumVisibleChange;
    }

    public final z5.a getTextEnterAlphaSpring() {
        return this.textEnterAlphaSpring;
    }

    public final float getTextExitAlphaMinimumVisibleChange() {
        return this.textExitAlphaMinimumVisibleChange;
    }

    public final z5.a getTextExitAlphaSpring() {
        return this.textExitAlphaSpring;
    }

    public int hashCode() {
        return Float.hashCode(this.textExitAlphaMinimumVisibleChange) + ((this.textExitAlphaSpring.hashCode() + ((this.textEnterAlphaSpring.hashCode() + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d((this.buttonExitBlurSpring.hashCode() + ((this.buttonExitScaleSpring.hashCode() + ((this.buttonExitAlphaSpring.hashCode() + okio.a.d(okio.a.d((this.buttonEnterBlurSpring.hashCode() + ((this.buttonEnterScaleSpring.hashCode() + (this.buttonEnterAlphaSpring.hashCode() * 31)) * 31)) * 31, 31, this.buttonEnterScaleFrom), 31, this.buttonEnterMaxBlurRadius)) * 31)) * 31)) * 31, 31, this.buttonExitScaleTo), 31, this.buttonExitMaxBlurRadius), 31, this.buttonGroupExitAlphaMinimumVisibleChange), 31, this.buttonGroupExitScaleMinimumVisibleChange), 31, this.buttonGroupExitBlurMinimumVisibleChange)) * 31)) * 31);
    }

    public final void setButtonEnterAlphaSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.buttonEnterAlphaSpring = aVar;
    }

    public final void setButtonEnterBlurSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.buttonEnterBlurSpring = aVar;
    }

    public final void setButtonEnterMaxBlurRadius(float f2) {
        this.buttonEnterMaxBlurRadius = f2;
    }

    public final void setButtonEnterScaleFrom(float f2) {
        this.buttonEnterScaleFrom = f2;
    }

    public final void setButtonEnterScaleSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.buttonEnterScaleSpring = aVar;
    }

    public final void setButtonExitAlphaSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.buttonExitAlphaSpring = aVar;
    }

    public final void setButtonExitBlurSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.buttonExitBlurSpring = aVar;
    }

    public final void setButtonExitMaxBlurRadius(float f2) {
        this.buttonExitMaxBlurRadius = f2;
    }

    public final void setButtonExitScaleSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.buttonExitScaleSpring = aVar;
    }

    public final void setButtonExitScaleTo(float f2) {
        this.buttonExitScaleTo = f2;
    }

    public final void setButtonGroupExitAlphaMinimumVisibleChange(float f2) {
        this.buttonGroupExitAlphaMinimumVisibleChange = f2;
    }

    public final void setButtonGroupExitBlurMinimumVisibleChange(float f2) {
        this.buttonGroupExitBlurMinimumVisibleChange = f2;
    }

    public final void setButtonGroupExitScaleMinimumVisibleChange(float f2) {
        this.buttonGroupExitScaleMinimumVisibleChange = f2;
    }

    public final void setTextEnterAlphaSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.textEnterAlphaSpring = aVar;
    }

    public final void setTextExitAlphaMinimumVisibleChange(float f2) {
        this.textExitAlphaMinimumVisibleChange = f2;
    }

    public final void setTextExitAlphaSpring(z5.a aVar) {
        ka.i.e(aVar, "<set-?>");
        this.textExitAlphaSpring = aVar;
    }

    public String toString() {
        return "ToolbarGroupTransitionParams(buttonEnterAlphaSpring=" + this.buttonEnterAlphaSpring + ", buttonEnterScaleSpring=" + this.buttonEnterScaleSpring + ", buttonEnterBlurSpring=" + this.buttonEnterBlurSpring + ", buttonEnterScaleFrom=" + this.buttonEnterScaleFrom + ", buttonEnterMaxBlurRadius=" + this.buttonEnterMaxBlurRadius + ", buttonExitAlphaSpring=" + this.buttonExitAlphaSpring + ", buttonExitScaleSpring=" + this.buttonExitScaleSpring + ", buttonExitBlurSpring=" + this.buttonExitBlurSpring + ", buttonExitScaleTo=" + this.buttonExitScaleTo + ", buttonExitMaxBlurRadius=" + this.buttonExitMaxBlurRadius + ", buttonGroupExitAlphaMinimumVisibleChange=" + this.buttonGroupExitAlphaMinimumVisibleChange + ", buttonGroupExitScaleMinimumVisibleChange=" + this.buttonGroupExitScaleMinimumVisibleChange + ", buttonGroupExitBlurMinimumVisibleChange=" + this.buttonGroupExitBlurMinimumVisibleChange + ", textEnterAlphaSpring=" + this.textEnterAlphaSpring + ", textExitAlphaSpring=" + this.textExitAlphaSpring + ", textExitAlphaMinimumVisibleChange=" + this.textExitAlphaMinimumVisibleChange + ')';
    }

    public ToolbarGroupTransitionParams(z5.a aVar, z5.a aVar2, z5.a aVar3, float f2, float f10, z5.a aVar4, z5.a aVar5, z5.a aVar6, float f11, float f12, float f13, float f14, float f15, z5.a aVar7, z5.a aVar8, float f16) {
        ka.i.e(aVar, "buttonEnterAlphaSpring");
        ka.i.e(aVar2, "buttonEnterScaleSpring");
        ka.i.e(aVar3, "buttonEnterBlurSpring");
        ka.i.e(aVar4, "buttonExitAlphaSpring");
        ka.i.e(aVar5, "buttonExitScaleSpring");
        ka.i.e(aVar6, "buttonExitBlurSpring");
        ka.i.e(aVar7, "textEnterAlphaSpring");
        ka.i.e(aVar8, "textExitAlphaSpring");
        this.buttonEnterAlphaSpring = aVar;
        this.buttonEnterScaleSpring = aVar2;
        this.buttonEnterBlurSpring = aVar3;
        this.buttonEnterScaleFrom = f2;
        this.buttonEnterMaxBlurRadius = f10;
        this.buttonExitAlphaSpring = aVar4;
        this.buttonExitScaleSpring = aVar5;
        this.buttonExitBlurSpring = aVar6;
        this.buttonExitScaleTo = f11;
        this.buttonExitMaxBlurRadius = f12;
        this.buttonGroupExitAlphaMinimumVisibleChange = f13;
        this.buttonGroupExitScaleMinimumVisibleChange = f14;
        this.buttonGroupExitBlurMinimumVisibleChange = f15;
        this.textEnterAlphaSpring = aVar7;
        this.textExitAlphaSpring = aVar8;
        this.textExitAlphaMinimumVisibleChange = f16;
    }

    public /* synthetic */ ToolbarGroupTransitionParams(z5.a aVar, z5.a aVar2, z5.a aVar3, float f2, float f10, z5.a aVar4, z5.a aVar5, z5.a aVar6, float f11, float f12, float f13, float f14, float f15, z5.a aVar7, z5.a aVar8, float f16, int i7, ka.f fVar) {
        this((i7 & 1) != 0 ? new z5.a(0.0f, 0.2f) : aVar, (i7 & 2) != 0 ? new z5.a(0.35f, 0.3f) : aVar2, (i7 & 4) != 0 ? new z5.a(0.0f, 0.2f) : aVar3, (i7 & 8) != 0 ? 0.8f : f2, (i7 & 16) != 0 ? 10.0f : f10, (i7 & 32) != 0 ? new z5.a(0.0f, 0.2f) : aVar4, (i7 & 64) != 0 ? new z5.a(0.0f, 0.2f) : aVar5, (i7 & 128) != 0 ? new z5.a(0.0f, 0.2f) : aVar6, (i7 & CpioConstants.C_IRUSR) == 0 ? f11 : 0.8f, (i7 & 512) == 0 ? f12 : 10.0f, (i7 & 1024) != 0 ? 1.0f : f13, (i7 & 2048) != 0 ? 1.0f : f14, (i7 & 4096) != 0 ? 1.0f : f15, (i7 & 8192) != 0 ? new z5.a(0.0f, 0.2f) : aVar7, (i7 & 16384) != 0 ? new z5.a(0.0f, 0.2f) : aVar8, (i7 & 32768) != 0 ? 1.0f : f16);
    }
}
