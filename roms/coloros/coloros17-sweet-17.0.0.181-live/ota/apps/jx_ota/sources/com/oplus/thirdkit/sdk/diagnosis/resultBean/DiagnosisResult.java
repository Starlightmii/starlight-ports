package com.oplus.thirdkit.sdk.diagnosis.resultBean;

import java.io.Serializable;
import java.util.List;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
public class DiagnosisResult implements Serializable {

    @b("diag_result")
    private String diagResult;

    @b("errors")
    private List<ErrorData> errors;

    @b("item_no")
    private String itemNo;

    public DiagnosisResult(String str) {
        this.itemNo = str;
    }

    public String getDiagResult() {
        return this.diagResult;
    }

    public List<ErrorData> getErrors() {
        return this.errors;
    }

    public String getItemNo() {
        return this.itemNo;
    }

    public void setDiagResult(String str) {
        this.diagResult = str;
    }

    public void setErrors(List<ErrorData> list) {
        this.errors = list;
    }

    public void setItemNo(String str) {
        this.itemNo = str;
    }

    public String toString() {
        return "DiagnosisResult{diagResult='" + this.diagResult + "', itemNo='" + this.itemNo + "', errors=" + this.errors + '}';
    }
}
