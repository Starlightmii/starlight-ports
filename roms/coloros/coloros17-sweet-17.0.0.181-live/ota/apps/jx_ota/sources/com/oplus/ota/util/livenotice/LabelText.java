package com.oplus.ota.util.livenotice;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.Message;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class LabelText extends Component implements CardSubDataLayout {

    @o7.b("bgColor")
    private final BgColorType mBgColor;

    @o7.b("icon")
    private final Icon mIcon;

    @o7.b("iconPosition")
    private final PositionEnum mIconPosition;

    @o7.b(Constants.MessagerConstants.INTENT_KEY)
    private final IntentRes mIntent;

    @o7.b("strokeColor")
    private final ColorRes mStrokeColor;

    @o7.b("style")
    private final LabelStyle mStyle;

    @o7.b("text")
    private final String mText;

    @o7.b("textAttr")
    private final TextAttr mTextAttr;

    @o7.b("textColor")
    private final ColorRes mTextColor;

    @o7.b("textSize")
    private final Float mTextSize;

    @o7.b("textSpans")
    private final List<SpanAttr> mTextSpans;

    @o7.b(Message.TYPE)
    private final LabelType mType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LabelText(c cVar) {
        super(null);
        cVar.getClass();
        this.mType = null;
        this.mStyle = null;
        this.mIcon = null;
        this.mIconPosition = null;
        this.mText = null;
        this.mTextSize = null;
        this.mTextColor = null;
        this.mTextAttr = null;
        this.mTextSpans = null;
        this.mBgColor = null;
        this.mStrokeColor = null;
        this.mIntent = null;
    }

    public BgColorType getBgColor() {
        return this.mBgColor;
    }

    public Icon getIcon() {
        return this.mIcon;
    }

    public PositionEnum getIconPosition() {
        return this.mIconPosition;
    }

    public IntentRes getIntent() {
        return this.mIntent;
    }

    public ColorRes getStrokeColor() {
        return this.mStrokeColor;
    }

    public LabelStyle getStyle() {
        return this.mStyle;
    }

    public String getText() {
        return this.mText;
    }

    public TextAttr getTextAttr() {
        return this.mTextAttr;
    }

    public ColorRes getTextColor() {
        return this.mTextColor;
    }

    public Float getTextSize() {
        return this.mTextSize;
    }

    public List<SpanAttr> getTextSpans() {
        return this.mTextSpans;
    }

    public LabelType getType() {
        return this.mType;
    }

    public LabelText(String str) {
        super(null);
        this.mType = null;
        this.mStyle = null;
        this.mIcon = null;
        this.mIconPosition = null;
        this.mText = str;
        this.mTextSize = null;
        this.mTextColor = null;
        this.mTextAttr = null;
        this.mTextSpans = null;
        this.mBgColor = null;
        this.mStrokeColor = null;
        this.mIntent = null;
    }
}
