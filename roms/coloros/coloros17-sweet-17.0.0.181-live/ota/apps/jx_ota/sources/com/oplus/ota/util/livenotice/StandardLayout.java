package com.oplus.ota.util.livenotice;

import com.heytap.mcssdk.mode.Message;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class StandardLayout extends AreaLayout implements CardPrimaryDataLayout {

    @o7.b("icon")
    private final IconOrProgressWidget mIcon;

    @o7.b("labels")
    private final List<List<LabelText>> mLabels;

    @o7.b("subTitle")
    private final LabelText mSubTitle;

    @o7.b(Message.TITLE)
    private final LabelText mTitle;

    public StandardLayout(String str, IconOrProgressWidget iconOrProgressWidget, LabelText labelText, LabelText labelText2, List<List<LabelText>> list, AreaAttr areaAttr) {
        super(str == null ? "t_standard" : str, areaAttr);
        this.mIcon = iconOrProgressWidget;
        this.mTitle = labelText;
        this.mSubTitle = labelText2;
        this.mLabels = list;
    }

    public IconOrProgressWidget getIcon() {
        return this.mIcon;
    }

    public List<List<LabelText>> getLabels() {
        return this.mLabels;
    }

    public LabelText getSubTitle() {
        return this.mSubTitle;
    }

    public LabelText getTitle() {
        return this.mTitle;
    }

    public StandardLayout(IconOrProgressWidget iconOrProgressWidget, LabelText labelText, LabelText labelText2, List<List<LabelText>> list, AreaAttr areaAttr) {
        this("t_standard", iconOrProgressWidget, labelText, labelText2, list, areaAttr);
    }
}
