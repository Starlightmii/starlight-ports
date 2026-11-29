package com.oplus.vfxsdk.naive.coe.engine;

/* JADX INFO: loaded from: classes2.dex */
public class RenderStateInfo {
    private int blendDstFactor;
    private int blendDstFactorAlpha;
    private boolean blendEnable;
    private int blendSrcFactor;
    private int blendSrcFactorAlpha;

    public RenderStateInfo() {
        this.blendEnable = false;
        this.blendSrcFactor = 770;
        this.blendDstFactor = 771;
        this.blendSrcFactorAlpha = 770;
        this.blendDstFactorAlpha = 771;
    }

    public int getBlendDstFactor() {
        return this.blendDstFactor;
    }

    public int getBlendDstFactorAlpha() {
        return this.blendDstFactorAlpha;
    }

    public boolean getBlendEnable() {
        return this.blendEnable;
    }

    public int getBlendSrcFactor() {
        return this.blendSrcFactor;
    }

    public int getBlendSrcFactorAlpha() {
        return this.blendSrcFactorAlpha;
    }

    public void setBlendDstFactor(int i) {
        this.blendDstFactor = i;
    }

    public void setBlendDstFactorAlpha(int i) {
        this.blendDstFactorAlpha = i;
    }

    public void setBlendEnable(boolean z) {
        this.blendEnable = z;
    }

    public void setBlendSrcFactor(int i) {
        this.blendSrcFactor = i;
    }

    public void setBlendSrcFactorAlpha(int i) {
        this.blendSrcFactorAlpha = i;
    }

    public RenderStateInfo(boolean z, int i, int i2) {
        this.blendSrcFactorAlpha = 770;
        this.blendDstFactorAlpha = 771;
        this.blendEnable = z;
        this.blendSrcFactor = i;
        this.blendDstFactor = i2;
    }

    public RenderStateInfo(boolean z, int i, int i2, int i3, int i4) {
        this.blendEnable = z;
        this.blendSrcFactor = i;
        this.blendDstFactor = i2;
        this.blendSrcFactorAlpha = i3;
        this.blendDstFactorAlpha = i4;
    }
}
