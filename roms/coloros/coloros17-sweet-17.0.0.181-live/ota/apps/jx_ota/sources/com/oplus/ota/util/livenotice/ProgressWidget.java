package com.oplus.ota.util.livenotice;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes2.dex */
class ProgressWidget extends Component implements IconOrProgressWidget, CardSubDataLayout {

    @o7.b("bgColor")
    private final ColorRes mBgColor;

    @o7.b("color")
    private final ColorRes mColor;

    @o7.b("icon")
    private final Icon mIcon;

    @o7.b(Constants.MessagerConstants.INTENT_KEY)
    private final IntentRes mIntent;

    @o7.b("progress")
    private final float mProgress;

    @o7.b("ring")
    private final GradientRes mRing;

    @o7.b("showProgress")
    private final Integer mShowProgress;

    @o7.b("size")
    private final SizeEnum mSize;

    @o7.b(Message.TYPE)
    private final WidgetType mType;

    private ProgressWidget(f fVar) {
        throw null;
    }

    public ColorRes getBgColor() {
        return this.mBgColor;
    }

    public ColorRes getColor() {
        return this.mColor;
    }

    public Icon getIcon() {
        return this.mIcon;
    }

    public IntentRes getIntent() {
        return this.mIntent;
    }

    public float getProgress() {
        return this.mProgress;
    }

    public GradientRes getRing() {
        return this.mRing;
    }

    public Integer getShowProgress() {
        return this.mShowProgress;
    }

    public SizeEnum getSize() {
        return this.mSize;
    }

    public WidgetType getType() {
        return this.mType;
    }
}
