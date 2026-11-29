package com.oplus.ota.util.livenotice;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ActionsLayout extends AreaLayout implements CardSubDataLayout, CardExtensionDataLayout {

    @o7.b("arr")
    private final String mArr;

    @o7.b("btns")
    private final List<LabelButton> mBtns;

    public ActionsLayout(String str, List<LabelButton> list, String str2, AreaAttr areaAttr) {
        super(str == null ? "t_actions" : str, areaAttr);
        this.mBtns = list;
        this.mArr = str2;
    }

    public String getArr() {
        return this.mArr;
    }

    public List<LabelButton> getBtns() {
        return this.mBtns;
    }

    public ActionsLayout(List<LabelButton> list, AreaAttr areaAttr) {
        this("t_actions", list, null, areaAttr);
    }
}
