package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseRes extends Res {
    private final ResType mType;
    private final String mValue;

    public BaseRes(ResType resType, String str) {
        this.mType = resType;
        this.mValue = str;
    }

    @Override // com.oplus.ota.util.livenotice.Res
    public ResType getType() {
        return this.mType;
    }

    @Override // com.oplus.ota.util.livenotice.Res
    public String getValue() {
        return this.mValue;
    }
}
