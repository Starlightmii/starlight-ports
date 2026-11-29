package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class SymLayout extends AreaLayout implements CapsuleLayout, CardHeaderLayout, CardExtensionDataLayout {

    @o7.b("firstContent")
    private final LabelText mFirstContent;

    @o7.b("firstIcon")
    private final IconOrProgressWidget mFirstIcon;

    @o7.b("firstLabel")
    private final LabelText mFirstLabel;

    @o7.b("firstTitle")
    private final LabelText mFirstTitle;

    @o7.b("lastContent")
    private final LabelText mLastContent;

    @o7.b("lastIcon")
    private final IconOrProgressWidget mLastIcon;

    @o7.b("lastLabel")
    private final LabelText mLastLabel;

    @o7.b("lastTitle")
    private final LabelText mLastTitle;

    @o7.b("spaceIcon")
    private final IconOrProgressWidget mSpaceIcon;

    @o7.b("spaceSubText")
    private final LabelText mSpaceSubText;

    @o7.b("spaceSubsText")
    private final LabelText mSpaceSubsText;

    @o7.b("spaceText")
    private final LabelText mSpaceText;

    public static class Builder {
        private AreaAttr mAttr;
        private LabelText mFirstContent;
        private IconOrProgressWidget mFirstIcon;
        private LabelText mFirstLabel;
        private LabelText mFirstTitle;
        private LabelText mLastContent;
        private IconOrProgressWidget mLastIcon;
        private LabelText mLastLabel;
        private LabelText mLastTitle;
        private IconOrProgressWidget mSpaceIcon;
        private LabelText mSpaceSubText;
        private LabelText mSpaceSubsText;
        private LabelText mSpaceText;
        private String mType = "t_sym";

        public Builder attr(AreaAttr areaAttr) {
            this.mAttr = areaAttr;
            return this;
        }

        public SymLayout build() {
            return new SymLayout(this, 0);
        }

        public Builder firstContent(LabelText labelText) {
            this.mFirstContent = labelText;
            return this;
        }

        public Builder firstIcon(IconOrProgressWidget iconOrProgressWidget) {
            this.mFirstIcon = iconOrProgressWidget;
            return this;
        }

        public Builder firstLabel(LabelText labelText) {
            this.mFirstLabel = labelText;
            return this;
        }

        public Builder firstTitle(LabelText labelText) {
            this.mFirstTitle = labelText;
            return this;
        }

        public Builder lastContent(LabelText labelText) {
            this.mLastContent = labelText;
            return this;
        }

        public Builder lastIcon(IconOrProgressWidget iconOrProgressWidget) {
            this.mLastIcon = iconOrProgressWidget;
            return this;
        }

        public Builder lastLabel(LabelText labelText) {
            this.mLastLabel = labelText;
            return this;
        }

        public Builder lastTitle(LabelText labelText) {
            this.mLastTitle = labelText;
            return this;
        }

        public Builder spaceIcon(IconOrProgressWidget iconOrProgressWidget) {
            this.mSpaceIcon = iconOrProgressWidget;
            return this;
        }

        public Builder spaceSubText(LabelText labelText) {
            this.mSpaceSubText = labelText;
            return this;
        }

        public Builder spaceSubsText(LabelText labelText) {
            this.mSpaceSubsText = labelText;
            return this;
        }

        public Builder spaceText(LabelText labelText) {
            this.mSpaceText = labelText;
            return this;
        }

        public Builder type(String str) {
            this.mType = str;
            return this;
        }
    }

    public /* synthetic */ SymLayout(Builder builder, int i9) {
        this(builder);
    }

    public LabelText getFirstContent() {
        return this.mFirstContent;
    }

    public IconOrProgressWidget getFirstIcon() {
        return this.mFirstIcon;
    }

    public LabelText getFirstLabel() {
        return this.mFirstLabel;
    }

    public LabelText getFirstTitle() {
        return this.mFirstTitle;
    }

    public LabelText getLastContent() {
        return this.mLastContent;
    }

    public IconOrProgressWidget getLastIcon() {
        return this.mLastIcon;
    }

    public LabelText getLastLabel() {
        return this.mLastLabel;
    }

    public LabelText getLastTitle() {
        return this.mLastTitle;
    }

    public IconOrProgressWidget getSpaceIcon() {
        return this.mSpaceIcon;
    }

    public LabelText getSpaceSubText() {
        return this.mSpaceSubText;
    }

    public LabelText getSpaceSubsText() {
        return this.mSpaceSubsText;
    }

    public LabelText getSpaceText() {
        return this.mSpaceText;
    }

    private SymLayout(Builder builder) {
        super(builder.mType != null ? builder.mType : "t_sym", builder.mAttr);
        this.mFirstIcon = builder.mFirstIcon;
        this.mFirstTitle = builder.mFirstTitle;
        this.mFirstLabel = builder.mFirstLabel;
        this.mFirstContent = builder.mFirstContent;
        this.mLastIcon = builder.mLastIcon;
        this.mLastTitle = builder.mLastTitle;
        this.mLastLabel = builder.mLastLabel;
        this.mLastContent = builder.mLastContent;
        this.mSpaceText = builder.mSpaceText;
        this.mSpaceIcon = builder.mSpaceIcon;
        this.mSpaceSubText = builder.mSpaceSubText;
        this.mSpaceSubsText = builder.mSpaceSubsText;
    }
}
