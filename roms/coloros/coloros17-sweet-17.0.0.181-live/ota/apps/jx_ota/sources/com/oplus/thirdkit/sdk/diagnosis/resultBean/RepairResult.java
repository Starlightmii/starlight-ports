package com.oplus.thirdkit.sdk.diagnosis.resultBean;

import androidx.view.e;
import java.io.Serializable;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
public class RepairResult implements Serializable {

    @b("repair_item")
    private String repairId;

    @b("result")
    private String result;

    public RepairResult(String str, String str2) {
        this.repairId = str;
        this.result = str2;
    }

    public String getRepairId() {
        return this.repairId;
    }

    public String getResult() {
        return this.result;
    }

    public void setRepairId(String str) {
        this.repairId = str;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RepairResult{repairId='");
        sb2.append(this.repairId);
        sb2.append("', result='");
        return e.p(sb2, this.result, "'}");
    }
}
