package com.oplus.ota.util.livenotice;

import com.heytap.backup.sdk.common.utils.Constants;

/* JADX INFO: loaded from: classes2.dex */
class Icon extends Component implements IconOrProgressWidget, CardSubDataLayout {

    @o7.b("anim")
    private final AnimRes mAnim;

    @o7.b("cornerEnable")
    private final Boolean mCornerEnable;

    @o7.b("icon")
    private final PicRes mIcon;

    @o7.b(Constants.MessagerConstants.INTENT_KEY)
    private final IntentRes mIntent;

    @o7.b("shape")
    private final ShapeEnum mShape;

    @o7.b("size")
    private final SizeEnum mSize;

    public Icon(PicRes picRes, SizeEnum sizeEnum, AnimRes animRes, ShapeEnum shapeEnum, Boolean bool, IntentRes intentRes) {
        this.mIcon = picRes;
        this.mSize = sizeEnum;
        this.mAnim = animRes;
        this.mShape = shapeEnum;
        this.mCornerEnable = bool;
        this.mIntent = intentRes;
    }

    public AnimRes getAnim() {
        return this.mAnim;
    }

    public Boolean getCornerEnable() {
        return this.mCornerEnable;
    }

    public PicRes getIcon() {
        return this.mIcon;
    }

    public IntentRes getIntent() {
        return this.mIntent;
    }

    public ShapeEnum getShape() {
        return this.mShape;
    }

    public SizeEnum getSize() {
        return this.mSize;
    }
}
