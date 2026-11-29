package com.oplus.ota.util.livenotice;

import com.heytap.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes2.dex */
class Divider extends Component {

    @o7.b("bgColor")
    private final ColorRes mBgColor;

    @o7.b("color")
    private final ColorRes mColor;

    @o7.b("progress")
    private final ProgressBar mProgress;

    @o7.b("size")
    private final Float mSize;

    @o7.b("src")
    private final PicRes mSrc;

    @o7.b(Message.TYPE)
    private final DividerType mType;

    public Divider(DividerType dividerType, PicRes picRes, ColorRes colorRes, ColorRes colorRes2, ProgressBar progressBar, Float f3) {
        this.mType = dividerType;
        this.mSrc = picRes;
        this.mColor = colorRes;
        this.mBgColor = colorRes2;
        this.mProgress = progressBar;
        this.mSize = f3;
    }

    public ColorRes getBgColor() {
        return this.mBgColor;
    }

    public ColorRes getColor() {
        return this.mColor;
    }

    public ProgressBar getProgress() {
        return this.mProgress;
    }

    public Float getSize() {
        return this.mSize;
    }

    public PicRes getSrc() {
        return this.mSrc;
    }

    public DividerType getType() {
        return this.mType;
    }
}
