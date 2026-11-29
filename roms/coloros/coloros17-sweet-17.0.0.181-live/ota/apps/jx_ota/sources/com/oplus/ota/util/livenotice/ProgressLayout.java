package com.oplus.ota.util.livenotice;

import com.heytap.mcssdk.mode.Message;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ProgressLayout extends AreaLayout implements CardPrimaryDataLayout, CardExtensionDataLayout {

    @o7.b("icon")
    private final Icon mIcon;

    @o7.b("labels")
    private final List<LabelText> mLabels;

    @o7.b("progress")
    private final ProgressBar mProgress;

    @o7.b(Message.TITLE)
    private final LabelText mTitle;

    public ProgressLayout(String str, ProgressBar progressBar, Icon icon, LabelText labelText, List<LabelText> list, AreaAttr areaAttr) {
        super(str == null ? "t_progress" : str, areaAttr);
        this.mProgress = progressBar;
        this.mIcon = icon;
        this.mTitle = labelText;
        this.mLabels = list;
    }

    public Icon getIcon() {
        return this.mIcon;
    }

    public List<LabelText> getLabels() {
        return this.mLabels;
    }

    public ProgressBar getProgress() {
        return this.mProgress;
    }

    public LabelText getTitle() {
        return this.mTitle;
    }

    public ProgressLayout(ProgressBar progressBar, Icon icon, LabelText labelText, List<LabelText> list, AreaAttr areaAttr) {
        this("t_progress", progressBar, icon, labelText, list, areaAttr);
    }
}
