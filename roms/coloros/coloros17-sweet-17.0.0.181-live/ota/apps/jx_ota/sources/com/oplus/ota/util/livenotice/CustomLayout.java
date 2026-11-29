package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class CustomLayout extends AreaLayout implements CardHeaderLayout, CardPrimaryDataLayout, CardSubDataLayout, CardExtensionDataLayout {

    @o7.b("rvId")
    private final LayoutRes mRvId;

    public CustomLayout(String str, LayoutRes layoutRes, AreaAttr areaAttr) {
        super(str == null ? "t_custom" : str, areaAttr);
        this.mRvId = layoutRes;
    }

    public LayoutRes getRvId() {
        return this.mRvId;
    }
}
