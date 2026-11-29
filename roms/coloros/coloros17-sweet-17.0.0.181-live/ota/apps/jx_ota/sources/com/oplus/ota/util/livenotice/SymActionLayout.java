package com.oplus.ota.util.livenotice;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class SymActionLayout extends AreaLayout implements CapsuleLayout, CardHeaderLayout {

    @o7.b("firstContent")
    private final LabelText mFirstContent;

    @o7.b("firstIcon")
    private final IconOrProgressWidget mFirstIcon;

    @o7.b("firstLabel")
    private final LabelText mFirstLabel;

    @o7.b("firstTitle")
    private final LabelText mFirstTitle;

    @o7.b("iconMode")
    private final Integer mIconMode;

    @o7.b("lastBtns")
    private final List<LabelButton> mLastBtns;

    @o7.b("lastContent")
    private final LabelText mLastContent;

    @o7.b("lastIcon")
    private final IconOrProgressWidget mLastIcon;

    @o7.b("lastIcons")
    private final List<IconOrProgressWidget> mLastIcons;

    @o7.b("lastLabel")
    private final LabelText mLastLabel;

    @o7.b("lastTitle")
    private final LabelText mLastTitle;

    public static class Builder {
        private AreaAttr mAttr;
        private LabelText mFirstContent;
        private IconOrProgressWidget mFirstIcon;
        private LabelText mFirstLabel;
        private LabelText mFirstTitle;
        private Integer mIconMode;
        private List<LabelButton> mLastBtns;
        private LabelText mLastContent;
        private IconOrProgressWidget mLastIcon;
        private List<IconOrProgressWidget> mLastIcons;
        private LabelText mLastLabel;
        private LabelText mLastTitle;
        private String mType;

        public SymActionLayout build() {
            return new SymActionLayout(this, 0);
        }

        public Builder setAttr(AreaAttr areaAttr) {
            this.mAttr = areaAttr;
            return this;
        }

        public Builder setFirstContent(LabelText labelText) {
            this.mFirstContent = labelText;
            return this;
        }

        public Builder setFirstIcon(IconOrProgressWidget iconOrProgressWidget) {
            this.mFirstIcon = iconOrProgressWidget;
            return this;
        }

        public Builder setFirstLabel(LabelText labelText) {
            this.mFirstLabel = labelText;
            return this;
        }

        public Builder setFirstTitle(LabelText labelText) {
            this.mFirstTitle = labelText;
            return this;
        }

        public Builder setIconMode(Integer num) {
            this.mIconMode = num;
            return this;
        }

        public Builder setLastBtns(List<LabelButton> list) {
            this.mLastBtns = list;
            return this;
        }

        public Builder setLastContent(LabelText labelText) {
            this.mLastContent = labelText;
            return this;
        }

        public Builder setLastIcon(IconOrProgressWidget iconOrProgressWidget) {
            this.mLastIcon = iconOrProgressWidget;
            return this;
        }

        public Builder setLastIcons(List<IconOrProgressWidget> list) {
            this.mLastIcons = list;
            return this;
        }

        public Builder setLastLabel(LabelText labelText) {
            this.mLastLabel = labelText;
            return this;
        }

        public Builder setLastTitle(LabelText labelText) {
            this.mLastTitle = labelText;
            return this;
        }

        public Builder setType(String str) {
            this.mType = str;
            return this;
        }
    }

    public /* synthetic */ SymActionLayout(Builder builder, int i9) {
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

    public Integer getIconMode() {
        return this.mIconMode;
    }

    public List<LabelButton> getLastBtns() {
        return this.mLastBtns;
    }

    public LabelText getLastContent() {
        return this.mLastContent;
    }

    public IconOrProgressWidget getLastIcon() {
        return this.mLastIcon;
    }

    public List<IconOrProgressWidget> getLastIcons() {
        return this.mLastIcons;
    }

    public LabelText getLastLabel() {
        return this.mLastLabel;
    }

    public LabelText getLastTitle() {
        return this.mLastTitle;
    }

    private SymActionLayout(Builder builder) {
        super(builder.mType != null ? builder.mType : "t_sym_action", builder.mAttr);
        this.mFirstIcon = builder.mFirstIcon;
        this.mFirstTitle = builder.mFirstTitle;
        this.mFirstLabel = builder.mFirstLabel;
        this.mFirstContent = builder.mFirstContent;
        this.mLastIcon = builder.mLastIcon;
        this.mLastTitle = builder.mLastTitle;
        this.mLastLabel = builder.mLastLabel;
        this.mLastContent = builder.mLastContent;
        this.mLastBtns = builder.mLastBtns;
        this.mLastIcons = builder.mLastIcons;
        this.mIconMode = builder.mIconMode;
    }

    public SymActionLayout(IconOrProgressWidget iconOrProgressWidget, LabelText labelText, List<LabelButton> list, AreaAttr areaAttr) {
        this(new Builder().setType("t_sym_action").setFirstIcon(iconOrProgressWidget).setFirstTitle(labelText).setLastBtns(list).setIconMode(1).setAttr(areaAttr));
    }
}
