package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class CapsuleEntity {

    @o7.b("attr")
    private final AreaAttr mAttr;

    @o7.b("capsuleData")
    private final CapsuleLayout mCapsuleData;

    public CapsuleEntity(CapsuleLayout capsuleLayout, AreaAttr areaAttr) {
        this.mCapsuleData = capsuleLayout;
        this.mAttr = areaAttr;
    }

    public AreaAttr getAttr() {
        return this.mAttr;
    }

    public CapsuleLayout getCapsuleData() {
        return this.mCapsuleData;
    }
}
