package com.oplus.thirdkit.sdk.diagnosis.resultBean;

import androidx.view.e;
import com.heytap.backup.sdk.host.listener.ProgressHelper;
import java.io.Serializable;
import java.util.Arrays;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
public class ErrorData implements Serializable {

    @b("error_no")
    private String mErrorNo;

    @b(ProgressHelper.ERROR_TYPE)
    private String mErrorType;

    @b("params")
    private String[] mParams;

    @b("repair_list")
    private String mRepairList;

    public ErrorData() {
    }

    public String getErrorNo() {
        return this.mErrorNo;
    }

    public String getErrorType() {
        return this.mErrorType;
    }

    public String[] getParams() {
        return this.mParams;
    }

    public String getRepairList() {
        return this.mRepairList;
    }

    public void setErrorNo(String str) {
        this.mErrorNo = str;
    }

    public void setErrorType(String str) {
        this.mErrorType = str;
    }

    public void setParams(String[] strArr) {
        this.mParams = strArr;
    }

    public void setRepairList(String str) {
        this.mRepairList = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ErrorData{mErrorNo='");
        sb2.append(this.mErrorNo);
        sb2.append("', mParams=");
        sb2.append(Arrays.toString(this.mParams));
        sb2.append(", mErrorType='");
        sb2.append(this.mErrorType);
        sb2.append("', mRepairList='");
        return e.p(sb2, this.mRepairList, "'}");
    }

    public ErrorData(String str) {
        this.mErrorNo = str;
    }
}
