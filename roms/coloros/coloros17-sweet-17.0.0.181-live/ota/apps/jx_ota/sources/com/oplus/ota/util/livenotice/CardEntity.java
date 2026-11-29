package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class CardEntity {

    @o7.b("attr")
    private final AreaAttr mAttr;

    @o7.b("criticalData")
    private final AreaLayout mCriticalData;

    @o7.b("divider")
    private final Divider mDivider;

    @o7.b("extensionData")
    private final CardExtensionDataLayout mExtensionData;

    @o7.b("headerData")
    private final CardHeaderLayout mHeaderData;

    @o7.b("padding")
    private final SizeEnum mPadding;

    @o7.b("primaryData")
    private final CardPrimaryDataLayout mPrimaryData;

    @o7.b("structure")
    private final CardStructure mStructure;

    @o7.b("subData")
    private final CardSubDataLayout mSubData;

    private CardEntity(a aVar) {
        aVar.getClass();
        this.mHeaderData = null;
        this.mPrimaryData = null;
        this.mSubData = null;
        this.mExtensionData = null;
        this.mCriticalData = null;
        this.mStructure = null;
        this.mPadding = null;
        this.mDivider = null;
        this.mAttr = null;
    }

    public AreaAttr getAttr() {
        return this.mAttr;
    }

    public AreaLayout getCriticalData() {
        return this.mCriticalData;
    }

    public Divider getDivider() {
        return this.mDivider;
    }

    public CardExtensionDataLayout getExtensionData() {
        return this.mExtensionData;
    }

    public CardHeaderLayout getHeaderData() {
        return this.mHeaderData;
    }

    public SizeEnum getPadding() {
        return this.mPadding;
    }

    public CardPrimaryDataLayout getPrimaryData() {
        return this.mPrimaryData;
    }

    public CardStructure getStructure() {
        return this.mStructure;
    }

    public CardSubDataLayout getSubData() {
        return this.mSubData;
    }
}
