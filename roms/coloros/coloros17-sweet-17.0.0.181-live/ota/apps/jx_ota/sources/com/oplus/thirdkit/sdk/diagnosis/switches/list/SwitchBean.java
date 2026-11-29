package com.oplus.thirdkit.sdk.diagnosis.switches.list;

import androidx.view.e;

/* JADX INFO: loaded from: classes2.dex */
public class SwitchBean {
    public int dbType;
    public String defaultValue;
    public String detectId;
    public int exceptValue;
    public String key;
    public String repairId;
    public String suggest;

    public SwitchBean(int i9, int i10, String str, String str2, String str3, String str4, String str5) {
        this.dbType = i9;
        this.exceptValue = i10;
        this.key = str;
        this.suggest = str2;
        this.detectId = str3;
        this.repairId = str4;
        this.defaultValue = str5;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SwitchBean{dbType=");
        sb2.append(this.dbType);
        sb2.append(", exceptValue=");
        sb2.append(this.exceptValue);
        sb2.append(", key='");
        sb2.append(this.key);
        sb2.append("', suggest='");
        sb2.append(this.suggest);
        sb2.append("', detectId='");
        sb2.append(this.detectId);
        sb2.append("', repairId='");
        sb2.append(this.repairId);
        sb2.append("', defaultValue='");
        return e.p(sb2, this.defaultValue, "'}");
    }
}
