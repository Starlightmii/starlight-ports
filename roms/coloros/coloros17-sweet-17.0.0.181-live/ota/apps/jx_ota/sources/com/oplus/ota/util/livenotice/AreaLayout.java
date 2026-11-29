package com.oplus.ota.util.livenotice;

import com.heytap.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes2.dex */
abstract class AreaLayout {

    @o7.b("attr")
    private final AreaAttr mAttr;

    @o7.b(Message.TYPE)
    private final String mType;

    public AreaLayout(String str, AreaAttr areaAttr) {
        this.mType = str;
        this.mAttr = areaAttr;
    }

    public AreaAttr getAttr() {
        return this.mAttr;
    }

    public String getType() {
        return this.mType;
    }
}
