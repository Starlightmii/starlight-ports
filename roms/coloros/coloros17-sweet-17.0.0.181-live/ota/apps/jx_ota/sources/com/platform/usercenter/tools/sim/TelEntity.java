package com.platform.usercenter.tools.sim;

import androidx.view.e;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class TelEntity {
    public String iccid;
    public String imsi;
    public String phoneNum;
    public int slotIndex;
    public Object subId;
    public Class subIdType;

    public TelEntity(int i9) {
        this.slotIndex = i9;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TelEntity{slotIndex=");
        sb2.append(this.slotIndex);
        sb2.append(", subId=");
        sb2.append(this.subId);
        sb2.append(", subIdType=");
        sb2.append(this.subIdType);
        sb2.append(", iccid='");
        sb2.append(this.iccid);
        sb2.append("', imsi='");
        sb2.append(this.imsi);
        sb2.append("', phoneNum='");
        return e.p(sb2, this.phoneNum, "'}");
    }
}
